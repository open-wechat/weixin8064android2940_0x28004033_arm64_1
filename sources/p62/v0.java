package p62;

/* loaded from: classes3.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f325169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f325170e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(p1 p1Var, int i16) {
        super(0);
        this.f325169d = p1Var;
        this.f325170e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        p1 p1Var = this.f325169d;
        od2.l lVar = p1Var.f325036i;
        if (lVar != null) {
            lVar.v(false);
        }
        od2.l lVar2 = p1Var.f325036i;
        if (lVar2 != null) {
            lVar2.notifyItemRangeInserted(this.f325170e, 1);
        }
        return oh5.f0.f319900a;
    }
}
