package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import wq4.al2;

/* loaded from: classes2.dex */
public final class a0 implements tw4.r4 {

    /* renamed from: a */
    public final sf2.y0 f123777a;

    /* renamed from: b */
    public final Context f123778b;

    public a0(sf2.y0 commentItem, FinderItem feedObject, Context context, int i16) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(context, "context");
        this.f123777a = commentItem;
        this.f123778b = context;
    }

    @Override // tw4.r4
    public void a(View menuView, int i16, MenuItem menuItem) {
        Object obj;
        Object obj2;
        Object obj3;
        Map mapK;
        char c16;
        String string;
        long id6;
        kotlin.jvm.internal.o.g(menuView, "menuView");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        Map mapJ = ph5.c1.j(new oh5.l(1, "comment_delete"), new oh5.l(3, "comment_blacklisted"), new oh5.l(9, "comment_blacklisted_movein"), new oh5.l(10, "comment_blacklisted_and_delete"));
        sf2.y0 commentItem = this.f123777a;
        boolean z16 = commentItem instanceof sf2.z0;
        Map mapJ2 = ph5.c1.j(new oh5.l(0, "comment_copy"), new oh5.l(6, "comment_topup"), new oh5.l(2, "comment_complaint"), new oh5.l(13, "comment_all_translate"), new oh5.l(14, "comment_all_cancel_translate"), new oh5.l(17, "share_comment"));
        boolean zContainsKey = mapJ.containsKey(Integer.valueOf(menuItem.getItemId()));
        Context context = this.f123778b;
        if (zContainsKey) {
            String viewId = (String) mapJ.get(Integer.valueOf(menuItem.getItemId()));
            if (viewId == null || wk5.n0.K(viewId)) {
                return;
            }
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(viewId, "viewId");
            kotlin.jvm.internal.o.g(commentItem, "commentItem");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(menuView, viewId);
            lq1.v vVarAe = aVar.ae(menuView, 40, 25496);
            oh5.l[] lVarArr = new oh5.l[6];
            lVarArr[0] = new oh5.l("view_id", viewId);
            lVarArr[1] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
            lVarArr[2] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
            lVarArr[3] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
            lVarArr[4] = new oh5.l("comment_id", ah0.v.t(commentItem.f355659d.y0()));
            lVarArr[5] = new oh5.l("feed_id", ah0.v.t(commentItem.f355659d.field_feedId));
            ((kq1.a) vVarAe).Xd(menuView, ph5.c1.k(lVarArr));
            return;
        }
        if (mapJ2.containsKey(Integer.valueOf(menuItem.getItemId()))) {
            String viewId2 = (String) mapJ2.get(Integer.valueOf(menuItem.getItemId()));
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar2 != null ? jzVar2.J3() : null;
            int itemId = menuItem.getItemId();
            if (itemId == 13 || itemId == 14) {
                oh5.l[] lVarArr2 = new oh5.l[2];
                obj2 = "comment_scene";
                obj = "finder_context_id";
                lVarArr2[0] = new oh5.l("translate_to_language", com.tencent.mm.sdk.platformtools.k2.c(com.tencent.mm.sdk.platformtools.a3.f181960a));
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                if (z16) {
                    kotlin.jvm.internal.o.e(commentItem, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderFeedCommentHeaderContent");
                    obj3 = "finder_tab_context_id";
                    id6 = ((sf2.z0) commentItem).E.getId();
                } else {
                    obj3 = "finder_tab_context_id";
                    id6 = commentItem.f355659d.field_feedId;
                }
                lVarArr2[1] = new oh5.l("session_buffer", f3Var.Md(id6, al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
                mapK = ph5.c1.k(lVarArr2);
            } else {
                obj = "finder_context_id";
                obj2 = "comment_scene";
                obj3 = "finder_tab_context_id";
                mapK = null;
            }
            if (viewId2 == null || wk5.n0.K(viewId2)) {
                return;
            }
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(viewId2, "viewId");
            kotlin.jvm.internal.o.g(commentItem, "commentItem");
            jz jzVar3 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ32 = jzVar3 != null ? jzVar3.J3() : null;
            kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar2.pe(menuView, viewId2);
            aVar2.xd(menuView, 40, 1, false);
            oh5.l[] lVarArr3 = new oh5.l[5];
            lVarArr3[0] = new oh5.l("comment_id", ah0.v.t(commentItem.getItemId()));
            boolean z17 = true;
            lVarArr3[1] = new oh5.l("feed_id", ah0.v.t(commentItem instanceof sf2.z0 ? ((sf2.z0) commentItem).E.getId() : commentItem.f355659d.field_feedId));
            if (al2VarJ32 != null) {
                c16 = 2;
                string = al2VarJ32.getString(2);
            } else {
                c16 = 2;
                string = null;
            }
            lVarArr3[c16] = new oh5.l(obj3, string);
            lVarArr3[3] = new oh5.l(obj, al2VarJ32 != null ? al2VarJ32.getString(1) : null);
            lVarArr3[4] = new oh5.l(obj2, al2VarJ32 != null ? Integer.valueOf(al2VarJ32.getInteger(5)) : null);
            Map mapK2 = ph5.c1.k(lVarArr3);
            if (mapK != null && !mapK.isEmpty()) {
                z17 = false;
            }
            if (!z17) {
                mapK2.putAll(mapK);
            }
            aVar2.Xd(menuView, mapK2);
        }
    }
}
