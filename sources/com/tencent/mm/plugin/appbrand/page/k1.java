package com.tencent.mm.plugin.appbrand.page;

import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.AppCommentModule;
import com.tencent.mm.protocal.protobuf.GetProfileInfoResponse;
import com.tencent.mm.protocal.protobuf.WxaEvaluateBasicInfo;
import java.io.IOException;
import java.util.HashMap;
import wq4.oa0;
import wq4.t15;

/* loaded from: classes6.dex */
public class k1 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ String f81699a;

    /* renamed from: b */
    public final /* synthetic */ l1 f81700b;

    /* renamed from: c */
    public final /* synthetic */ n1 f81701c;

    public k1(n1 n1Var, String str, l1 l1Var) {
        this.f81701c = n1Var;
        this.f81699a = str;
        this.f81700b = l1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        String str2;
        AppCommentModule appCommentModule;
        t15 t15Var;
        String str3;
        wq4.y1 y1Var;
        oa0 oa0Var;
        com.tencent.mm.protobuf.f fVar;
        String str4;
        String string;
        if (i16 == 0 && i17 == 0 && oVar != null && (fVar = oVar.f66621b.f66604a) != null && (fVar instanceof GetProfileInfoResponse)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "queryProfile, request success", null);
            GetProfileInfoResponse getProfileInfoResponse = (GetProfileInfoResponse) oVar.f66621b.f66604a;
            try {
                com.tencent.mm.sdk.platformtools.r4.H("appbrand_profile_info_mmkv_name" + this.f81699a).D("appbrand_profile_info_key", getProfileInfoResponse.toByteArray());
            } catch (IOException unused) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "queryProfile, encode error", null);
            }
            AppCommentModule appCommentModule2 = getProfileInfoResponse.comment_info;
            if (appCommentModule2 == null || appCommentModule2.show_menu != 1) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(this.f81701c.f81802b)) {
                    WxaEvaluateBasicInfo wxaEvaluateBasicInfo = getProfileInfoResponse.evaluate_basic_info;
                    if (wxaEvaluateBasicInfo != null) {
                        double d16 = wxaEvaluateBasicInfo.average_score;
                        if (d16 != -1.0d) {
                            string = d16 == 0.0d ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.pt) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.a4k, String.valueOf(d16));
                        }
                    }
                    appCommentModule2 = null;
                    str4 = null;
                } else {
                    string = this.f81701c.f81802b;
                }
                str4 = string;
                appCommentModule2 = null;
            } else {
                str4 = null;
            }
            t15 t15Var2 = getProfileInfoResponse.page_info;
            String str5 = getProfileInfoResponse.relate_brand_list.brand_register_title;
            wq4.y1 y1Var2 = getProfileInfoResponse.activity_info;
            oa0Var = getProfileInfoResponse.developer_service;
            appCommentModule = appCommentModule2;
            str2 = str4;
            t15Var = t15Var2;
            str3 = str5;
            y1Var = y1Var2;
        } else {
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.a34);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandMenuHeaderDataHelper", "queryProfile, request fail", null);
            str2 = string2;
            appCommentModule = null;
            t15Var = null;
            str3 = null;
            y1Var = null;
            oa0Var = null;
        }
        n1 n1Var = this.f81701c;
        n1Var.f81804d = t15Var != null && t15Var.f410400o;
        String str6 = n1Var.f81801a.f70470m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "updateDeveloperServiceInfo appId:%s", str6);
        HashMap map = n1.f81799g;
        synchronized (map) {
            if (oa0Var != null) {
                map.put(str6, oa0Var);
            } else {
                map.remove(str6);
            }
        }
        String str7 = "";
        if (oa0Var != null) {
            try {
                str7 = new String(pn5.a.b(oa0Var.toByteArray(), false));
            } catch (IOException unused2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "updateDeveloperServiceInfo, encode error", null);
            }
        }
        com.tencent.mm.sdk.platformtools.r4.H("appbrand_profile_info_mmkv_name" + str6).A("appbrand_developer_service_info_key", str7);
        ((rd5.t0) rd5.t0.f344539d).B(new j1(this, appCommentModule, str2, t15Var, str3, y1Var, oa0Var));
    }
}
