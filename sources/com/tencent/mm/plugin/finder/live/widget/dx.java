package com.tencent.mm.plugin.finder.live.widget;

import android.widget.LinearLayout;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import wq4.hu1;
import wq4.k52;

/* loaded from: classes3.dex */
public final class dx implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gx f111629d;

    public dx(gx gxVar) {
        this.f111629d = gxVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        hu1 hu1Var = (hu1) obj;
        md2.k4 k4Var = md2.k4.f304092a;
        boolean zT1 = k4Var.T1(hu1Var);
        gx gxVar = this.f111629d;
        if (zT1 || k4Var.Y1(hu1Var)) {
            LinearLayout linearLayout = gxVar.f111937n;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        } else {
            LinearLayout linearLayout2 = gxVar.f111937n;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            gx.N3(gxVar, (LinkedList) ((kotlinx.coroutines.flow.g3) ((zd2.l1) gxVar.business(zd2.l1.class)).f443907i).getValue(), (k52) ((kotlinx.coroutines.flow.g3) ((zd2.z0) gxVar.getStore().business(zd2.z0.class)).f444366m).getValue());
        }
        return oh5.f0.f319900a;
    }
}
