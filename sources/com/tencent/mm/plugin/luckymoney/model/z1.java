package com.tencent.mm.plugin.luckymoney.model;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class z1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f137041d;

    /* renamed from: e */
    public final /* synthetic */ long f137042e;

    /* renamed from: f */
    public final /* synthetic */ a2 f137043f;

    public z1(a2 a2Var, String str, long j16) {
        this.f137043f = a2Var;
        this.f137041d = str;
        this.f137042e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        fm3 fm3Var;
        a2 a2Var = this.f137043f;
        View view = a2Var.f136497c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$22$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/model/LuckyMoneyEnvelopeLogic$22$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        d3.f136561a.f(a2Var.f136498d, this.f137041d, a2Var.f136499e);
        em3 em3Var = a2Var.f136500f;
        if (em3Var == null || (fm3Var = em3Var.f398299g) == null) {
            return;
        }
        int i16 = a2Var.f136498d;
        long j16 = this.f137042e;
        if (i16 == 11) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var.G, 1, 8, Long.valueOf(j16));
        } else if (i16 == 10) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, fm3Var.F, 1, 7, Long.valueOf(j16));
        }
    }
}
