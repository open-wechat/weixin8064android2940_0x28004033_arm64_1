package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.gk1;
import wq4.jy2;
import wq4.qs3;
import wq4.tx2;

/* loaded from: classes3.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f112678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qs3 f112679e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gk1 f112680f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f112681g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Integer f112682h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(r4 r4Var, qs3 qs3Var, gk1 gk1Var, int i16, Integer num) {
        super(0);
        this.f112678d = r4Var;
        this.f112679e = qs3Var;
        this.f112680f = gk1Var;
        this.f112681g = i16;
        this.f112682h = num;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        qs3 qs3Var;
        tx2 tx2Var;
        LinkedList list;
        Object next;
        r4 r4Var = this.f112678d;
        androidx.lifecycle.j0 j0Var = ((zd2.v0) r4Var.f112990c.P0(zd2.v0.class)).W5;
        qs3 qs3Var2 = this.f112679e;
        String string = qs3Var2.getString(0);
        if (string == null) {
            string = "";
        }
        j0Var.postValue(string);
        gk1 gk1Var = this.f112680f;
        if (gk1Var != null) {
            gk1Var.set(1, Integer.valueOf(qs3Var2.getInteger(1)));
        }
        if (qs3Var2.getInteger(1) == 7) {
            jy2 jy2Var = (jy2) qs3Var2.getCustom(2);
            if (jy2Var != null) {
                jy2Var.set(1, Integer.valueOf(this.f112681g));
            }
            zd2.v0 v0Var = (zd2.v0) r4Var.f112990c.P0(zd2.v0.class);
            jy2 jy2Var2 = (jy2) qs3Var2.getCustom(2);
            gk1 gk1Var2 = v0Var.f444216s2;
            if (gk1Var2 == null || (tx2Var = (tx2) gk1Var2.getCustom(0)) == null || (list = tx2Var.getList(0)) == null) {
                qs3Var = null;
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((qs3) next).getInteger(1) == 7) {
                        break;
                    }
                }
                qs3Var = (qs3) next;
            }
            if (qs3Var != null) {
                qs3Var.set(2, jy2Var2);
            }
        } else if (qs3Var2.getInteger(1) == 1) {
            ViewGroup viewGroup = r4Var.f112988a;
            tw4.u7.i(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.cz7), R.raw.icons_filled_done);
            aj0.c.e(r4Var.f112989b, aj0.b.N2, null, 2, null);
        }
        int integer = qs3Var2.getInteger(1);
        Integer num = this.f112682h;
        if (integer == 7) {
            if (num != null && num.intValue() == 7) {
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.h0.Vc((yc2.h0) mVarC, yc2.z2.f434734g, this.f112681g, null, 4, null);
            } else {
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.h0.Vc((yc2.h0) mVarC2, yc2.z2.f434733f, this.f112681g, null, 4, null);
            }
        } else if (num != null && num.intValue() == 7) {
            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            yc2.h0.Vc((yc2.h0) mVarC3, yc2.z2.f434732e, 0, null, 6, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(r4Var.f112991d, "onSuccess", null);
        return oh5.f0.f319900a;
    }
}
