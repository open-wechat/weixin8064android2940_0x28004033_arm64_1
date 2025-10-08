package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;

/* loaded from: classes2.dex */
public final class yf implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f117524a;

    /* renamed from: b */
    public final /* synthetic */ FinderProfileTabUIC f117525b;

    public yf(ViewGroup viewGroup, FinderProfileTabUIC finderProfileTabUIC) {
        this.f117524a = viewGroup;
        this.f117525b = finderProfileTabUIC;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String str2;
        String str3;
        String str4;
        Context context = this.f117524a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        oh5.l[] lVarArr = new oh5.l[5];
        String str5 = "";
        if (jzVar == null || (str2 = jzVar.f126836q) == null) {
            str2 = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", str2);
        if (jzVar == null || (str3 = jzVar.f126832o) == null) {
            str3 = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", str3);
        if (jzVar != null && (str4 = jzVar.f126833p) != null) {
            str5 = str4;
        }
        lVarArr[2] = new oh5.l("behaviour_session_id", str5);
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(jzVar != null ? jzVar.f126830m : 0));
        lVarArr[4] = new oh5.l("finder_username", this.f117525b.t4());
        return ph5.c1.j(lVarArr);
    }
}
