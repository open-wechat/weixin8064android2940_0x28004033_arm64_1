package m52;

import com.tencent.mm.ui.MMActivity;
import di5.p;
import g32.i4;
import kotlin.jvm.internal.q;
import qp2.j;
import rb2.p1;
import wq4.rq0;

/* loaded from: classes.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MMActivity f302688d;

    /* renamed from: e */
    public final /* synthetic */ String f302689e;

    /* renamed from: f */
    public final /* synthetic */ p f302690f;

    /* renamed from: g */
    public final /* synthetic */ tb2.e f302691g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MMActivity mMActivity, String str, p pVar, tb2.e eVar) {
        super(0);
        this.f302688d = mMActivity;
        this.f302689e = str;
        this.f302690f = pVar;
        this.f302691g = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        rq0 rq0VarA = i4.f235504a.a(5874);
        MMActivity mMActivity = this.f302688d;
        p1 p1Var = new p1(rq0VarA, np2.c.e(mMActivity), null, 0L, 0L, 0, 0L, 0, null, 248, null);
        j.r(p1Var, this.f302688d, null, 0L, 6, null);
        ma5.g gVarJ = p1Var.j();
        gVarJ.m(mMActivity);
        return gVarJ.s(new e(mMActivity, this.f302689e, this.f302690f, this.f302691g));
    }
}
