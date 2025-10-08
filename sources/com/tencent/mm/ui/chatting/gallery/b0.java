package com.tencent.mm.ui.chatting.gallery;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f188801a;

    /* renamed from: b, reason: collision with root package name */
    public final List f188802b = new ArrayList();

    public b0(int i16, List list) {
        this.f188801a = i16;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f0 f0Var = (f0) it.next();
                if (f0Var != null) {
                    this.f188802b.add(f0Var);
                }
            }
        }
    }

    public final void a() {
        List list = this.f188802b;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((f0) it.next()).reset();
        }
        Iterator it5 = ((ArrayList) list).iterator();
        int iA = 0;
        while (it5.hasNext()) {
            f0 f0Var = (f0) it5.next();
            iA += f0Var.getWidth();
            f0Var.getWidth();
            f0Var.getPriority();
        }
        int i16 = this.f188801a;
        if (iA <= i16) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 1) {
            ph5.g0.t(arrayList, new a0());
        }
        Iterator it6 = ((ArrayList) list).iterator();
        while (it6.hasNext()) {
            f0 f0Var2 = (f0) it6.next();
            if (iA - i16 <= 0) {
                return;
            }
            int width = f0Var2.getWidth();
            if (width - f0Var2.getMinWidth() > 0) {
                iA -= width - f0Var2.a();
                f0Var2.getPriority();
                f0Var2.getWidth();
            }
        }
    }
}
