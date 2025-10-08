package ls0;

import com.tencent.maas.camstudio.MJCamPreviewSettings;

/* loaded from: classes15.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299425d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJCamPreviewSettings f299426e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(f2 f2Var, MJCamPreviewSettings mJCamPreviewSettings) {
        super(1);
        this.f299425d = f2Var;
        this.f299426e = mJCamPreviewSettings;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f2 f2Var = this.f299425d;
        f2.a(f2Var);
        i1 i1Var = new i1(it);
        f2Var.f299566d.W(this.f299426e, i1Var);
        return oh5.f0.f319900a;
    }
}
