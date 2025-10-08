package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.LinkedList;
import org.json.JSONException;
import wq4.mj6;
import wq4.nj6;

/* loaded from: classes2.dex */
public final class e40 implements pp2.m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t40 f126197a;

    public e40(t40 t40Var) {
        this.f126197a = t40Var;
    }

    @Override // pp2.m4
    public final void a(Object obj) throws JSONException {
        boolean z16;
        if (obj instanceof mj6) {
            t40 t40Var = this.f126197a;
            mj6 mj6Var = t40Var.f127846l1;
            mj6 mj6Var2 = (mj6) obj;
            t40Var.getClass();
            if (mj6Var == null || mj6Var2 == null || mj6Var.getList(6).size() != mj6Var2.getList(6).size()) {
                z16 = true;
                break;
            }
            LinkedList list = mj6Var.getList(6);
            kotlin.jvm.internal.o.f(list, "getItem(...)");
            z16 = false;
            int i16 = 0;
            for (Object obj2 : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                if (!kotlin.jvm.internal.o.b(((nj6) obj2).getString(0), ((nj6) mj6Var2.getList(6).get(i16)).getString(0))) {
                    z16 = true;
                    break;
                }
                i16 = i17;
            }
            if (z16) {
                t40Var.l4(mj6Var2);
                t40Var.f127846l1 = mj6Var2;
            }
        }
    }
}
