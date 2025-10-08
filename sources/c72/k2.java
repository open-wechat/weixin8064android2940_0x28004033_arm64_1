package c72;

import android.view.View;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.qe0;
import wq4.ux3;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class k2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f20089d;

    public k2(l2 l2Var) {
        this.f20089d = l2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        String string2;
        LinkedList linkedList;
        ve0 ve0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerTextPanelWidget$init$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l2 l2Var = this.f20089d;
        qe0 qe0Var = l2Var.f20097a.f20178q;
        String str = (qe0Var == null || (linkedList = qe0Var.f408220d) == null || (ve0Var = (ve0) ph5.n0.X(linkedList)) == null) ? null : ve0Var.f412439n;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        x xVar = l2Var.f20097a;
        f1 f1Var = (f1) ((oh5.n) xVar.B).getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 18);
        jSONObject.put("sub_type", 1);
        jSONObject.put("word_txt", str);
        ux3 ux3Var = xVar.f20179r;
        if (ux3Var == null || (string = ux3Var.getString(0)) == null) {
            string = "";
        }
        jSONObject.put("word_template_id", string);
        String string3 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        f1Var.b(string3);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_FINDER_LIVE_ANCHOR_STICKER_LAST_TEXT_ID_STRING_SYNC;
        ux3 ux3Var2 = xVar.f20179r;
        if (ux3Var2 != null && (string2 = ux3Var2.getString(0)) != null) {
            str2 = string2;
        }
        r2VarD.x(y2Var, str2);
        LiveBottomSheetPanel liveBottomSheetPanel = l2Var.f20100d;
        if (liveBottomSheetPanel != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
        e80.a1 a1Var = xVar.T3().f20065c;
        if (a1Var != null) {
            e80.a1.a(a1Var, null, 1, null);
        }
        xVar.a4("PanelConfirm");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerTextPanelWidget$init$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
