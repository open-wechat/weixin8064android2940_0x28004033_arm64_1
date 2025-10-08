package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import org.json.JSONException;
import v52.y4;
import wq4.s12;

/* loaded from: classes4.dex */
public final class r extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s12 f159498a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f159499b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f159500c;

    public r(s12 s12Var, s sVar, p pVar) {
        this.f159498a = s12Var;
        this.f159499b = sVar;
        this.f159500c = pVar;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        SnsMethodCalculate.markStartTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$fillItem$5");
        kotlin.jvm.internal.o.g(view, "view");
        long jE1 = x8.E1(this.f159498a.getString(2)) + view.hashCode();
        SnsMethodCalculate.markEndTimeMs("getExposedId", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$fillItem$5");
        return jE1;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$fillItem$5");
        kotlin.jvm.internal.o.g(view, "view");
        s12 s12Var = this.f159498a;
        if (s12Var.getInteger(13) == 1 && !z16) {
            s sVar = this.f159499b;
            m2.j(s.G(sVar), "#bindActivityIcon onViewExposedListener false, cancel it", null);
            SnsMethodCalculate.markStartTimeMs("access$getRefreshActivityIconJob$p", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
            q2 q2Var = sVar.f159503v;
            SnsMethodCalculate.markEndTimeMs("access$getRefreshActivityIconJob$p", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem");
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
        }
        if (z16) {
            if (((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ca(s12Var.getString(1), view.findViewById(R.id.f4x), view.findViewById(R.id.f7y), this.f159500c.j())) {
                long jY = ah0.v.Y(s12Var.getString(2));
                int i16 = xb5.g.f422276a;
                int integer = s12Var.getInteger(22);
                ((y4) ((zb5.i0) bv4.n0.c(zb5.i0.class))).Ba(true, jY, oa.a.SHARE, ((integer == 2 || integer == 8 || integer == 16) || s12Var.getInteger(22) == 6) ? 1 : 2, 3);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.FinderLiveTimeLineItem$fillItem$5");
    }
}
