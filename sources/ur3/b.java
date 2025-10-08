package ur3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import mt3.a1;
import vr3.r;

/* loaded from: classes4.dex */
public final class b implements r {

    /* renamed from: a, reason: collision with root package name */
    public final pp f375255a;

    /* renamed from: b, reason: collision with root package name */
    public vs f375256b;

    /* renamed from: c, reason: collision with root package name */
    public int f375257c;

    /* renamed from: d, reason: collision with root package name */
    public int f375258d;

    public b(pp ppVar) {
        this.f375255a = ppVar;
    }

    public ADInfo a() {
        SnsMethodCalculate.markStartTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = this.f375256b;
        ADInfo aDInfo = vsVar != null ? vsVar.f160864r : null;
        SnsMethodCalculate.markEndTimeMs("getAdInfo", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return aDInfo;
    }

    public ADXml b() {
        SnsMethodCalculate.markStartTimeMs("getAdXml", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = this.f375256b;
        ADXml aDXml = vsVar != null ? vsVar.f160865s : null;
        SnsMethodCalculate.markEndTimeMs("getAdXml", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return aDXml;
    }

    public String c() {
        SnsMethodCalculate.markStartTimeMs("getLocalId", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = this.f375256b;
        String str = vsVar != null ? vsVar.f160854h : null;
        if (str == null) {
            str = "";
        }
        SnsMethodCalculate.markEndTimeMs("getLocalId", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return str;
    }

    public long d() {
        SnsMethodCalculate.markStartTimeMs("getLongSnsId", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = this.f375256b;
        long j16 = vsVar != null ? vsVar.f160856j : 0L;
        SnsMethodCalculate.markEndTimeMs("getLongSnsId", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return j16;
    }

    public int e() {
        SnsMethodCalculate.markStartTimeMs("getPosition", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        int i16 = this.f375258d;
        SnsMethodCalculate.markEndTimeMs("getPosition", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return i16;
    }

    public a1 f() {
        l1 l1Var;
        SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        pp ppVar = this.f375255a;
        a1 a1Var = (ppVar == null || (l1Var = ppVar.f160244b) == null) ? null : l1Var.f159688c;
        SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return a1Var;
    }

    public String g() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = this.f375256b;
        String str = vsVar != null ? vsVar.f160855i : null;
        if (str == null) {
            str = "";
        }
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return str;
    }

    public SnsInfo h() {
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = this.f375256b;
        SnsInfo snsInfo = vsVar != null ? vsVar.f160842a : null;
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return snsInfo;
    }

    public SnsObject i() {
        SnsMethodCalculate.markStartTimeMs("getSnsObject", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = this.f375256b;
        SnsObject snsObject = vsVar != null ? vsVar.f160846c : null;
        SnsMethodCalculate.markEndTimeMs("getSnsObject", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return snsObject;
    }

    public pp j() {
        SnsMethodCalculate.markStartTimeMs("getTimeLineBaseAdapter", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        SnsMethodCalculate.markEndTimeMs("getTimeLineBaseAdapter", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return this.f375255a;
    }

    public TimeLineObject k() {
        SnsMethodCalculate.markStartTimeMs("getTimeLineObject", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = this.f375256b;
        TimeLineObject timeLineObject = vsVar != null ? vsVar.f160844b : null;
        SnsMethodCalculate.markEndTimeMs("getTimeLineObject", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return timeLineObject;
    }

    public String l() {
        SnsMethodCalculate.markStartTimeMs("getUsername", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = this.f375256b;
        String str = vsVar != null ? vsVar.f160870x : null;
        if (str == null) {
            str = "";
        }
        SnsMethodCalculate.markEndTimeMs("getUsername", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return str;
    }

    public int m() {
        SnsMethodCalculate.markStartTimeMs("getViewType", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        int i16 = this.f375257c;
        SnsMethodCalculate.markEndTimeMs("getViewType", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        return i16;
    }
}
