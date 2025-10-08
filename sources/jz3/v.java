package jz3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.i9;
import wq4.jp1;
import wq4.s12;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a0 f285130d;

    /* renamed from: e */
    public final /* synthetic */ jp1 f285131e;

    /* renamed from: f */
    public final /* synthetic */ int f285132f;

    /* renamed from: g */
    public final /* synthetic */ s12 f285133g;

    /* renamed from: h */
    public final /* synthetic */ FinderObject f285134h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a0 a0Var, jp1 jp1Var, int i16, s12 s12Var, FinderObject finderObject) {
        super(0);
        this.f285130d = a0Var;
        this.f285131e = jp1Var;
        this.f285132f = i16;
        this.f285133g = s12Var;
        this.f285134h = finderObject;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$1");
        StringBuilder sb6 = new StringBuilder("onFirstFrameRendStart: liveId=");
        jp1 jp1Var = this.f285131e;
        sb6.append(jp1Var.getLong(0));
        sb6.append(", position=");
        sb6.append(this.f285132f);
        sb6.append(", feedId=");
        s12 s12Var = this.f285133g;
        sb6.append(s12Var.getString(2));
        String string = sb6.toString();
        a0 a0Var = this.f285130d;
        a0Var.x("MicroMsg.Improve.FinderLiveTimelineItem", string);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        SnsMethodCalculate.markStartTimeMs("access$setStartAutoPlayTimestamp$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        a0Var.B1 = jElapsedRealtime;
        SnsMethodCalculate.markEndTimeMs("access$setStartAutoPlayTimestamp$p", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem");
        bv4.m mVarC = bv4.n0.c(i9.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        i9 i9Var = (i9) mVarC;
        long id6 = this.f285134h.getId();
        long j16 = jp1Var.getLong(0);
        String string2 = s12Var.getString(1);
        String string3 = s12Var.getString(3);
        if (string3 == null) {
            string3 = "";
        }
        String str = string3;
        ux1.k[] kVarArr = ux1.k.f376748d;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("share_scene", s12Var.getInteger(44));
        String string4 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string4, "toString(...)");
        i9.uh(i9Var, id6, j16, string2, str, 14L, "temp_6", 3, string4, null, 256, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$play$2$1");
        return f0Var;
    }
}
