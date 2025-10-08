package com.tencent.mm.plugin.wepkg.model;

import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ru6;
import wq4.zn0;

/* loaded from: classes6.dex */
public class o {

    /* renamed from: g */
    public static final ByteOrder f178229g = ByteOrder.BIG_ENDIAN;

    /* renamed from: a */
    public final r6 f178230a;

    /* renamed from: b */
    public volatile boolean f178231b;

    /* renamed from: c */
    public volatile int f178232c;

    /* renamed from: d */
    public volatile int f178233d = 0;

    /* renamed from: e */
    public volatile ru6 f178234e = null;

    /* renamed from: f */
    public volatile LinkedList f178235f = null;

    public o(r6 r6Var) throws IOException {
        FileChannel channel;
        boolean zB = false;
        this.f178231b = false;
        this.f178230a = r6Var;
        try {
            channel = w6.C(r6Var.t(), false).getChannel();
        } catch (Exception e16) {
            m2.e("MicroMsg.Wepkg.WePkgReader", "openfile failed, " + e16.getMessage(), null);
            channel = null;
        }
        if (channel != null) {
            try {
                try {
                    channel.position(0L);
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
                    byteBufferAllocateDirect.order(f178229g);
                    channel.read(byteBufferAllocateDirect);
                    this.f178232c = byteBufferAllocateDirect.getInt(0);
                    zB = b(channel);
                } catch (Exception e17) {
                    m2.e("MicroMsg.Wepkg.WePkgReader", "parseHeader error, " + e17.getMessage(), null);
                }
            } finally {
                a(channel);
            }
        }
        this.f178231b = zB;
    }

    public final void a(FileChannel fileChannel) throws IOException {
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
    }

    public final boolean b(FileChannel fileChannel) throws IOException {
        if (this.f178232c <= 0) {
            return false;
        }
        try {
            fileChannel.position(4);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f178232c);
            byteBufferAllocateDirect.order(f178229g);
            fileChannel.read(byteBufferAllocateDirect);
            byte[] bArrA = zc1.h.a(byteBufferAllocateDirect);
            if (bArrA != null && bArrA.length != 0) {
                this.f178234e = new ru6();
                this.f178234e.parseFrom(bArrA);
                this.f178235f = this.f178234e.f409310d;
                String str = this.f178234e.f409311e;
                String str2 = this.f178234e.f409312f;
                this.f178233d = 4 + this.f178232c;
                return true;
            }
            return false;
        } catch (Exception e16) {
            m2.e("MicroMsg.Wepkg.WePkgReader", "dealProtoData error, " + e16.getMessage(), null);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x001e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.LinkedList c() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wepkg.model.o.c():java.util.LinkedList");
    }

    public String d(String str, String str2) {
        if (x8.L0(this.f178235f) || this.f178233d < 4) {
            m2.e("MicroMsg.Wepkg.WePkgReader", "getTargetFile, mFileIndexList is null", null);
            return null;
        }
        Iterator it = this.f178235f.iterator();
        while (true) {
            if (!it.hasNext()) {
                return "";
            }
            zn0 zn0Var = (zn0) it.next();
            if ((str != null ? str : "").equals(zn0Var.f416236d) && !e(zn0Var.f416239g)) {
                try {
                    byte[] bArrB = zc1.h.b(new hm4.b(this.f178230a, this.f178233d + zn0Var.f416237e, zn0Var.f416238f));
                    return "utf8".equals(str2) ? new String(bArrB, rv.f32703b) : Base64.encodeToString(bArrB, 2);
                } catch (IOException e16) {
                    m2.e("MicroMsg.Wepkg.WePkgReader", "getTargetFile: " + e16.getMessage(), null);
                } catch (OutOfMemoryError e17) {
                    m2.e("MicroMsg.Wepkg.WePkgReader", "getTargetFile: " + e17.getMessage(), null);
                }
            }
        }
    }

    public final boolean e(String str) {
        if (x8.K0(str)) {
            return false;
        }
        return str.startsWith("video/") || str.startsWith("audio/");
    }
}
