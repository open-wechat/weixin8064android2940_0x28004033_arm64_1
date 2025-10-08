package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import wq4.al2;
import wq4.cu2;
import wq4.la0;
import wq4.vi2;

/* loaded from: classes2.dex */
public final class kf implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ rf f117031d;

    public kf(rf rfVar) {
        this.f117031d = rfVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        Object next;
        FinderItem feedObject;
        String objectNonceId;
        FinderItem feedObject2;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        sf2.j5 j5Var = (sf2.j5) holder.f20435i;
        if (j5Var instanceof sf2.b5) {
            rf rfVar = this.f117031d;
            rfVar.getClass();
            cl2.d0 d0Var = cl2.e0.f24667a;
            int i17 = kotlin.jvm.internal.o.b(rfVar.getUsername(), nt0.w1.l()) ? 1 : 3;
            String username = rfVar.getUsername();
            if (username == null) {
                username = "";
            }
            Iterator it = d0Var.h(i17, username).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((sf2.j5) next) instanceof sf2.f1) {
                        break;
                    }
                }
            }
            sf2.f1 f1Var = next instanceof sf2.f1 ? (sf2.f1) next : null;
            long j16 = (f1Var == null || (feedObject2 = f1Var.getFeedObject()) == null) ? 0L : feedObject2.field_id;
            String str = (f1Var == null || (feedObject = f1Var.getFeedObject()) == null || (objectNonceId = feedObject.getObjectNonceId()) == null) ? "" : objectNonceId;
            sf2.b5 b5Var = (sf2.b5) j5Var;
            la0 la0Var = (la0) b5Var.f355273d.getCustom(9);
            String string = la0Var != null ? la0Var.getString(0) : null;
            cu2 cu2Var = b5Var.f355273d;
            la0 la0Var2 = (la0) cu2Var.getCustom(9);
            String string2 = la0Var2 != null ? la0Var2.getString(1) : null;
            if (string == null || string2 == null) {
                return;
            }
            md2.w wVar = md2.w.f304256a;
            String username2 = rfVar.getUsername();
            vi2 vi2VarE = wVar.e(username2 == null ? "" : username2, j16, str, cu2Var, "", (la0) cu2Var.getCustom(9));
            String strH = wVar.h(vi2VarE);
            wVar.i(vi2VarE, "commodity_item", md2.w.d(wVar, vi2VarE, null, null, null, null, 30, null));
            md2.w.k(wVar, rfVar.getContext(), vi2VarE, new jf(rfVar, j5Var, string, strH, vi2VarE, holder, string2), false, 0, 24, null);
            fk2.p5 p5Var = fk2.p5.f230556a;
            al2 contextObj = rfVar.getContextObj();
            lf0.g gVar = new lf0.g();
            gVar.h("finderusername", rfVar.getUsername());
            gVar.h("productid", ah0.v.t(cu2Var.getLong(0)));
            gVar.o("from_commentscene", ((Number) ((oh5.n) rfVar.f117289n).getValue()).intValue());
            gVar.h("from_feedid", ah0.v.t(rfVar.getFromFeedId()));
            String string3 = cu2Var.getString(17);
            gVar.h("request_id", string3 != null ? string3 : "");
            p5Var.d(contextObj, "poster_prod", true, gVar);
            if (rfVar.getFromFeedId() == 0) {
                return;
            }
            HashMap map = new HashMap();
            map.put("feedActionType", 74);
            map.put("strValue", ah0.v.t(cu2Var.getLong(0)));
            rfVar.E3(j42.j.a(map));
        }
    }
}
