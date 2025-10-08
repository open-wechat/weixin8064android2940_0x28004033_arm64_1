package sy3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class g0 implements p65.b {

    /* renamed from: d */
    public final /* synthetic */ SnsFakeVideoPlayUIC f359602d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f359603e;

    public g0(SnsFakeVideoPlayUIC snsFakeVideoPlayUIC, AppCompatActivity appCompatActivity) {
        this.f359602d = snsFakeVideoPlayUIC;
        this.f359603e = appCompatActivity;
    }

    @Override // p65.a
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
        SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
    }

    @Override // p65.a
    public void f() {
        SnsMethodCalculate.markStartTimeMs("onPlayError", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
        m2.j("MicroMsg.SnsFakeVideoPlayUIC", "video on error", null);
        SnsMethodCalculate.markEndTimeMs("onPlayError", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
    }

    @Override // p65.a
    public void g() {
        SnsMethodCalculate.markStartTimeMs("onPlayCompleted", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
        m2.j("MicroMsg.SnsFakeVideoPlayUIC", "video on completed", null);
        SnsMethodCalculate.markEndTimeMs("onPlayCompleted", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
    }

    @Override // p65.a
    public void j() {
        SnsMethodCalculate.markStartTimeMs("onPlayStop", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
        m2.j("MicroMsg.SnsFakeVideoPlayUIC", "video on stop", null);
        SnsMethodCalculate.markEndTimeMs("onPlayStop", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
    }

    @Override // p65.b
    public void q() {
        SnsMethodCalculate.markStartTimeMs("onFrame", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
        SnsMethodCalculate.markEndTimeMs("onFrame", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
    }

    @Override // p65.a
    public void r() {
        SnsMethodCalculate.markStartTimeMs("onPlayStarted", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
        m2.j("MicroMsg.SnsFakeVideoPlayUIC", "video on start", null);
        SnsMethodCalculate.markEndTimeMs("onPlayStarted", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
    }

    @Override // p65.a
    public void x() {
        SnsMethodCalculate.markStartTimeMs("onPlayFirstFrame", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
        m2.j("MicroMsg.SnsFakeVideoPlayUIC", "videoView on FirstFrame", null);
        SnsMethodCalculate.markStartTimeMs("access$setFirstFrame$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        SnsFakeVideoPlayUIC snsFakeVideoPlayUIC = this.f359602d;
        snsFakeVideoPlayUIC.f158557o = true;
        SnsMethodCalculate.markEndTimeMs("access$setFirstFrame$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        AppCompatActivity activity = this.f359603e;
        kotlin.jvm.internal.o.g(activity, "activity");
        d0 d0Var = (d0) d05.z.f207384a.a(activity).a(d0.class);
        d0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getIsEnterAniEnd", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        boolean z16 = d0Var.f359580s;
        SnsMethodCalculate.markEndTimeMs("getIsEnterAniEnd", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        if (z16) {
            m2.j("MicroMsg.SnsFakeVideoPlayUIC", "first frame >> ani is end", null);
            kotlin.jvm.internal.o.g(activity, "activity");
            d0 d0Var2 = (d0) d05.z.f207384a.a(activity).a(d0.class);
            d0Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("setThumbViewVisible", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
            m2.j("MicroMsg.SnsFakeVideoAniUIC", "setThumbViewVisible >> 8, " + d0Var2.f359580s, null);
            if (d0Var2.f359580s) {
                d0Var2.I3().setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("setThumbViewVisible", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        } else {
            m2.j("MicroMsg.SnsFakeVideoPlayUIC", "first frame >> ani is no end", null);
            SnsFakeVideoPlayUIC.B3(snsFakeVideoPlayUIC).setAlpha(0.0f);
            SnsFakeVideoPlayUIC.B3(snsFakeVideoPlayUIC).pause();
        }
        SnsMethodCalculate.markEndTimeMs("onPlayFirstFrame", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC$videoCallback$1");
    }
}
