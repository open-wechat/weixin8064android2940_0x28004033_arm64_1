package p62;

/* loaded from: classes.dex */
public final class l9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f324953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gb f324954e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(com.tencent.mm.ui.widget.dialog.i1 i1Var, gb gbVar) {
        super(1);
        this.f324953d = i1Var;
        this.f324954e = gbVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f324953d.t();
        gb gbVar = this.f324954e;
        d05.e.launchUI$default(gbVar, null, null, new k9(gbVar, (String) obj, null), 3, null);
        return oh5.f0.f319900a;
    }
}
