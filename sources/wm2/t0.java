package wm2;

import android.widget.CheckBox;
import java.util.HashMap;
import java.util.Map;
import ph5.c1;
import wq4.al2;

/* loaded from: classes2.dex */
public final class t0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ al2 f393647a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0 f393648b;

    public t0(al2 al2Var, x0 x0Var) {
        this.f393647a = al2Var;
        this.f393648b = x0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[4];
        al2 al2Var = this.f393647a;
        lVarArr[0] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        int i16 = 2;
        lVarArr[1] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[2] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        x0 x0Var = this.f393648b;
        if (((Boolean) ((oh5.n) x0Var.f393666p).getValue()).booleanValue()) {
            i16 = 3;
        } else if (x0Var.f393662i) {
            i16 = 1;
        } else {
            String str2 = (String) ((oh5.n) x0Var.f393667q).getValue();
            kotlin.jvm.internal.o.f(str2, "<get-topicWord>(...)");
            if (!(str2.length() > 0)) {
                i16 = 0;
            }
        }
        lVarArr[3] = new oh5.l("follow_shot_type", Integer.valueOf(i16));
        HashMap mapH = c1.h(lVarArr);
        if (kotlin.jvm.internal.o.b(str, "view_clk")) {
            CheckBox checkBox = (CheckBox) ((oh5.n) x0Var.f393659f).getValue();
            mapH.put("if_pitch_on_share_to_comment_area", !(checkBox != null && checkBox.isChecked()) ? "1" : "0");
        }
        return c1.q(mapH);
    }
}
