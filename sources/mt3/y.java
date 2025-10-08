package mt3;

import com.tencent.mm.plugin.sns.ad.adxml.AdJumpKefuConfirmInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.q84;

/* loaded from: classes4.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f306861a;

    /* renamed from: b, reason: collision with root package name */
    public LinkedList f306862b;

    /* renamed from: f, reason: collision with root package name */
    public int f306866f;

    /* renamed from: g, reason: collision with root package name */
    public q84 f306867g;

    /* renamed from: h, reason: collision with root package name */
    public float f306868h;

    /* renamed from: i, reason: collision with root package name */
    public float f306869i;

    /* renamed from: k, reason: collision with root package name */
    public int f306871k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f306872l;

    /* renamed from: o, reason: collision with root package name */
    public boolean f306875o;

    /* renamed from: p, reason: collision with root package name */
    public int f306876p;

    /* renamed from: q, reason: collision with root package name */
    public long f306877q;

    /* renamed from: r, reason: collision with root package name */
    public AdJumpKefuConfirmInfo f306878r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f306880t;

    /* renamed from: c, reason: collision with root package name */
    public String f306863c = "";

    /* renamed from: d, reason: collision with root package name */
    public String f306864d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f306865e = "";

    /* renamed from: j, reason: collision with root package name */
    public pr3.h1 f306870j = pr3.h1.f330269g;

    /* renamed from: m, reason: collision with root package name */
    public String f306873m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f306874n = -1;

    /* renamed from: s, reason: collision with root package name */
    public String f306879s = "";

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("getCanScrollToTop", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        boolean z16 = this.f306872l;
        SnsMethodCalculate.markEndTimeMs("getCanScrollToTop", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        return z16;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getClickActionType", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        int i16 = this.f306874n;
        SnsMethodCalculate.markEndTimeMs("getClickActionType", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        return i16;
    }

    public final String c() {
        SnsMethodCalculate.markStartTimeMs("getH5Url", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        String str = this.f306873m;
        SnsMethodCalculate.markEndTimeMs("getH5Url", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        return str;
    }

    public final AdJumpKefuConfirmInfo d() {
        SnsMethodCalculate.markStartTimeMs("getKefuConfirmInfo", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        AdJumpKefuConfirmInfo adJumpKefuConfirmInfo = this.f306878r;
        SnsMethodCalculate.markEndTimeMs("getKefuConfirmInfo", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        return adJumpKefuConfirmInfo;
    }

    public final q84 e() {
        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        q84 q84Var = this.f306867g;
        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        return q84Var;
    }

    public final LinkedList f() {
        SnsMethodCalculate.markStartTimeMs("getMediaObjList", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        LinkedList linkedList = this.f306862b;
        SnsMethodCalculate.markEndTimeMs("getMediaObjList", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        return linkedList;
    }

    public final pr3.h1 g() {
        SnsMethodCalculate.markStartTimeMs("getMediaType", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        pr3.h1 h1Var = this.f306870j;
        SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        return h1Var;
    }

    public final int h() {
        SnsMethodCalculate.markStartTimeMs("getSubClickPos", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        int i16 = this.f306871k;
        SnsMethodCalculate.markEndTimeMs("getSubClickPos", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        return i16;
    }

    public final ArrayList i() {
        SnsMethodCalculate.markStartTimeMs("getViewPositionAndSizeList", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        ArrayList arrayList = this.f306861a;
        SnsMethodCalculate.markEndTimeMs("getViewPositionAndSizeList", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        return arrayList;
    }

    public final void j(pr3.h1 h1Var) {
        SnsMethodCalculate.markStartTimeMs("setMediaType", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
        kotlin.jvm.internal.o.g(h1Var, "<set-?>");
        this.f306870j = h1Var;
        SnsMethodCalculate.markEndTimeMs("setMediaType", "com.tencent.mm.plugin.sns.ad.model.AdHalfScreenParameter");
    }
}
