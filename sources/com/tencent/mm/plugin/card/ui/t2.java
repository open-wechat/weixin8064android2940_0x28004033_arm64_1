package com.tencent.mm.plugin.card.ui;

import com.tencent.mm.plugin.card.model.CardInfo;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class t2 implements cm1.i {

    /* renamed from: a, reason: collision with root package name */
    public s2 f89785a;

    public t2(s2 s2Var) {
        this.f89785a = s2Var;
    }

    @Override // cm1.i
    public cm1.j getItem(int i16) {
        s2 s2Var = this.f89785a;
        if (s2Var != null) {
            return (CardInfo) ((ArrayList) s2Var.f89777e).get(i16);
        }
        return null;
    }

    @Override // cm1.i
    public void onCreate() {
        this.f89785a.notifyDataSetChanged();
    }

    @Override // cm1.i
    public void onDestroy() {
        s2 s2Var = this.f89785a;
        if (s2Var != null) {
            ((l4) s2Var.f89776d).release();
            s2Var.f89776d = null;
            ((ArrayList) s2Var.f89777e).clear();
            this.f89785a = null;
        }
    }

    @Override // cm1.i
    public void onNotify() {
        s2 s2Var = this.f89785a;
        if (s2Var != null) {
            s2Var.notifyDataSetChanged();
        }
    }
}
