package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class k30 {

    /* renamed from: a, reason: collision with root package name */
    public static final k30 f119902a = new k30();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f119903b = oh5.h.a(i30.f119799d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f119904c = oh5.h.a(j30.f119852d);

    public final synchronized o32.g a(String title, Object obj, s20 s20Var) {
        boolean z16;
        di5.l lVar;
        kotlin.jvm.internal.o.g(title, "title");
        if (!((Boolean) ((oh5.n) f119903b).getValue()).booleanValue()) {
            return null;
        }
        boolean z17 = true;
        if (!(title.length() == 0)) {
            ArrayList arrayListB = b();
            if (!(arrayListB instanceof Collection) || !arrayListB.isEmpty()) {
                Iterator it = arrayListB.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.o.b(((o32.g) it.next()).f316324d, title)) {
                        z16 = true;
                        break;
                    }
                }
            }
            z16 = false;
            if (!z16) {
                o32.g gVar = new o32.g(obj, title);
                com.tencent.mm.sdk.platformtools.m2.j("FinderFakeConfigStore", "build fake config " + title, null);
                if (s20Var != null && (lVar = s20Var.f120374d) != null) {
                    gVar.f316319n = lVar;
                }
                String tag = s20Var != null ? s20Var.f120375e : null;
                if (tag != null && tag.length() != 0) {
                    z17 = false;
                }
                if (!z17) {
                    kotlin.jvm.internal.o.g(tag, "tag");
                    gVar.f316321p = tag;
                }
                gVar.f316322q = false;
                f119902a.b().add(gVar);
                String str = s20Var != null ? s20Var.f120371a : null;
                List list = s20Var != null ? s20Var.f120372b : null;
                List list2 = s20Var != null ? s20Var.f120373c : null;
                if (str != null && list != null && list2 != null) {
                    gVar.a(str, list, list2);
                }
                return gVar;
            }
        }
        return null;
    }

    public final ArrayList b() {
        return (ArrayList) ((oh5.n) f119904c).getValue();
    }
}
