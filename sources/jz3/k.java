package jz3;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.i9;
import wq4.a21;
import wq4.hj0;
import wq4.r50;
import wq4.s12;

/* loaded from: classes4.dex */
public final class k extends c75.v {

    /* renamed from: a */
    public final Rect f285030a = new Rect();

    /* renamed from: b */
    public final Rect f285031b = new Rect();

    /* renamed from: c */
    public final /* synthetic */ a0 f285032c;

    public k(a0 a0Var) {
        this.f285032c = a0Var;
    }

    @Override // c75.v
    public boolean a(View target) {
        View viewFindViewById;
        SnsMethodCalculate.markStartTimeMs("getAdditionalCondition", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2");
        kotlin.jvm.internal.o.g(target, "target");
        Context context = this.f285032c.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (viewFindViewById = activity.findViewById(R.id.gp)) != null) {
            Rect rect = this.f285030a;
            boolean globalVisibleRect = viewFindViewById.getGlobalVisibleRect(rect);
            Rect rect2 = this.f285031b;
            boolean globalVisibleRect2 = target.getGlobalVisibleRect(rect2);
            if (globalVisibleRect && globalVisibleRect2 && rect.bottom > rect2.top) {
                float fWidth = (target.getMeasuredWidth() <= 0 || target.getMeasuredHeight() <= 0) ? 0.0f : (rect2.width() * (rect2.height() - (rect.bottom - rect2.top))) / (target.getMeasuredWidth() * target.getMeasuredHeight());
                b(target);
                boolean z16 = 0.5f <= fWidth;
                SnsMethodCalculate.markEndTimeMs("getAdditionalCondition", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2");
                return z16;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getAdditionalCondition", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2");
        return true;
    }

    @Override // c75.v
    public float b(View view) {
        SnsMethodCalculate.markStartTimeMs("getExposePercent", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2");
        kotlin.jvm.internal.o.g(view, "view");
        SnsMethodCalculate.markEndTimeMs("getExposePercent", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2");
        return 0.5f;
    }

    @Override // c75.v
    public void d(View view, long j16, long j17, boolean z16, long j18) throws JSONException {
        String str;
        String str2;
        nz3.p pVarK;
        TimeLineObject timeLineObjectM1;
        r50 r50Var;
        s12 s12Var;
        String str3;
        nz3.p pVarK2;
        TimeLineObject timeLineObjectM12;
        r50 r50Var2;
        s12 s12Var2;
        long jElapsedRealtime;
        nz3.p pVarK3;
        TimeLineObject timeLineObjectM13;
        String string;
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2");
        kotlin.jvm.internal.o.g(view, "view");
        a0 a0Var = this.f285032c;
        pz3.a data = a0Var.getData();
        if (data == null || (pVarK = data.k()) == null || (timeLineObjectM1 = pVarK.m1()) == null || (r50Var = timeLineObjectM1.ContentObj) == null || (s12Var = r50Var.f408758s) == null) {
            str = "onViewExposed";
            str2 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2";
        } else {
            if (z16) {
                long jC = kc.c();
                SnsMethodCalculate.markStartTimeMs("access$setStartExposeTimestamp$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
                a0Var.A1 = jC;
                SnsMethodCalculate.markEndTimeMs("access$setStartExposeTimestamp$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
                str = "onViewExposed";
                str2 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2";
            } else {
                SnsMethodCalculate.markStartTimeMs("access$getStartExposeTimestamp$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
                long j19 = a0Var.A1;
                SnsMethodCalculate.markEndTimeMs("access$getStartExposeTimestamp$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
                SnsMethodCalculate.markStartTimeMs("access$reportExtReport", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
                SnsMethodCalculate.markStartTimeMs("reportExtReport", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
                pz3.a data2 = a0Var.getData();
                if (data2 == null || (pVarK2 = data2.k()) == null || (timeLineObjectM12 = pVarK2.m1()) == null || (r50Var2 = timeLineObjectM12.ContentObj) == null || (s12Var2 = r50Var2.f408758s) == null) {
                    str = "onViewExposed";
                    str2 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2";
                    str3 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem";
                } else {
                    str3 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem";
                    a21 a21VarQc = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).qc(ah0.v.Y(s12Var2.getString(0)));
                    if (a21VarQc != null && a21VarQc.getBoolean(26)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Improve.FinderLiveTimelineItem", "reportExtReport: server close expose ext report, feedId=" + s12Var2.getString(2) + ", liveId=" + s12Var2.getString(0), null);
                        str = "onViewExposed";
                        str2 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2";
                    } else {
                        if (a0Var.B1 > 0) {
                            str = "onViewExposed";
                            str2 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2";
                            jElapsedRealtime = (a0Var.C1 + SystemClock.elapsedRealtime()) - a0Var.B1;
                        } else {
                            str = "onViewExposed";
                            str2 = "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$doSthSetting$1$1$2";
                            jElapsedRealtime = a0Var.C1;
                        }
                        hj0 hj0Var = new hj0();
                        hj0Var.set(0, Long.valueOf(ah0.v.Y(s12Var2.getString(2))));
                        hj0Var.set(1, s12Var2.getString(1));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("feedActionType", 117);
                        jSONObject.put("value", j19);
                        jSONObject.put("duration", j18);
                        jSONObject.put("AutoPlayDuration", jElapsedRealtime);
                        jSONObject.put("EntranceScene", 4);
                        pz3.a data3 = a0Var.getData();
                        String str4 = (data3 == null || (pVarK3 = data3.k()) == null || (timeLineObjectM13 = pVarK3.m1()) == null) ? null : timeLineObjectM13.UserName;
                        if (str4 == null) {
                            str4 = "";
                        }
                        jSONObject.put("share_username", str4);
                        hj0Var.set(3, jSONObject.toString());
                        ((j00.m) ((m00.h0) bv4.n0.c(m00.h0.class))).da(null, 18054, hj0Var);
                    }
                }
                a0Var.C1 = 0L;
                a0Var.B1 = 0L;
                String str5 = str3;
                SnsMethodCalculate.markEndTimeMs("reportExtReport", str5);
                SnsMethodCalculate.markEndTimeMs("access$reportExtReport", str5);
            }
            bv4.m mVarC = bv4.n0.c(i9.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            i9 i9Var = (i9) mVarC;
            long jY = ah0.v.Y(s12Var.getString(2));
            long jY2 = ah0.v.Y(s12Var.getString(0));
            String string2 = s12Var.getString(1);
            String string3 = s12Var.getString(3);
            String str6 = string3 == null ? "" : string3;
            long j26 = z16 ? 16L : 17L;
            ux1.k[] kVarArr = ux1.k.f376748d;
            if (z16) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("share_scene", s12Var.getInteger(44));
                string = jSONObject2.toString();
            } else {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("exp_time", (int) j18);
                jSONObject3.put("share_scene", s12Var.getInteger(44));
                string = jSONObject3.toString();
            }
            String str7 = string;
            kotlin.jvm.internal.o.d(str7);
            i9.uh(i9Var, jY, jY2, string2, str6, j26, "temp_6", 3, str7, null, 256, null);
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
