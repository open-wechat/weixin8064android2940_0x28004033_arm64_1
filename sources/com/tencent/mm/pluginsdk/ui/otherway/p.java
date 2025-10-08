package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class p implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f180551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f180552e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f180553f;

    public p(ArrayList arrayList, t tVar, Context context) {
        this.f180551d = arrayList;
        this.f180552e = tVar;
        this.f180553f = context;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        oh5.f0 f0Var;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f180551d;
        u uVar = (u) ph5.n0.Y(arrayList, i16);
        t tVar = this.f180552e;
        if (uVar != null) {
            y60.g gVar = tVar.f180575k;
            if (gVar != null) {
                gVar.b(uVar);
            }
            tVar.b(this.f180553f, uVar);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s(tVar.g(), "onItemClick, position: " + i16 + ", dataList size: " + arrayList.size(), null);
        }
    }
}
