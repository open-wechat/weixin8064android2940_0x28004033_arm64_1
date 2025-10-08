package wk2;

import android.content.Context;
import com.tencent.mm.R;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.os5;

/* loaded from: classes3.dex */
public final class y4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f393149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u5 f393150e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ os5 f393151f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(u5 u5Var, os5 os5Var, Continuation continuation) {
        super(2, continuation);
        this.f393150e = u5Var;
        this.f393151f = os5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y4(this.f393150e, this.f393151f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f393149d;
        u5 u5Var = this.f393150e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String string = this.f393151f.getString(17);
            if (string == null) {
                string = "";
            }
            this.f393149d = 1;
            Context context = u5Var.f393096e.getContext();
            th5.n nVar = new th5.n(uh5.f.b(this));
            com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
            aVar2.f198335s = context.getString(R.string.m49, string);
            aVar2.f198338v = context.getString(R.string.f47962f83);
            aVar2.E = new q5(nVar);
            aVar2.f198339w = context.getString(R.string.f46319sg);
            aVar2.G = new r5(nVar);
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
            g0Var.e(aVar2);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar2.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            u5.a(u5Var);
        }
        return oh5.f0.f319900a;
    }
}
