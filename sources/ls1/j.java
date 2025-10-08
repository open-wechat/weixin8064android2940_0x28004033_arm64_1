package ls1;

import android.util.Pair;
import com.tencent.mapsdk.internal.rv;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes11.dex */
public abstract class j {
    public static void a(r6 r6Var, String str) throws Throwable {
        a aVar;
        RandomAccessFile randomAccessFileC;
        RandomAccessFile randomAccessFileC2;
        if (r6Var == null || str == null || str.length() <= 0) {
            throw new RuntimeException("addChannelByV2 , param invalid, channel = " + str + " , apkFile = " + r6Var);
        }
        RandomAccessFile randomAccessFile = null;
        if (r6Var.m() && r6Var.x()) {
            try {
                randomAccessFileC2 = w6.C(r6Var.t(), false);
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                Pair pairE = e.e(randomAccessFileC2);
                ByteBuffer byteBuffer = (ByteBuffer) pairE.first;
                long jLongValue = ((Long) pairE.second).longValue();
                if (p.c(randomAccessFileC2, jLongValue)) {
                    throw new d("ZIP64 APK not supported");
                }
                long jD = e.d(byteBuffer, jLongValue);
                Pair pairA = e.a(randomAccessFileC2, jD);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) (jLongValue - jD));
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                randomAccessFileC2.seek(jD);
                randomAccessFileC2.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
                Pair pairCreate = Pair.create(byteBufferAllocate, Long.valueOf(jD));
                aVar = new a();
                aVar.f300221a = true;
                aVar.f300222b = r6Var.z();
                aVar.f300223c = pairA;
                aVar.f300224d = pairCreate;
                aVar.f300225e = pairE;
                aVar.a();
                m2.j("MicroMsg.Channel.V2SchemeUtil", "baseApk : " + r6Var.o() + "\nApkSectionInfo = " + aVar, null);
                randomAccessFileC2.close();
            } catch (Throwable th7) {
                th = th7;
                randomAccessFile = randomAccessFileC2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } else {
            aVar = null;
        }
        Properties properties = new Properties();
        properties.putAll(new i(str));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{(byte) 250, (byte) 150});
            String str2 = "";
            for (Object obj : properties.keySet()) {
                str2 = str2 + obj + "=" + properties.getProperty((String) obj) + APLogFileUtil.SEPARATOR_LINE;
            }
            byte[] bytes = str2.getBytes(rv.f32703b);
            int length = bytes.length;
            byteArrayOutputStream.write(new byte[]{(byte) (length & 255), (byte) ((65280 & length) >> 8)});
            byteArrayOutputStream.write(bytes);
        } catch (IOException e16) {
            m2.e("MicroMsg.Channel.GameComment", "encode, error: %s", e16.getMessage());
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(1903261812, byteBufferWrap);
        if (linkedHashMap.isEmpty()) {
            throw new RuntimeException("addIdValueByteBufferMap , id value pair is empty");
        }
        if (linkedHashMap.containsKey(1896449818)) {
            linkedHashMap.remove(1896449818);
        }
        m2.j("MicroMsg.Channel.IdValueWriter", "addIdValueByteBufferMap , new IdValueMap = " + linkedHashMap, null);
        Map mapA = n.a((ByteBuffer) aVar.f300223c.first);
        if (!mapA.containsKey(1896449818)) {
            throw new d("No APK V2 Signature Scheme block in APK Signing Block");
        }
        m2.j("MicroMsg.Channel.IdValueWriter", "addIdValueByteBufferMap , existed IdValueMap = " + mapA, null);
        mapA.putAll(linkedHashMap);
        m2.j("MicroMsg.Channel.IdValueWriter", "addIdValueByteBufferMap , final IdValueMap = " + mapA, null);
        if (mapA.isEmpty()) {
            throw new RuntimeException("getNewApkV2SchemeBlock , id value pair is empty");
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) mapA;
        long jRemaining = 24;
        while (linkedHashMap2.entrySet().iterator().hasNext()) {
            jRemaining += ((ByteBuffer) ((Map.Entry) r0.next()).getValue()).remaining() + 12;
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate((int) (8 + jRemaining));
        byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate2.putLong(jRemaining);
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            ByteBuffer byteBuffer2 = (ByteBuffer) entry.getValue();
            byteBufferAllocate2.putLong(byteBuffer2.remaining() + 4);
            byteBufferAllocate2.putInt(((Integer) entry.getKey()).intValue());
            byteBufferAllocate2.put(byteBuffer2.array(), byteBuffer2.arrayOffset() + byteBuffer2.position(), byteBuffer2.remaining());
        }
        byteBufferAllocate2.putLong(jRemaining);
        byteBufferAllocate2.putLong(2334950737559900225L);
        byteBufferAllocate2.putLong(3617552046287187010L);
        if (byteBufferAllocate2.remaining() > 0) {
            throw new RuntimeException("generateNewApkV2SchemeBlock error");
        }
        byteBufferAllocate2.flip();
        m2.j("MicroMsg.Channel.IdValueWriter", "addIdValueByteBufferMap , oldApkSigningBlock size = " + ((ByteBuffer) aVar.f300223c.first).remaining() + " , newApkSigningBlock size = " + byteBufferAllocate2.remaining(), null);
        Pair pair = aVar.f300224d;
        ByteBuffer byteBuffer3 = (ByteBuffer) pair.first;
        ByteBuffer byteBuffer4 = (ByteBuffer) aVar.f300225e.first;
        long jLongValue2 = ((Long) pair.second).longValue();
        long jRemaining2 = byteBufferAllocate2.remaining() - ((ByteBuffer) aVar.f300223c.first).remaining();
        p.d(byteBuffer4, jLongValue2 + jRemaining2);
        long j16 = aVar.f300222b + jRemaining2;
        try {
            randomAccessFileC = w6.C(r6Var.t(), true);
        } catch (Throwable th8) {
            th = th8;
        }
        try {
            if (!aVar.f300221a) {
                throw null;
            }
            randomAccessFileC.seek(((Long) aVar.f300223c.second).longValue());
            randomAccessFileC.write(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset() + byteBufferAllocate2.position(), byteBufferAllocate2.remaining());
            randomAccessFileC.write(byteBuffer3.array(), byteBuffer3.arrayOffset() + byteBuffer3.position(), byteBuffer3.remaining());
            randomAccessFileC.write(byteBuffer4.array(), byteBuffer4.arrayOffset() + byteBuffer4.position(), byteBuffer4.remaining());
            if (randomAccessFileC.getFilePointer() != j16) {
                throw new RuntimeException("after addIdValueByteBufferMap , file size wrong , FilePointer : " + randomAccessFileC.getFilePointer() + ", apkLength : " + j16);
            }
            randomAccessFileC.setLength(j16);
            m2.j("MicroMsg.Channel.IdValueWriter", "addIdValueByteBufferMap , after add channel , new apk is " + r6Var.o() + " , length = " + r6Var.z(), null);
            p.d(byteBuffer4, jLongValue2);
            randomAccessFileC.close();
        } catch (Throwable th9) {
            th = th9;
            randomAccessFile = randomAccessFileC;
            p.d(byteBuffer4, jLongValue2);
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            throw th;
        }
    }
}
