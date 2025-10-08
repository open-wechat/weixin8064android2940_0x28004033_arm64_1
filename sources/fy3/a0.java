package fy3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.HashMap;
import java.util.Map;
import wq4.s12;

/* loaded from: classes4.dex */
public class a0 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s12 f234088a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TimeLineObject f234089b;

    public a0(z zVar, s12 s12Var, TimeLineObject timeLineObject) {
        this.f234088a = s12Var;
        this.f234089b = timeLineObject;
    }

    @Override // tq1.a
    public Map b(String str) {
        SnsMethodCalculate.markStartTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter$3");
        HashMap map = new HashMap();
        map.put("behaviour_session_id", ((by1.g) ((iw1.f0) n0.c(iw1.f0.class))).ya());
        ((by1.g) ((iw1.f0) n0.c(iw1.f0.class))).getClass();
        map.put("finder_context_id", fx1.b.c());
        ((by1.g) ((iw1.f0) n0.c(iw1.f0.class))).getClass();
        map.put("finder_tab_context_id", fx1.b.d());
        if (this.f234088a.getInteger(13) == 1) {
            map.put("live_enter_status", 1);
        } else {
            map.put("live_enter_status", 2);
        }
        map.put("share_username", this.f234089b.UserName);
        SnsMethodCalculate.markEndTimeMs("getDynamicParams", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter$3");
        return map;
    }
}
