package p62;

/* loaded from: classes.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f325116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f325117e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(com.tencent.mm.ui.widget.dialog.i1 i1Var, l8 l8Var) {
        super(1);
        this.f325116d = i1Var;
        this.f325117e = l8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f325116d.t();
        l8 l8Var = this.f325117e;
        d05.e.launchUI$default(l8Var, null, null, new r4(l8Var, (String) obj, null), 3, null);
        return oh5.f0.f319900a;
    }
}
