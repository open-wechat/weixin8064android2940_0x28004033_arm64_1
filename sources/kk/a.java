package kk;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: a */
    public RandomAccessFile f290799a = null;

    /* renamed from: b */
    public final String f290800b;

    public a(String str, String str2) {
        String strF = uk.a.f(str, str2);
        this.f290800b = strF;
        Object[] objArr = {str2, strF};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioPcmCacheFile", "AudioPcmCacheFile mUrl:%s, fileName:%s,", objArr);
    }

    public synchronized void a() {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioPcmCacheFile", "close", null);
        RandomAccessFile randomAccessFile = this.f290799a;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e16) {
                m2.e("MicroMsg.Mix.AudioPcmCacheFile", "close RandomAccessFile error ", "" + e16.getMessage());
            }
        }
    }

    public synchronized int b() {
        RandomAccessFile randomAccessFile = this.f290799a;
        if (randomAccessFile == null) {
            int i16 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioPcmCacheFile", "getLength error, randomAccessFile is null", null);
            return -1;
        }
        try {
            return (int) randomAccessFile.length();
        } catch (IOException e16) {
            Object[] objArr = {"" + e16.getMessage()};
            int i17 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioPcmCacheFile", "Error get length of file , err %s", objArr);
            return -1;
        }
    }
}
