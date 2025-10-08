package w63;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class l0 implements n {

    /* renamed from: a */
    public final com.tencent.mm.plugin.sight.base.h f389304a;

    /* renamed from: b */
    public final float f389305b;

    /* renamed from: c */
    public final String f389306c;

    /* renamed from: d */
    public final int f389307d;

    /* renamed from: e */
    public final int f389308e;

    /* renamed from: f */
    public final boolean f389309f;

    public l0(com.tencent.mm.plugin.sight.base.h hVar, String str, float f16, int i16, int i17, int i18, boolean z16, boolean z17, boolean z18) {
        this.f389304a = hVar;
        this.f389306c = str;
        this.f389305b = f16;
        this.f389307d = i17;
        this.f389308e = i18;
        this.f389309f = z16;
        m2.j("MicroMsg.MMSightMP4Muxer", "create MMSightMP4Muxer, bufId: %s, recordPath: %s, fps: %s, bitrate: %s, videoDuration: %s, audioSampleRate%s, mute: %s, useSoftEncode:%s, enableHevc:%s", Integer.valueOf(hVar.f152663a), str, Float.valueOf(f16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18));
    }

    public boolean a(boolean z16) {
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = this.f389306c;
        new r6(str).r().H();
        String strA = com.tencent.mm.plugin.sight.base.e.a(str);
        String str2 = null;
        try {
            if (!w6.k(strA)) {
                strA = null;
            }
            str2 = strA;
        } catch (Exception unused) {
        }
        m2.j("MicroMsg.MMSightMP4Muxer", "start mux, bufId: %s, aacFile: %s useFFMpeg:%b", Integer.valueOf(this.f389304a.f152663a), str2, Boolean.valueOf(z16));
        int iB = this.f389304a.b(this.f389306c, Math.max(1000, this.f389307d), this.f389305b, this.f389309f, this.f389308e, 1);
        m2.j("MicroMsg.MMSightMP4Muxer", "mux sight end, duration %ds, used %sms", Integer.valueOf(iB), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        if (!x8.K0(str2)) {
            try {
                w6.h(str2);
            } catch (Exception unused2) {
            }
        }
        return iB >= 0;
    }
}
