package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes.dex */
public final class d2 {
    public d2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, String feedIdString, String viewId, String eventId) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedIdString, "feedIdString");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(eventId, "eventId");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[4];
        String str = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(2)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", string);
        if (al2VarJ3 != null && (string2 = al2VarJ3.getString(1)) != null) {
            str = string2;
        }
        lVarArr[1] = new oh5.l("finder_context_id", str);
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        lVarArr[3] = new oh5.l("feed_id", feedIdString);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc(viewId, eventId, ph5.c1.k(lVarArr), 25496);
    }
}
