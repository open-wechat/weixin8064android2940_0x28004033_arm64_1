package y62;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.t32;
import wq4.u32;
import wq4.v61;

/* loaded from: classes3.dex */
public final class u extends d72.b {

    /* renamed from: m */
    public final String f431868m;

    /* renamed from: n */
    public u32 f431869n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431868m = "Finder.AnchorRemindController";
    }

    public final void N3() throws JSONException {
        String string;
        String str = this.f431868m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onLiveCloseClick", null);
        Object obj = this.f208501e;
        View view = obj instanceof View ? (View) obj : null;
        Context context = view != null ? view.getContext() : null;
        if (context == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context);
        v1Var.j(R.layout.aho);
        TextView textView = (TextView) v1Var.f198618f.findViewById(R.id.odf);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        TextView textView2 = (TextView) v1Var.f198618f.findViewById(R.id.khs);
        kotlin.jvm.internal.o.d(textView2);
        com.tencent.mm.ui.sj.a(textView2);
        TextView textView3 = (TextView) v1Var.f198618f.findViewById(R.id.b5i);
        kotlin.jvm.internal.o.d(textView3);
        com.tencent.mm.ui.sj.a(textView3);
        textView2.setOnClickListener(new r(this, v1Var, textView));
        textView3.setOnClickListener(new s(v1Var, textView));
        com.tencent.mm.plugin.finder.live.plugin.sg sgVar = (com.tencent.mm.plugin.finder.live.plugin.sg) E3(com.tencent.mm.plugin.finder.live.plugin.sg.class);
        long j16 = sgVar != null ? sgVar.P : 0L;
        if (j16 > 0) {
            long j17 = 60;
            long j18 = j16 / j17;
            long j19 = j18 % j17;
            long j26 = j18 / j17;
            String strValueOf = String.valueOf(j19);
            String strValueOf2 = String.valueOf(j26);
            if (j26 <= 0) {
                string = context.getString(R.string.m8o, strValueOf);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else if (j19 <= 0) {
                string = context.getString(R.string.m8m, strValueOf);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else {
                string = context.getString(R.string.m8m, strValueOf2) + context.getString(R.string.m8n, strValueOf);
            }
            textView.setText(context.getString(R.string.m8k, string));
        } else {
            textView.setText(context.getString(R.string.m8l));
        }
        u32 u32Var = this.f431869n;
        if (u32Var != null && u32Var.getBoolean(0)) {
            String string2 = u32Var.getString(1);
            if (!(string2 == null || string2.length() == 0)) {
                String string3 = u32Var.getString(1);
                if (string3 == null) {
                    string3 = "";
                }
                textView.setText(string3);
            }
        }
        StringBuilder sb6 = new StringBuilder("wording:");
        sb6.append((Object) textView.getText());
        sb6.append(", enable:");
        u32 u32Var2 = this.f431869n;
        sb6.append(u32Var2 != null ? Boolean.valueOf(u32Var2.getBoolean(0)) : null);
        sb6.append(",guide_wording:");
        u32 u32Var3 = this.f431869n;
        sb6.append(u32Var3 != null ? u32Var3.getString(1) : null);
        sb6.append(", duration:");
        com.tencent.mm.plugin.finder.live.plugin.sg sgVar2 = (com.tencent.mm.plugin.finder.live.plugin.sg) E3(com.tencent.mm.plugin.finder.live.plugin.sg.class);
        sb6.append(sgVar2 != null ? sgVar2.P : 0L);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.L1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 1);
        jSONObject.put("words", textView.getText());
        pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        v1Var.q();
        com.tencent.mm.sdk.platformtools.m2.j(str, "onLiveCloseClick show bottomSheet", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        com.tencent.mm.sdk.platformtools.m2.j(this.f431868m, "startPollingCloseLiveGuideInfo", null);
        qb2.nc.f334695h.e(33, new t32(), new t(this, u32.class), true);
    }
}
