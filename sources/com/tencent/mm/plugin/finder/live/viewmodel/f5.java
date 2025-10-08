package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.nc;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.dt1;
import wq4.ns0;
import y62.t9;

/* loaded from: classes.dex */
public final class f5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i5 f110644a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nc f110645b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f110646c;

    public f5(i5 i5Var, nc ncVar, int i16) {
        this.f110644a = i5Var;
        this.f110645b = ncVar;
        this.f110646c = i16;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        Object next;
        String string;
        t9 t9Var;
        Intent intent;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        LinkedList list = ((dt1) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list, "getRet_list(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ns0) next).getInteger(0) == 19) {
                break;
            }
        }
        ns0 ns0Var = (ns0) next;
        int integer = ns0Var != null ? ns0Var.getInteger(1) : 0;
        if (ns0Var == null || (string = ns0Var.getString(2)) == null) {
            string = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePostEditDescUIC", "CgiFinderLiveModBasicInfo errType:" + fVar.f66520a + " errCode:" + fVar.f66521b + ", errMsg:" + fVar.f66522c + ", retCode=" + integer + ", retMsg=" + string, null);
        int i16 = fVar.f66520a;
        i5 i5Var = this.f110644a;
        if (i16 != 0 || fVar.f66521b != 0 || integer != 0) {
            if (string.length() == 0) {
                string = i5Var.B3().getString(R.string.dc_);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            tw4.u7.h(i5Var.B3(), string);
            return oh5.f0.f319900a;
        }
        kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) i5Var.business(zd2.z0.class)).f444370q;
        nc ncVar = this.f110645b;
        ((kotlinx.coroutines.flow.g3) i2Var).i(ncVar.f112604b);
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) i5Var.business(zd2.z0.class)).f444371r).i(ncVar.f112605c);
        MMActivity mMActivityA3 = i5Var.A3();
        String str = ncVar.f112604b;
        if (mMActivityA3 != null && (intent = mMActivityA3.getIntent()) != null) {
            intent.putExtra("DESC", str);
        }
        View viewF3 = i5Var.F3(R.id.f41294fg3);
        if (viewF3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostEditDescUIC$showEdit$1$1", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostEditDescUIC$showEdit$1$1", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f110646c > 0 && (t9Var = (t9) i5Var.controller(t9.class)) != null) {
            t9.N3(t9Var, this.f110646c, null, String.valueOf(str.length()), str, 2, null);
        }
        Integer numValueOf = Integer.valueOf(((zd2.x) i5Var.business(zd2.x.class)).f444308i);
        int iIntValue = numValueOf.intValue();
        if (!(iIntValue > 0 && str.length() < iIntValue)) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue2 = numValueOf.intValue();
        t9 t9Var2 = (t9) i5Var.controller(t9.class);
        if (t9Var2 != null) {
            t9.N3(t9Var2, 4, null, null, null, 14, null);
        }
        Context contextB3 = i5Var.B3();
        int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextB3);
        b4Var.f198353c = i5Var.B3().getString(R.string.m7z, String.valueOf(iIntValue2));
        return b4Var.c();
    }
}
