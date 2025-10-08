package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes2.dex */
public final class xr implements oq1.b {

    /* renamed from: a */
    public final /* synthetic */ yr f99269a;

    /* renamed from: b */
    public final /* synthetic */ jz f99270b;

    /* renamed from: c */
    public final /* synthetic */ qi2.m f99271c;

    public xr(yr yrVar, jz jzVar, qi2.m mVar) {
        this.f99269a = yrVar;
        this.f99270b = jzVar;
        this.f99271c = mVar;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        String str2;
        String str3;
        HashSet hashSet = this.f99269a.f99340f;
        if (hashSet != null) {
            boolean zB = kotlin.jvm.internal.o.b(str, "view_exp");
            qi2.m mVar = this.f99271c;
            if (!zB) {
                if (kotlin.jvm.internal.o.b(str, "view_unexp")) {
                    hashSet.remove(Long.valueOf(mVar.m()));
                    return;
                }
                return;
            }
            if (hashSet.isEmpty()) {
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                oh5.l[] lVarArr = new oh5.l[4];
                String str4 = "";
                jz jzVar = this.f99270b;
                if (jzVar == null || (str2 = jzVar.f126836q) == null) {
                    str2 = "";
                }
                lVarArr[0] = new oh5.l("finder_tab_context_id", str2);
                if (jzVar != null && (str3 = jzVar.f126832o) != null) {
                    str4 = str3;
                }
                lVarArr[1] = new oh5.l("finder_context_id", str4);
                lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(jzVar != null ? jzVar.f126830m : 0));
                lVarArr[3] = new oh5.l("author_finder_username", mVar.o());
                ((kq1.a) vVar).yc("home_paid_collection", "view_exp", ph5.c1.j(lVarArr), 25496);
            }
            hashSet.add(Long.valueOf(mVar.m()));
        }
    }
}
