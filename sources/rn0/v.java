package rn0;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class v implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f347536a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f347537b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f347538c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f347539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f347540e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f347541f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f347542g;

    public v(String str, Context context, String str2, int i16, int i17, String str3, AppBrandStatObject appBrandStatObject) {
        this.f347536a = str;
        this.f347537b = context;
        this.f347538c = str2;
        this.f347539d = i16;
        this.f347540e = i17;
        this.f347541f = str3;
        this.f347542g = appBrandStatObject;
    }

    @Override // e65.f
    public void a(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        if (!bool.booleanValue()) {
            m2.s("MicroMsg.AppMsgBizClickHandler", "update bizInfo fail, skip launch wxa", null);
            return;
        }
        vj.o oVarB = bu0.z.b(this.f347536a);
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(oVarB == null);
        objArr[1] = oVarB == null ? "null" : oVarB.field_appId;
        m2.j("MicroMsg.AppMsgBizClickHandler", "try to launchWxa, bizInfo == null?: %b, appId: %s", objArr);
        ((oc) ((b5) bv4.n0.c(b5.class))).Ba(this.f347537b, this.f347538c, null, this.f347539d, this.f347540e, this.f347541f, this.f347542g, oVarB != null ? oVarB.field_appId : null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1908L, 1, 1L, false);
    }
}
