package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.h40;

/* loaded from: classes9.dex */
public final class te implements com.tencent.mm.ui.qc {

    /* renamed from: d */
    public final /* synthetic */ ze f103215d;

    /* renamed from: e */
    public final /* synthetic */ boolean f103216e;

    public te(ze zeVar, boolean z16) {
        this.f103215d = zeVar;
        this.f103216e = z16;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        String string;
        String string2;
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            int i18 = 0;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            if (!stringArrayListExtra.isEmpty()) {
                HashMap map = new HashMap();
                ze zeVar = this.f103215d;
                h40 h40Var = zeVar.T;
                String str = "";
                if (h40Var == null || (string = h40Var.getString(0)) == null) {
                    string = "";
                }
                map.put("activityId", string);
                map.put("is_fast_share", "0");
                map.put("share_type", "1");
                map.put("enter_sence", zeVar.P);
                StringBuilder sb6 = new StringBuilder();
                for (Object obj : stringArrayListExtra) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str2 = (String) obj;
                    if (i18 == 0) {
                        sb6.append(str2);
                    } else {
                        sb6.append("#" + str2);
                    }
                    i18 = i19;
                }
                String string3 = sb6.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                map.put("share_wx_username", string3);
                h40 h40Var2 = zeVar.T;
                if (h40Var2 != null && (string2 = h40Var2.getString(21)) != null) {
                    str = string2;
                }
                map.put("resource_id", str);
                map.put("enter_sence", zeVar.P);
                map.put("share_content_type", this.f103216e ? "2" : "1");
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.j5((pp2.qa) mVarC, yc2.q1.Q1, map, zeVar.Z, zeVar.f105402p0, null, null, false, 112, null);
            }
        }
    }
}
