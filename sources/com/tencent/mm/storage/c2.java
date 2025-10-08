package com.tencent.mm.storage;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.Map;

/* loaded from: classes7.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f183293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f183294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f183295f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(Map map, y0 y0Var, Context context) {
        super(0);
        this.f183293d = map;
        this.f183294e = y0Var;
        this.f183295f = context;
    }

    @Override // di5.a
    public Object invoke() {
        Map map = this.f183293d;
        String str = (String) map.get(".msg.fromusername");
        String str2 = (String) map.get(".msg.appmsg.mmreader.notify_msg.weapp_username");
        String str3 = (String) map.get(".msg.appmsg.mmreader.notify_msg.weapp_path");
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.notify_msg.weapp_version"), 0);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.notify_msg.weapp_state"), 0);
        String str4 = (String) map.get(".msg.appmsg.template_id");
        if (str4 == null) {
            str4 = "";
        }
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        StringBuilder sb6 = new StringBuilder();
        y0 y0Var = this.f183294e;
        sb6.append(y0Var.field_msgSvrId);
        sb6.append(':');
        sb6.append(str);
        sb6.append(':');
        sb6.append(y0Var.field_talker);
        sb6.append(':');
        sb6.append(str4);
        appBrandStatObject.f82714g = sb6.toString();
        if (((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(str)) {
            appBrandStatObject.f82713f = 1174;
            ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Fa(this.f183295f, str2, null, iO2, iO, str3, appBrandStatObject);
        } else {
            appBrandStatObject.f82713f = 1174;
            vj.o oVarB = bu0.z.b(str);
            ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ba(this.f183295f, str2, null, iO2, iO, str3, appBrandStatObject, oVarB == null ? null : oVarB.field_appId);
        }
        return oh5.f0.f319900a;
    }
}
