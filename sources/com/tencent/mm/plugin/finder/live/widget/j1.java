package com.tencent.mm.plugin.finder.live.widget;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.go1;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class j1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ p1 f112140a;

    /* renamed from: b */
    public final /* synthetic */ String f112141b;

    public j1(p1 p1Var, String str) {
        this.f112140a = p1Var;
        this.f112141b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Object next;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        p1 p1Var = this.f112140a;
        if (i16 == 0 && fVar.f66521b == 0) {
            LinkedList list = ((go1) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getGame_user_info_list(...)");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ny2 ny2Var = (ny2) next;
                zw2 zw2Var = (zw2) ny2Var.getCustom(1);
                boolean z16 = false;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(zw2Var != null ? zw2Var.getString(0) : null)) {
                    zw2 zw2Var2 = (zw2) ny2Var.getCustom(1);
                    if (kotlin.jvm.internal.o.b(zw2Var2 != null ? zw2Var2.getString(0) : null, this.f112141b)) {
                        z16 = true;
                    }
                }
                if (z16) {
                    break;
                }
            }
            ny2 ny2Var2 = (ny2) next;
            if (ny2Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.j(p1Var.f112773m, "no game match", null);
            } else {
                String str = p1Var.f112773m;
                StringBuilder sb6 = new StringBuilder("refresh url:");
                zw2 zw2Var3 = (zw2) ny2Var2.getCustom(1);
                sb6.append(zw2Var3 != null ? zw2Var3.getString(17) : null);
                sb6.append(", hasSet:");
                zw2 zw2Var4 = (zw2) ny2Var2.getCustom(1);
                sb6.append(zw2Var4 != null ? Boolean.valueOf(zw2Var4.getBoolean(16)) : null);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                p1.N3(p1Var, ny2Var2);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(p1Var.f112773m, "CGI error", null);
        }
        return oh5.f0.f319900a;
    }
}
