package sy3;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.i3;
import kotlinx.coroutines.y0;

/* loaded from: classes3.dex */
public final class x implements i3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f359637a;

    public x(d0 d0Var) {
        this.f359637a = d0Var;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC$runEnterAni$1$1$onPreDraw$1");
        oh5.k kVar = new oh5.k("An operation is not implemented: Not yet implemented");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC$runEnterAni$1$1$onPreDraw$1");
        throw kVar;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC$runEnterAni$1$1$onPreDraw$1");
        m2.j("MicroMsg.SnsFakeVideoAniUIC", "ani end", null);
        SnsMethodCalculate.markStartTimeMs("access$setEnterAniEnd$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        d0 d0Var = this.f359637a;
        d0Var.f359580s = true;
        SnsMethodCalculate.markEndTimeMs("access$setEnterAniEnd$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
        AppCompatActivity activity = d0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        SnsFakeVideoPlayUIC snsFakeVideoPlayUIC = (SnsFakeVideoPlayUIC) d05.z.f207384a.a(activity).a(SnsFakeVideoPlayUIC.class);
        snsFakeVideoPlayUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("getFirstFrameFinish", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        boolean z16 = snsFakeVideoPlayUIC.f158557o;
        SnsMethodCalculate.markEndTimeMs("getFirstFrameFinish", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        if (z16) {
            m2.j("MicroMsg.SnsFakeVideoAniUIC", "ani end but video is finish first frame", null);
            AppCompatActivity activity2 = d0Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            SnsFakeVideoPlayUIC snsFakeVideoPlayUIC2 = (SnsFakeVideoPlayUIC) d05.z.f207384a.a(activity2).a(SnsFakeVideoPlayUIC.class);
            snsFakeVideoPlayUIC2.getClass();
            SnsMethodCalculate.markStartTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            m2.j("MicroMsg.SnsFakeVideoPlayUIC", "resume play", null);
            snsFakeVideoPlayUIC2.C3().setAlpha(1.0f);
            snsFakeVideoPlayUIC2.C3().i();
            SnsMethodCalculate.markEndTimeMs("resumePlay", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
            SnsMethodCalculate.markStartTimeMs("access$getThumbView", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
            ImageView imageViewI3 = d0Var.I3();
            SnsMethodCalculate.markEndTimeMs("access$getThumbView", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC");
            imageViewI3.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC$runEnterAni$1$1$onPreDraw$1");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC$runEnterAni$1$1$onPreDraw$1");
        m2.j("MicroMsg.SnsFakeVideoAniUIC", "ani start", null);
        AppCompatActivity activity = this.f359637a.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        SnsFakeVideoPlayUIC snsFakeVideoPlayUIC = (SnsFakeVideoPlayUIC) d05.z.f207384a.a(activity).a(SnsFakeVideoPlayUIC.class);
        snsFakeVideoPlayUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("playVideo", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        snsFakeVideoPlayUIC.C3().setPlayerCallback(snsFakeVideoPlayUIC.f158560r);
        snsFakeVideoPlayUIC.f158551f = kotlinx.coroutines.l.d(y0.b(), null, null, new f0(snsFakeVideoPlayUIC, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("playVideo", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoPlayUIC");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoAniUIC$runEnterAni$1$1$onPreDraw$1");
    }
}
