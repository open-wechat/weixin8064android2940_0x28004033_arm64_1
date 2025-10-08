package vc4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kk3.c0;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a */
    public static final a f380933a = new a();

    public final String a(fo.c cVar, ByteBuffer byteBuffer, int i16, int i17, int i18) throws IOException {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        byteBuffer.clear();
        byteBuffer.position(0);
        int i19 = 0;
        while (cVar != null) {
            try {
                if (cVar.c() < 0) {
                    break;
                }
                int iF = cVar.f(byteBuffer, i19 + 7);
                if (iF > 2) {
                    int i26 = iF + 7;
                    v63.a.a(byteBuffer, i19, i26, i16, i17, i18);
                    i19 += i26;
                }
                cVar.a();
            } catch (Exception e16) {
                m2.n("AudioUtil", e16, "loadAudioTrackData error:" + e16.getMessage(), new Object[0]);
            }
        }
        m2.j("AudioUtil", "[" + hashCode() + "]load audio track size:" + i19 + " cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
        StringBuilder sb6 = new StringBuilder();
        c0 c0Var = c0.f290904a;
        aw0.m2.fa().getClass();
        StringBuilder sb7 = new StringBuilder();
        j1.i();
        sb7.append(j1.u().e());
        sb7.append("tmp/audio");
        String strI = w6.i(sb7.toString(), true);
        if (!w6.k(strI)) {
            w6.v(strI);
        }
        sb6.append(strI + '/' + System.currentTimeMillis());
        sb6.append(".mp3");
        String string = sb6.toString();
        OutputStream outputStreamL = w6.L(string, false);
        o.f(outputStreamL, "openWrite(...)");
        byte[] bArr = new byte[i19];
        byteBuffer.position(0);
        byteBuffer.get(bArr);
        try {
            try {
                outputStreamL.write(bArr);
                outputStreamL.flush();
            } catch (Exception e17) {
                m2.n("AudioUtil", e17, "saveBuffer2File error:" + e17.getMessage(), new Object[0]);
            }
            outputStreamL.close();
            m2.j("AudioUtil", "[" + hashCode() + "]save acc to path:" + string, null);
            return string;
        } catch (Throwable th6) {
            outputStreamL.close();
            throw th6;
        }
    }
}
