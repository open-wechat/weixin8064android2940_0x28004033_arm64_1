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
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import y42.t2;

/* loaded from: classes2.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s0 f305606d;

    /* renamed from: e */
    public final /* synthetic */ a f305607e;

    public e(s0 s0Var, a aVar) {
        this.f305606d = s0Var;
        this.f305607e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/servicemenu/ProfileMenuConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t2 t2Var = t2.f429717a;
        s0 s0Var = this.f305606d;
        Context context = s0Var.f20431e;
        o.f(context, "getContext(...)");
        a aVar = this.f305607e;
        t2.g(t2Var, context, aVar.f305602d, 0, null, 12, null);
        Context context2 = s0Var.f20431e;
        o.f(context2, "getContext(...)");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        b bVar = g.f305610e;
        Context context3 = s0Var.f20431e;
        o.f(context3, "getContext(...)");
        JSONObject jSONObjectA = bVar.a(context3, aVar.f305602d.f429607a);
        s1 s1Var = aVar.f305602d.f429621k;
        jSONObjectA.put("finderusername", s1Var != null ? s1Var.O0() : "");
        p5.e(p5.f230556a, al2VarJ3, "menu", 1, jSONObjectA, false, 16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/servicemenu/ProfileMenuConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
