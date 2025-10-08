package com.tencent.mm.plugin.taskbar.ui;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;

/* loaded from: classes9.dex */
public final class m2 implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f162744d;

    public m2(o2 o2Var) {
        this.f162744d = o2Var;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, ht4.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "received taskBarOnStorageChangeListener", null);
        o2 o2Var = this.f162744d;
        o2Var.b(true, 300L);
        int i16 = u0Var.f264843b;
        if (i16 != 5) {
            if (i16 == 2) {
                Object obj = u0Var.f264845d;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.multitask.model.MultiTaskInfo");
                o2Var.g((MultiTaskInfo) obj, 0, 1, 1);
                return;
            }
            return;
        }
        Object obj2 = u0Var.f264845d;
        if (obj2 != null) {
            x34.n0 n0Var = (x34.n0) obj2;
            int i17 = n0Var.f419884b;
            if (i17 == 2 || i17 == 3) {
                MultiTaskInfo multiTaskInfo = n0Var.f419883a;
                if (multiTaskInfo != null) {
                    o2Var.g(multiTaskInfo, 0, 2, i17);
                } else {
                    kotlin.jvm.internal.o.o("multiTaskInfo");
                    throw null;
                }
            }
        }
    }
}
