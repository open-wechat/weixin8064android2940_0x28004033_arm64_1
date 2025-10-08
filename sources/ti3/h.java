package ti3;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.StoryDoPublishStruct;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ho4.j0;
import kotlin.jvm.internal.o;
import y64.f0;
import y64.v;

/* loaded from: classes12.dex */
public final class h implements i {

    /* renamed from: a */
    public final Context f364781a;

    /* renamed from: b */
    public final String f364782b;

    /* renamed from: c */
    public v f364783c;

    public h(Context context) {
        o.g(context, "context");
        this.f364781a = context;
        this.f364782b = "MicroMsg.EditMusicController" + hashCode();
    }

    public void a() {
        m2.j(this.f364782b, "pause music", null);
        StoryDoPublishStruct storyDoPublishStruct = yi3.h.f437079d;
        storyDoPublishStruct.f57958n = storyDoPublishStruct.b("MusicId", "", true);
        StoryDoPublishStruct storyDoPublishStruct2 = yi3.h.f437079d;
        storyDoPublishStruct2.f57959o = 0L;
        storyDoPublishStruct2.f57961q = 0L;
        yi3.h.f437082g.f58032m = 0L;
        ii3.v vVar = ii3.v.f270415i;
        if (vVar != null) {
            vVar.c();
        }
        v vVar2 = this.f364783c;
        if (vVar2 != null) {
            y64.b.h(vVar2, false, false, 3, null);
        }
    }

    public final void b(AudioCacheInfo audioCacheInfo) {
        String str = this.f364782b;
        m2.j(str, "play music", null);
        try {
            c(audioCacheInfo);
            e();
        } catch (Exception e16) {
            m2.e(str, "play music " + audioCacheInfo + " fail:" + e16.getLocalizedMessage(), null);
        }
    }

    public final void c(AudioCacheInfo audioCacheInfo) {
        a();
        if (audioCacheInfo == null) {
            return;
        }
        String str = audioCacheInfo.f146497f;
        String str2 = str == null ? "" : str;
        String strValueOf = String.valueOf(audioCacheInfo.f146496e);
        String str3 = audioCacheInfo.f146500i;
        r64.a aVar = new r64.a(strValueOf, str3 == null ? "" : str3, str2, 0, 0);
        aVar.f342869e = audioCacheInfo.f146501m;
        aVar.f342868d = audioCacheInfo.f146509u;
        if (audioCacheInfo.f146514z) {
            aVar.f342882r = "A0";
        }
        v vVar = this.f364783c;
        if (vVar != null) {
            vVar.stop();
        }
        v vVar2 = this.f364783c;
        if (vVar2 != null) {
            vVar2.recycle();
        }
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        v vVar3 = new v(context);
        this.f364783c = vVar3;
        vVar3.f432468k = true;
        vVar3.A(true);
        v vVar4 = this.f364783c;
        if (vVar4 != null) {
            vVar4.C(false);
        }
        v vVar5 = this.f364783c;
        if (vVar5 != null) {
            vVar5.B(aVar);
        }
        v vVar6 = this.f364783c;
        y64.h hVar = vVar6 != null ? vVar6.f432463f : null;
        if (hVar == null) {
            return;
        }
        hVar.f432432m = new g(audioCacheInfo, this);
    }

    public void d() {
        m2.j(this.f364782b, "release", null);
        v vVar = this.f364783c;
        if (vVar != null) {
            vVar.stop();
        }
        v vVar2 = this.f364783c;
        if (vVar2 != null) {
            vVar2.recycle();
        }
        this.f364783c = null;
    }

    public void e() {
        v vVar;
        m2.j(this.f364782b, "resume music", null);
        v vVar2 = this.f364783c;
        if (vVar2 != null) {
            vVar2.O();
        }
        Context context = this.f364781a;
        o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
        j0 j0Var = ((MMRecordUI) context).f146419n;
        if ((j0Var != null && ((io4.e) j0Var).f271784c) || (vVar = this.f364783c) == null) {
            return;
        }
        vVar.C(true);
    }

    public final void f(long j16) {
        y64.c cVar;
        v vVar = this.f364783c;
        long jMax = Math.max(0L, (vVar == null || (cVar = vVar.f432460c) == null) ? 0L : ((f0) cVar).getDurationMs());
        long j17 = (j16 == 0 || jMax == 0 || j16 < jMax) ? j16 : j16 % jMax;
        m2.j(this.f364782b, "seek music to " + j16 + ", durationMs " + jMax + ", seek to " + j17, null);
        v vVar2 = this.f364783c;
        if (vVar2 != null) {
            y64.b.g(vVar2, (int) j17, false, null, 6, null);
        }
    }
}
