package com.tencent.mm.ui.contact;

import java.util.List;

/* loaded from: classes7.dex */
public class f5 implements d90.b1 {

    /* renamed from: a */
    public final /* synthetic */ g5 f193772a;

    public f5(g5 g5Var) {
        this.f193772a = g5Var;
    }

    @Override // d90.b1
    public void a(List list) {
        g5 g5Var = this.f193772a;
        if (g5Var.f193799n.size() > 0) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (!g5Var.f193799n.contains(((fs2.w) list.get(size)).f233145e)) {
                    list.remove(size);
                }
            }
        }
    }
}
