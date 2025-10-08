package qb2;

/* loaded from: classes3.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w4 f334980d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(w4 w4Var) {
        super(0);
        this.f334980d = w4Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCommentStickyHelper", "checkSticky undo sticky", null);
        w4 w4Var = this.f334980d;
        w4Var.f335058e = false;
        di5.p pVar = w4Var.f335061h;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(w4Var.f335056c), Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
