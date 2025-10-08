package b25;

import com.tencent.mm.plugin.media.live.LivePlayButton;
import com.tencent.mm.plugin.media.view.ShrinkBox;
import com.tencent.mm.plugin.media.view.download.MediaDownloadText;
import hl.z0;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f11417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar) {
        super(1);
        this.f11417d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n43.b visibilityState = (n43.b) obj;
        kotlin.jvm.internal.o.g(visibilityState, "$this$visibilityState");
        t tVar = this.f11417d;
        z0 z0Var = tVar.f11429v;
        if (z0Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        LivePlayButton livePlayButtonC = z0Var.c();
        kotlin.jvm.internal.o.f(livePlayButtonC, "getBtnLive(...)");
        visibilityState.b(livePlayButtonC);
        z0 z0Var2 = tVar.f11429v;
        if (z0Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        ShrinkBox shrinkBoxF = z0Var2.f();
        kotlin.jvm.internal.o.f(shrinkBoxF, "getBtnShare(...)");
        visibilityState.b(shrinkBoxF);
        z0 z0Var3 = tVar.f11429v;
        if (z0Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        ShrinkBox shrinkBoxE = z0Var3.e();
        kotlin.jvm.internal.o.f(shrinkBoxE, "getBtnSave(...)");
        visibilityState.b(shrinkBoxE);
        z0 z0Var4 = tVar.f11429v;
        if (z0Var4 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        z0Var4.g().setAlpha(1.0f);
        z0 z0Var5 = tVar.f11429v;
        if (z0Var5 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        ShrinkBox shrinkBoxA = z0Var5.a();
        kotlin.jvm.internal.o.f(shrinkBoxA, "getBtnGrid(...)");
        visibilityState.b(shrinkBoxA);
        z0 z0Var6 = tVar.f11429v;
        if (z0Var6 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        ShrinkBox shrinkBoxD = z0Var6.d();
        kotlin.jvm.internal.o.f(shrinkBoxD, "getBtnMore(...)");
        visibilityState.b(shrinkBoxD);
        z0 z0Var7 = tVar.f11429v;
        if (z0Var7 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        MediaDownloadText mediaDownloadTextB = z0Var7.b();
        kotlin.jvm.internal.o.f(mediaDownloadTextB, "getBtnHd(...)");
        if (((Boolean) new m(tVar).invoke()).booleanValue()) {
            visibilityState.f308667b.add(mediaDownloadTextB);
        }
        return oh5.f0.f319900a;
    }
}
