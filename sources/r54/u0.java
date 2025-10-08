package r54;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StatusSquareUpdateEvent;
import org.json.JSONException;
import s44.r1;
import tw4.t4;

/* loaded from: classes10.dex */
public final class u0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f342595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f342596e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b64.f f342597f;

    public u0(e1 e1Var, Context context, b64.f fVar) {
        this.f342595d = e1Var;
        this.f342596e = context;
        this.f342597f = fVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        u44.c.f369894a.e(false);
        int itemId = menuItem.getItemId();
        s44.k1 k1Var = s44.k1.f351836a;
        f64.o oVar = f64.o.f226133a;
        Context context = this.f342596e;
        b64.f fVar = this.f342597f;
        e1 e1Var = this.f342595d;
        if (itemId == R.id.jgy) {
            e1Var.getClass();
            if (fVar != null) {
                new s44.d1();
                s44.d1 d1VarV = e1Var.v(true);
                d1VarV.f218992s = 1;
                d1VarV.f218993t = tf1.a.a();
                d1VarV.E = fVar.field_StatusID;
                d1VarV.f218999z = p64.i.a().G();
                k1Var.b(context, d1VarV, null);
                t54.d0 d0Var = t54.e0.f361620c;
                String field_StatusID = fVar.field_StatusID;
                kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
                d0Var.a(field_StatusID);
            }
            if (r1.h()) {
                new StatusSquareUpdateEvent().e();
            }
            f64.o.g(oVar, this.f342596e, 35L, null, this.f342597f, 0L, 0L, 0L, 0L, null, null, e1Var.f342486d.f351826g, 1012, null);
            return;
        }
        if (itemId == R.id.jhb) {
            if (r1.h()) {
                new StatusSquareUpdateEvent().e();
            }
            e1Var.getClass();
            new Bundle();
            s44.d1 d1VarV2 = e1Var.v(false);
            e1Var.m();
            m1 m1Var = m1.f342563d;
            d1VarV2.f218985i = 3L;
            k1Var.b(context, d1VarV2, null);
            f64.o.f(oVar, 16L, null, null, 0L, null, 0L, 62, null);
            f64.o.g(oVar, this.f342596e, 32L, null, this.f342597f, 0L, 0L, 0L, 0L, null, null, e1Var.f342486d.f351826g, 1012, null);
            return;
        }
        if (itemId == R.id.jgq) {
            if (r1.h()) {
                new StatusSquareUpdateEvent().e();
            }
            if (fVar != null) {
                String field_StatusID2 = fVar.field_StatusID;
                kotlin.jvm.internal.o.f(field_StatusID2, "field_StatusID");
                t54.a aVar = new t54.a(field_StatusID2, 1);
                e1.b(e1Var, 5967);
                rg0.j1.d().g(aVar);
                e1Var.R = tw4.e1.P(context, context.getString(R.string.f49111jv4), context.getString(R.string.f49111jv4), false, false, new t0(aVar, e1Var));
                f64.o.g(oVar, context, 33L, null, fVar, 0L, 0L, 0L, 0L, null, null, e1Var.f342486d.f351826g, 1012, null);
            }
        }
    }
}
