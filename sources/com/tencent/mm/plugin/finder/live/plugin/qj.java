package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class qj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od2.s4 f107990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f107991e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f107992f;

    public qj(od2.s4 s4Var, String str, String str2) {
        this.f107990d = s4Var;
        this.f107991e = str;
        this.f107992f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        od2.g4 g4Var;
        od2.s4 s4Var = this.f107990d;
        s4Var.getClass();
        String giftId = this.f107991e;
        kotlin.jvm.internal.o.g(giftId, "curGiftId");
        ArrayList arrayList = s4Var.f318538g;
        int size = arrayList.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                g4Var = null;
                break;
            }
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            z52.h hVar = (z52.h) obj;
            androidx.recyclerview.widget.h3 h3VarO0 = s4Var.f318536e.o0(i16);
            g4Var = h3VarO0 instanceof od2.g4 ? (od2.g4) h3VarO0 : null;
            if (g4Var != null && kotlin.jvm.internal.o.b(hVar.field_rewardProductId, giftId)) {
                break;
            } else {
                i16++;
            }
        }
        if (g4Var != null) {
            View view = g4Var.f318265d;
            if (view != null) {
                view.performClick();
            }
            String str = this.f107992f;
            if (str != null) {
                String str2 = str.length() > 0 ? str : null;
                if (str2 != null) {
                    kotlin.jvm.internal.o.g(giftId, "giftId");
                    g4Var.h(giftId, 2);
                    g4Var.f318201p.setUnLockContent(str2);
                }
            }
        }
    }
}
