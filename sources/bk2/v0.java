package bk2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import tw4.u7;
import yc2.f3;

/* loaded from: classes3.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y0 f16800d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f16801e;

    public v0(y0 y0Var, ViewGroup viewGroup) {
        this.f16800d = y0Var;
        this.f16801e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ek2.a0 a0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/plugin/ReplaySpeedPanelController$initOptions$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        Float f16 = tag instanceof Float ? (Float) tag : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 1.0f;
        y0 y0Var = this.f16800d;
        ((dk2.j) y0Var.business(dk2.j.class)).B = fFloatValue;
        u1 u1Var = (u1) y0Var.E3(u1.class);
        if (u1Var != null && (a0Var = u1Var.f16795q) != null) {
            a0Var.f221889a.setPlaySpeed(fFloatValue);
        }
        y0Var.O3();
        JSONObject jSONObjectB = yc2.x0.b(yc2.x0.f434680a, null, 1, null);
        jSONObjectB.put("select_type", Float.valueOf(((dk2.j) y0Var.business(dk2.j.class)).B));
        String string = jSONObjectB.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        qa qaVar = (qa) bv4.n0.c(qa.class);
        f3[] f3VarArr = f3.f433863d;
        ((yc2.h0) qaVar).sd("watch_live_speed_select", string);
        y0.N3(y0Var);
        ViewGroup viewGroup = this.f16801e;
        u7.m(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.f1v));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/plugin/ReplaySpeedPanelController$initOptions$6$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
