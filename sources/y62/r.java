package y62;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f431580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f431581e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f431582f;

    public r(u uVar, com.tencent.mm.ui.widget.dialog.v1 v1Var, TextView textView) {
        this.f431580d = uVar;
        this.f431581e = v1Var;
        this.f431582f = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/AnchorRemindController$onLiveCloseClick$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.L1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 3);
        jSONObject.put("words", this.f431582f.getText());
        pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        com.tencent.mm.plugin.finder.live.plugin.d5 d5Var = (com.tencent.mm.plugin.finder.live.plugin.d5) this.f431580d.E3(com.tencent.mm.plugin.finder.live.plugin.d5.class);
        if (d5Var != null) {
            d5Var.s1();
        }
        this.f431581e.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/AnchorRemindController$onLiveCloseClick$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
