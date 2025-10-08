package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u70.k2;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f144665d;

    /* renamed from: e */
    public final /* synthetic */ ModImageDescriptionUI f144666e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(kotlin.jvm.internal.h0 h0Var, ModImageDescriptionUI modImageDescriptionUI) {
        super(1);
        this.f144665d = h0Var;
        this.f144666e = modImageDescriptionUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List data = (List) obj;
        kotlin.jvm.internal.o.g(data, "data");
        r3 r3Var = (r3) this.f144665d.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        ((ArrayList) this.f144666e.f144641t).addAll(data);
        ((ArrayList) this.f144666e.f144640s).addAll(data);
        ((rd5.t0) rd5.t0.f344539d).B(new c0(this.f144666e));
        ModImageDescriptionUI modImageDescriptionUI = this.f144666e;
        ArrayList arrayList = new ArrayList();
        Iterator it = data.iterator();
        while (it.hasNext()) {
            String str = ((rf3.h) it.next()).f344946h;
            if (str != null) {
                arrayList.add(str);
            }
        }
        String str2 = modImageDescriptionUI.f144631n;
        if (str2 != null) {
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(modImageDescriptionUI).a(k2.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((k2) c1VarA).I3(str2, arrayList, u70.l1.f370533d, new g0(str2, modImageDescriptionUI));
        }
        return oh5.f0.f319900a;
    }
}
