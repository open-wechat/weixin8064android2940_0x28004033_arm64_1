package p62;

/* loaded from: classes3.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p1 f324958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(p1 p1Var) {
        super(0);
        this.f324958d = p1Var;
    }

    @Override // di5.a
    public Object invoke() {
        od2.l lVar = this.f324958d.f325036i;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
        }
        return oh5.f0.f319900a;
    }
}
