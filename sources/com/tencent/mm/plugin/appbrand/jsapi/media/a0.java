package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class a0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f76860a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f76861b;

    public a0(ArrayList arrayList, r0 r0Var) {
        this.f76860a = arrayList;
        this.f76861b = r0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        r0 r0Var;
        ArrayList arrayList = this.f76860a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            r0Var = this.f76861b;
            if (!zHasNext) {
                break;
            }
            if (ue.u.b(r0Var.f77175a.getContext(), r0Var.f77175a, (String) it.next())) {
                it.remove();
            }
        }
        if (arrayList.isEmpty()) {
            return Boolean.TRUE;
        }
        Activity activityA = mt4.a.a(r0Var.f77175a.getContext());
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ChooseMediaWorkFlow", "step:requestPermission, context !is Activity", null);
            e65.u.b().a(new IllegalStateException("fail:internal error invalid android context"));
            return Boolean.FALSE;
        }
        e65.b bVarB = e65.u.b();
        bVarB.b();
        ue.h.a(activityA).i(r0Var.f77175a, (String[]) arrayList.toArray(new String[0]), new z(bVarB, arrayList));
        return Boolean.FALSE;
    }
}
