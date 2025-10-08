package y62;

import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pw extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f431504e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rw f431505f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw(int i16, rw rwVar, Continuation continuation) {
        super(2, continuation);
        this.f431504e = i16;
        this.f431505f = rwVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pw(this.f431504e, this.f431505f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((pw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431503d;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            int iE = this.f431504e - nt0.kc.e();
            rw rwVar = this.f431505f;
            if (iE <= 0) {
                TextView textViewQ3 = rwVar.Q3();
                if (textViewQ3 != null) {
                    textViewQ3.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47477m85));
                }
                return oh5.f0.f319900a;
            }
            String strA = xi0.l.a(xi0.m.f423963a, iE, ":", iE >= 3600, false, false, 24, null);
            TextView textViewQ32 = rwVar.Q3();
            if (textViewQ32 != null) {
                textViewQ32.setText(strA);
            }
            this.f431503d = 1;
        } while (kotlinx.coroutines.j1.b(1000L, this) != aVar);
        return aVar;
    }
}
