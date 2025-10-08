package com.tencent.mm.pluginsdk.ui.otherway;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.m3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import ph5.c1;

/* loaded from: classes6.dex */
public final class r implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f180556a;

    public r(t tVar) {
        this.f180556a = tVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        int i16;
        t tVar = this.f180556a;
        y60.g gVar = tVar.f180575k;
        if (gVar != null) {
            Set<u> set = gVar.f430158i;
            ArrayList arrayList = new ArrayList(ph5.d0.q(set, 10));
            for (u uVar : set) {
                Integer num = (Integer) gVar.f430159j.get(uVar.b());
                if (num == null) {
                    num = -1;
                }
                kotlin.jvm.internal.o.d(num);
                arrayList.add(gVar.a(uVar, num.intValue()));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = (String) next;
                if ((((str == null || str.length() == 0) ? 1 : 0) ^ 1) != 0) {
                    arrayList2.add(next);
                }
            }
            String strE0 = ph5.n0.e0(arrayList2, "#", null, null, 0, null, null, 62, null);
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("install_app_name_list", (String) ((oh5.n) gVar.f430156g).getValue());
            lVarArr[1] = new oh5.l("expose_app_name_list", strE0);
            u uVar2 = (u) ph5.n0.X(gVar.f430152c);
            if (uVar2 != null && uVar2.f180583i) {
                i16 = 1;
            }
            lVarArr[2] = new oh5.l("has_forward_yuanbao", Integer.valueOf(i16));
            HashMap mapH = c1.h(lVarArr);
            mapH.putAll(gVar.f430154e);
            m2.j(gVar.f430153d, "unexp app list: ".concat(strE0), null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("share_sheet_app_panel", "view_unexp", mapH, 35480);
        }
        tVar.f180575k = null;
    }
}
