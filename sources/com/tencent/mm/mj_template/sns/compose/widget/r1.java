package com.tencent.mm.mj_template.sns.compose.widget;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ow5;
import wq4.pw5;

/* loaded from: classes6.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ow5 f66101d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(ow5 ow5Var) {
        super(0);
        this.f66101d = ow5Var;
    }

    @Override // di5.a
    public Object invoke() {
        ow5 ow5Var = this.f66101d;
        LinkedList linkedList = ow5Var.f406859i;
        if (linkedList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (((pw5) obj).f407720d >= ow5Var.f406856f) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((pw5) it.next()).f407721e);
        }
        return arrayList2;
    }
}
