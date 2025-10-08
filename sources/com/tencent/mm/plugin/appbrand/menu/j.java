package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import tw4.g4;
import tw4.o4;
import wq4.ao5;
import wq4.ho5;
import wq4.oa0;

/* loaded from: classes6.dex */
public class j implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oa0 f81009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f81010e;

    public j(m mVar, oa0 oa0Var, Context context) {
        this.f81009d = oa0Var;
        this.f81010e = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        LinkedList linkedList = this.f81009d.f406392e;
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        Context context = this.f81010e;
        String strF = k2.f(context);
        boolean z16 = !x8.K0(strF) && strF.equalsIgnoreCase("en");
        m2.j("MicroMsg.MenuDelegate_DeveloperService", "curLang:%s", strF);
        Iterator it = linkedList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            ao5 ao5Var = (ao5) it.next();
            String str = z16 ? ao5Var.f394954h : ao5Var.f394952f;
            if (ao5Var.f394950d == 2) {
                g4Var.f(i16, x8.K0(str) ? context.getString(R.string.f46060ki) : str);
            } else {
                g4Var.f(i16, x8.K0(str) ? "" : str);
            }
            ho5 ho5Var = ao5Var.f394953g;
            m2.j("MicroMsg.MenuDelegate_DeveloperService", "service_name\uff1a%s, itemAppId:%s, miniProgramType:%d", str, ho5Var != null ? ho5Var.f400932d : "", Integer.valueOf(ho5Var != null ? ho5Var.f400934f : 0));
            i16++;
        }
    }
}
