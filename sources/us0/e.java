package us0;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.i3;

/* loaded from: classes3.dex */
public final class e implements i3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f375282a;

    public e(k kVar) {
        this.f375282a = kVar;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        m2.j("MicroMsg.Maas.FakeVideoAniUIC", "ani end", null);
        k kVar = this.f375282a;
        kVar.f375306r = true;
        AppCompatActivity activity = kVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        if (((MaasFakeVideoPlayUIC) zVar.a(activity).a(MaasFakeVideoPlayUIC.class)).f65721p) {
            m2.j("MicroMsg.Maas.FakeVideoAniUIC", "ani end but video is finish first frame", null);
            AppCompatActivity activity2 = kVar.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            MaasFakeVideoPlayUIC maasFakeVideoPlayUIC = (MaasFakeVideoPlayUIC) zVar.a(activity2).a(MaasFakeVideoPlayUIC.class);
            m2.j(maasFakeVideoPlayUIC.f65712d, "resume play", null);
            kotlinx.coroutines.l.d(maasFakeVideoPlayUIC.f65714f, null, null, new y(maasFakeVideoPlayUIC, null), 3, null);
            Object value = ((oh5.n) kVar.f375298g).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((ImageView) value).setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        m2.j("MicroMsg.Maas.FakeVideoAniUIC", "ani start", null);
        AppCompatActivity activity = this.f375282a.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(MaasFakeVideoPlayUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        MaasFakeVideoPlayUIC.D3((MaasFakeVideoPlayUIC) c1VarA, null, null, false, null, 15, null);
    }
}
