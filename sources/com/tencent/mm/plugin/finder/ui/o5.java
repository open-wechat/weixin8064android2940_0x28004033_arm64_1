package com.tencent.mm.plugin.finder.ui;

import java.util.Iterator;
import wq4.gx0;

/* loaded from: classes.dex */
public final class o5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ int f121875d;

    /* renamed from: e */
    public final /* synthetic */ FinderFansListUI f121876e;

    /* renamed from: f */
    public final /* synthetic */ String f121877f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(int i16, FinderFansListUI finderFansListUI, String str) {
        super(0);
        this.f121875d = i16;
        this.f121876e = finderFansListUI;
        this.f121877f = str;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj;
        if (this.f121875d == 0) {
            FinderFansListUI finderFansListUI = this.f121876e;
            Iterator it = finderFansListUI.f120885t.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (wk5.i0.o(((gx0) next).getString(2), this.f121877f, false, 2, null)) {
                    obj = next;
                    break;
                }
            }
            gx0 gx0Var = (gx0) obj;
            if (gx0Var != null) {
                ah0.v.V(new u5(finderFansListUI, gx0Var.getString(2)));
            }
        }
        return oh5.f0.f319900a;
    }
}
