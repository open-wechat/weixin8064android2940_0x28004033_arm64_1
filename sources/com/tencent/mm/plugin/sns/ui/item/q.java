package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;
import wq4.jp1;
import wq4.s12;

/* loaded from: classes4.dex */
public final class q implements oq1.b {

    /* renamed from: a */
    public final /* synthetic */ s12 f159490a;

    /* renamed from: b */
    public final /* synthetic */ s f159491b;

    /* renamed from: c */
    public final /* synthetic */ View f159492c;

    /* renamed from: d */
    public final /* synthetic */ p f159493d;

    public q(s12 s12Var, s sVar, View view, p pVar) {
        this.f159490a = s12Var;
        this.f159491b = sVar;
        this.f159492c = view;
        this.f159493d = pVar;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        SnsMethodCalculate.markStartTimeMs("onEventOccur", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$fillItem$4$1");
        s12 finderShareObject = this.f159490a;
        int i16 = finderShareObject.getInteger(13) == 1 ? 1 : 2;
        ux1.i iVar = ux1.o.f376758a;
        kotlin.jvm.internal.o.d(str);
        kotlin.jvm.internal.o.d(map);
        if (!iVar.c(j16, str, map, i16)) {
            kotlin.jvm.internal.o.f(finderShareObject, "$finderShareObject");
            jp1 jp1Var = (jp1) finderShareObject.getCustom(24);
            s sVar = this.f159491b;
            if (!sVar.I(finderShareObject, jp1Var)) {
                if (!sVar.H(finderShareObject.getString(1), this.f159492c, this.f159493d.j())) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).rd(j16, str, iVar.h(map, i16), ph5.b0.c(26236), false);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onEventOccur", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$fillItem$4$1");
    }
}
