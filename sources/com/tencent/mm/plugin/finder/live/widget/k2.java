package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jp1;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class k2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z2 f112257d;

    /* renamed from: e */
    public final /* synthetic */ rv1 f112258e;

    /* renamed from: f */
    public final /* synthetic */ FinderObject f112259f;

    /* renamed from: g */
    public final /* synthetic */ TextView f112260g;

    public k2(z2 z2Var, rv1 rv1Var, FinderObject finderObject, TextView textView) {
        this.f112257d = z2Var;
        this.f112258e = rv1Var;
        this.f112259f = finderObject;
        this.f112260g = textView;
    }

    public static final void a(String str, z2 z2Var, rv1 rv1Var, TextView textView, rv1 rv1Var2, int i16) throws Resources.NotFoundException {
        oh5.f0 f0Var;
        com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
        String string = rv1Var2.getString(4);
        if (string == null) {
            string = "";
        }
        rv1 rv1VarE = j1Var.e(str, string);
        if (rv1VarE != null) {
            rv1VarE.set(1, Integer.valueOf(rv1Var2.getInteger(1)));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            String string2 = rv1Var2.getString(4);
            j1Var.a(str, string2 != null ? string2 : "", rv1Var2);
        }
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        v52.p3 p3Var = v52.p3.f378610a;
        yc2.m1 m1Var = yc2.m1.f434097d;
        String strL = p3Var.l("temp_30", -1, null, null, null);
        String string3 = rv1Var2.getString(4);
        kotlin.jvm.internal.o.d(string3);
        FinderObject finderObject = z2Var.f113750b.X().f355581f;
        rg0.j1.d().g(new g32.s4(str, string3, i16, null, null, 102, Long.valueOf(finderObject != null ? finderObject.getId() : -1L), null, strL, null, null, null, null, 7824, null));
        rv1Var2.set(1, Integer.valueOf(rv1Var2.getInteger(1)));
        z2.a(rv1Var, textView, z2Var);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        jp1 liveInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterNextLiveInfoWidget$bindNextLiveNotice$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z2 z2Var = this.f112257d;
        String str = z2Var.f113750b.X().f355576a;
        rv1 rv1Var = this.f112258e;
        if (rv1Var.getInteger(1) == 1) {
            rv1Var.set(1, 0);
            tw4.u7.m(z2Var.f113749a.getContext(), z2Var.f113749a.getContext().getString(R.string.e0j));
            z2 z2Var2 = this.f112257d;
            rv1 rv1Var2 = this.f112258e;
            a(str, z2Var2, rv1Var2, this.f112260g, rv1Var2, 1);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y00.w0 w0Var = (y00.w0) mVarC;
            yc2.n4 n4Var = yc2.n4.f434173f;
            FinderObject finderObject = this.f112259f;
            long j16 = (finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0);
            yc2.m1 m1Var = yc2.m1.f434097d;
            String string = rv1Var.getString(3);
            if (string == null) {
                string = "";
            }
            String str2 = string;
            String string2 = rv1Var.getString(4);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("notice_type", 1);
            y00.w0.f4(w0Var, n4Var, str, j16, 0, "temp_30", null, null, null, null, str2, null, string2, jSONObject.toString(), 0L, 0, null, 58848, null);
        } else {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(z2Var.f113749a.getContext(), 1, true);
            i1Var.s(true);
            z2 z2Var3 = this.f112257d;
            i1Var.f198461i = new i2(z2Var3);
            i1Var.f198469q = new j2(this.f112258e, str, this.f112259f, z2Var3, this.f112260g);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterNextLiveInfoWidget$bindNextLiveNotice$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
