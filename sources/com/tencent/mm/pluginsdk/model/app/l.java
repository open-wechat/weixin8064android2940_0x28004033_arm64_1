package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f178724a;

    /* renamed from: b, reason: collision with root package name */
    public final List f178725b;

    /* renamed from: c, reason: collision with root package name */
    public final List f178726c;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f178727d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f178728e;

    public l() {
        this.f178725b = null;
        this.f178726c = null;
        this.f178727d = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4("AppIconServiceTimer", (com.tencent.mm.sdk.platformtools.d4) new j(this), false);
        this.f178728e = e4Var;
        this.f178724a = new k(this, rg0.j1.e().a());
        this.f178725b = new ArrayList();
        this.f178726c = new ArrayList();
        this.f178727d = new ConcurrentHashMap();
        e4Var.c(600000L, 600000L);
    }

    public void a(String str, int i16) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "push fail, appId is null", null);
            return;
        }
        d3 d3Var = new d3(str, i16);
        List list = this.f178725b;
        if (((ArrayList) list).contains(d3Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppIconService", "push, appId = " + str + ", iconType = " + i16 + " already in running list", null);
            return;
        }
        if (((ArrayList) list).size() < 5) {
            if (b(d3Var)) {
                ((ArrayList) list).add(d3Var);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppIconService", "running list has reached the max count", null);
            List list2 = this.f178726c;
            if (((ArrayList) list2).contains(d3Var)) {
                return;
            }
            ((ArrayList) list2).add(d3Var);
        }
    }

    public final boolean b(d3 d3Var) {
        boolean z16;
        String str;
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "startDownload fail, geticoninfo is null", null);
            return false;
        }
        ConcurrentHashMap concurrentHashMap = this.f178727d;
        Integer numValueOf = Integer.valueOf(x8.j1((Integer) concurrentHashMap.get(d3Var.toString()), 0));
        if (numValueOf.intValue() >= 5) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "increaseCounter fail, has reached the max try count", null);
            z16 = false;
        } else {
            concurrentHashMap.put(d3Var.toString(), Integer.valueOf(numValueOf.intValue() + 1));
            z16 = true;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "increaseCounter fail", null);
            return false;
        }
        z zVarSa = qd3.p.sa();
        String str2 = d3Var.f178634a;
        m mVarG0 = zVarSa.G0(str2);
        if (mVarG0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "push, appinfo does not exist, appId = " + str2, null);
            return false;
        }
        int i16 = d3Var.f178635b;
        if (i16 == 1) {
            String str3 = mVarG0.field_appIconUrl;
            if (str3 == null || str3.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "push, appIconUrl is null, appId = " + str2, null);
                return false;
            }
            str = mVarG0.field_appIconUrl;
        } else if (i16 == 2) {
            String str4 = mVarG0.field_appWatermarkUrl;
            if (str4 == null || str4.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "push, appWatermarkUrl is null, appId = " + str2, null);
                return false;
            }
            str = mVarG0.field_appWatermarkUrl;
        } else if (i16 == 3) {
            String str5 = mVarG0.R;
            if (str5 == null || str5.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "push, appSuggestionIconUrl is null, appId = " + str2, null);
                return false;
            }
            str = mVarG0.R;
        } else if (i16 == 4) {
            String str6 = mVarG0.f250683y0;
            if (str6 == null || str6.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "push, servicePanelIconUrl is null, appId = " + str2, null);
                return false;
            }
            str = mVarG0.f250683y0;
        } else {
            if (i16 != 5) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "push, unknown iconType = " + i16, null);
                return false;
            }
            String str7 = mVarG0.f250665l1;
            if (str7 == null || str7.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppIconService", "push, serviceListIconUrl is null, appId = " + str2, null);
                return false;
            }
            str = mVarG0.f250665l1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppIconService", "appIconUrl = " + str, null);
        ot4.d.b(new e3(this.f178724a, str2, i16, str), "AppIconService_getIcon");
        return true;
    }
}
