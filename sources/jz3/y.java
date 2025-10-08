package jz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.i9;
import wq4.jp1;

/* loaded from: classes4.dex */
public final class y extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ a0 f285190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var) {
        super(3);
        this.f285190d = a0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$stopAutoPlay$1");
        FinderObject finderObject = (FinderObject) obj;
        int iIntValue = ((Number) obj2).intValue();
        View playView = (View) obj3;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$stopAutoPlay$1");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        kotlin.jvm.internal.o.g(playView, "playView");
        StringBuilder sb6 = new StringBuilder("stopAutoPlay: liveId=");
        jp1 liveInfo = finderObject.getLiveInfo();
        sb6.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
        sb6.append(", feedId=");
        sb6.append(ah0.v.t(finderObject.getId()));
        String string = sb6.toString();
        a0 a0Var = this.f285190d;
        a0Var.x("MicroMsg.Improve.FinderLiveTimelineItem", string);
        SnsMethodCalculate.markStartTimeMs("access$setStartAutoPlayTimestamp$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        a0Var.B1 = 0L;
        SnsMethodCalculate.markEndTimeMs("access$setStartAutoPlayTimestamp$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        SnsMethodCalculate.markStartTimeMs("access$getTotalPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        long j16 = a0Var.C1;
        SnsMethodCalculate.markEndTimeMs("access$getTotalPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        SnsMethodCalculate.markStartTimeMs("access$setTotalPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        a0Var.C1 = j16 + iIntValue;
        SnsMethodCalculate.markEndTimeMs("access$setTotalPlayTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        bv4.m mVarC = bv4.n0.c(i9.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        i9 i9Var = (i9) mVarC;
        long id6 = finderObject.getId();
        jp1 liveInfo2 = finderObject.getLiveInfo();
        long j17 = liveInfo2 != null ? liveInfo2.getLong(0) : 0L;
        String username = finderObject.getUsername();
        String nickname = finderObject.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        String str = nickname;
        ux1.k[] kVarArr = ux1.k.f376748d;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("auto_time", iIntValue);
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        i9.uh(i9Var, id6, j17, username, str, 15L, "temp_6", 3, string2, null, 256, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$stopAutoPlay$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$stopAutoPlay$1");
        return f0Var;
    }
}
