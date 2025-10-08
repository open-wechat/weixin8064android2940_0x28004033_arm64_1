package cc2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI39;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class w3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f22743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x3 f22744f;

    public w3(p8 p8Var, com.tencent.mm.plugin.finder.view.w2 w2Var, x3 x3Var) {
        this.f22742d = p8Var;
        this.f22743e = w2Var;
        this.f22744f = x3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorSensitiveWordsOption$addItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p8 p8Var = this.f22742d;
        Intent intent = new Intent(p8Var.f22521d, (Class<?>) OccupyFinderUI39.class);
        MMActivity mMActivity = p8Var.f22521d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(mMActivity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/moreaction/AnchorSensitiveWordsOption$addItem$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(mMActivity, "com/tencent/mm/plugin/finder/live/moreaction/AnchorSensitiveWordsOption$addItem$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        this.f22743e.h();
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.h4 h4Var = yc2.h0.f433913i;
        ((yc2.h0) mVarC).Nc("live_sensitive_word_button", "view_clk", null);
        x3 x3Var = this.f22744f;
        dc2.e.e(x3Var, false, 1, null);
        if (x3Var.k()) {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.i4 i4Var = yc2.i4.f434005h;
            yc2.b1[] b1VarArr = yc2.b1.f433758d;
            qa.L6(qaVar, i4Var, String.valueOf(4), null, 4, null);
        } else {
            Integer num = 1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 5);
            if (num != null) {
                num.intValue();
                jSONObject.put("type", num.intValue());
            }
            jSONObject.put("sub_element", 2);
            jSONObject.put("sub_type", 3);
            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            qa qaVar2 = (qa) mVarC3;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar2, 37L, jSONObject.toString(), null, 4, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorSensitiveWordsOption$addItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
