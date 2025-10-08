package com.tencent.mm.ui.conversation;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s53.d0 f194812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o5 f194813e;

    public g5(s53.d0 d0Var, o5 o5Var) {
        this.f194812d = d0Var;
        this.f194813e = o5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s53.d0 d0Var = this.f194812d;
        if (d0Var != null) {
            String str = d0Var.f351945b;
            boolean zB = kotlin.jvm.internal.o.b(str, "insert");
            ArrayList arrayList = d0Var.f351946c;
            o5 o5Var = this.f194813e;
            if (zB) {
                int size = arrayList.size();
                for (int i16 = 0; i16 < size; i16++) {
                    com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) arrayList.get(i16);
                    if (i8Var != null) {
                        o5.a(o5Var, d0Var, i8Var, true);
                    }
                }
                return;
            }
            if (kotlin.jvm.internal.o.b(str, "update")) {
                int size2 = arrayList.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    com.tencent.mm.storage.i8 i8Var2 = (com.tencent.mm.storage.i8) arrayList.get(i17);
                    if (i8Var2 != null) {
                        o5.a(o5Var, d0Var, i8Var2, false);
                    }
                }
            }
        }
    }
}
