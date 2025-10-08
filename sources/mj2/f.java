package mj2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import b32.s1;
import c75.s0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import fk2.p5;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import s65.n0;
import wq4.al2;

/* loaded from: classes2.dex */
public final class f extends n0 {

    /* renamed from: a */
    public final /* synthetic */ s0 f305608a;

    /* renamed from: b */
    public final /* synthetic */ a f305609b;

    public f(s0 s0Var, a aVar) {
        this.f305608a = s0Var;
        this.f305609b = aVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        o.g(view, "view");
        if (z16) {
            s0 s0Var = this.f305608a;
            Context context = s0Var.f20431e;
            o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            b bVar = g.f305610e;
            Context context2 = s0Var.f20431e;
            o.f(context2, "getContext(...)");
            a aVar = this.f305609b;
            JSONObject jSONObjectA = bVar.a(context2, aVar.f305602d.f429607a);
            s1 s1Var = aVar.f305602d.f429621k;
            jSONObjectA.put("finderusername", s1Var != null ? s1Var.O0() : "");
            p5.e(p5.f230556a, al2VarJ3, "menu", 0, jSONObjectA, false, 16, null);
        }
    }
}
