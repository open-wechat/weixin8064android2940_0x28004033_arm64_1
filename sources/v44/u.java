package v44;

import android.content.Context;
import b54.g0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.List;
import ph5.n0;
import r44.f0;
import s44.v0;
import tw4.e1;

/* loaded from: classes9.dex */
public final class u implements v0 {

    /* renamed from: a */
    public final /* synthetic */ v f378334a;

    /* renamed from: b */
    public final /* synthetic */ Context f378335b;

    /* renamed from: c */
    public final /* synthetic */ y44.e f378336c;

    public u(v vVar, Context context, y44.e eVar) {
        this.f378334a = vVar;
        this.f378335b = context;
        this.f378336c = eVar;
    }

    @Override // s44.v0
    public final void a(boolean z16, List list) {
        v vVar = this.f378334a;
        Context context = this.f378335b;
        if (z16) {
            kotlin.jvm.internal.o.f(context, "$context");
            vVar.getClass();
            if (list != null && (!list.isEmpty())) {
                e64.j jVar = (e64.j) n0.V(list);
                f0 f0Var = f0.f341985a;
                y44.e eVar = this.f378336c;
                b64.f fVarM = f0Var.M(eVar.field_session_id);
                y44.k kVar = y44.m.f429761f;
                if (fVarM == null) {
                    new d54.h(context, null, eVar, false, 10, null).A();
                    String field_session_id = eVar.field_session_id;
                    kotlin.jvm.internal.o.f(field_session_id, "field_session_id");
                    kVar.d(field_session_id, 104);
                } else {
                    g0.f12695a.b(context, jVar.f219177f, "greeting", eVar);
                    String field_session_id2 = eVar.field_session_id;
                    kotlin.jvm.internal.o.f(field_session_id2, "field_session_id");
                    kVar.d(field_session_id2, 103);
                }
            }
        } else {
            e1.r(context, context.getString(R.string.msg_net_error), "");
        }
        r3 r3Var = vVar.f378337d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
