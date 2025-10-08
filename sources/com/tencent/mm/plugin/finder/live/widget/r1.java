package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONException;
import wq4.zo1;

/* loaded from: classes3.dex */
public final class r1 extends s65.m0 {

    /* renamed from: a */
    public final /* synthetic */ f2 f112980a;

    public r1(f2 f2Var) {
        this.f112980a = f2Var;
    }

    @Override // s65.m0
    public boolean d() {
        return false;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) throws JSONException {
        f2 f2Var;
        String string;
        zo1 zo1Var;
        String string2;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = "";
            f2Var = this.f112980a;
            if (!zHasNext) {
                break;
            }
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            t1 t1Var = h3Var instanceof t1 ? (t1) h3Var : null;
            if (t1Var != null) {
                LinkedHashSet linkedHashSet = f2Var.f111745e;
                zo1 zo1Var2 = t1Var.f113177d;
                if (zo1Var2 != null && (string2 = zo1Var2.getString(0)) != null) {
                    str = string2;
                }
                if (!linkedHashSet.contains(str) && (zo1Var = t1Var.f113177d) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(f2Var.f111743c, "report expose nickname " + zo1Var.getString(1), null);
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ta(yc2.r3.f434484e, zo1Var.getInteger(5), zo1Var.getString(0));
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ta(yc2.r3.f434486g, zo1Var.getInteger(5), zo1Var.getString(0));
                }
            }
        }
        if (f2Var.f111745e.size() > 0) {
            f2Var.f111745e.clear();
        }
        LinkedHashSet linkedHashSet2 = f2Var.f111745e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : exposedHolders) {
            if (obj instanceof t1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            zo1 zo1Var3 = ((t1) it5.next()).f113177d;
            if (zo1Var3 == null || (string = zo1Var3.getString(0)) == null) {
                string = "";
            }
            arrayList2.add(string);
        }
        linkedHashSet2.addAll(arrayList2);
    }
}
