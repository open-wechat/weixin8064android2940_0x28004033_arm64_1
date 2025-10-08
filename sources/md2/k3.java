package md2;

/* loaded from: classes3.dex */
public final class k3 implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f304090a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f304091b;

    public k3(di5.l lVar, kotlin.jvm.internal.c0 c0Var) {
        this.f304090a = lVar;
        this.f304091b = c0Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() {
        this.f304090a.invoke(Boolean.valueOf(this.f304091b.f292771d));
    }
}
