package y62;

import android.widget.TextView;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ye4;

/* loaded from: classes3.dex */
public final class mw extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f431292d;

    /* renamed from: e */
    public int f431293e;

    /* renamed from: f */
    public final /* synthetic */ rw f431294f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw(rw rwVar, Continuation continuation) {
        super(2, continuation);
        this.f431294f = rwVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new mw(this.f431294f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((mw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ye4 ye4Var;
        String string;
        wq4.h7 h7Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431293e;
        rw rwVar = this.f431294f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            TextView textViewQ3 = rwVar.Q3();
            if (textViewQ3 != null) {
                textViewQ3.setTextSize(2, 11.0f);
            }
            ye4 ye4Var2 = (ye4) ((zd2.c6) rwVar.business(zd2.c6.class)).f443663t1.getValue();
            this.f431292d = ye4Var2;
            this.f431293e = 1;
            if (rw.N3(rwVar, ye4Var2, this) == aVar) {
                return aVar;
            }
            ye4Var = ye4Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ye4Var = (ye4) this.f431292d;
            ResultKt.throwOnFailure(obj);
        }
        MMPAGView mMPAGViewO3 = rwVar.O3();
        if (mMPAGViewO3 != null) {
            yi.j jVarA = pe2.d.f326752a.a();
            if (ye4Var == null || (h7Var = (wq4.h7) ye4Var.getCustom(3)) == null || (string = h7Var.getString(0)) == null) {
                string = "";
            }
            yi.j.c(jVarA, string, mMPAGViewO3, rwVar.f431654m, null, 8, null);
            mMPAGViewO3.setProgress(1.0d);
            mMPAGViewO3.d();
        }
        return oh5.f0.f319900a;
    }
}
