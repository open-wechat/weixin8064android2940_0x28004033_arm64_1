package com.tencent.mm.plugin.appbrand.appcache.predownload;

import android.os.SystemClock;
import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.b5;
import h21.p3;
import java.util.LinkedList;
import wq4.cg;

/* loaded from: classes8.dex */
public final class j1 extends h21.x0 {

    /* renamed from: o */
    public final /* synthetic */ String f71457o;

    /* renamed from: p */
    public final /* synthetic */ long f71458p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(String str, long j16) {
        super(str);
        this.f71457o = str;
        this.f71458p = j16;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    /* renamed from: E, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void v(int i16, int i17, String str, cg cgVar, n1 n1Var) {
        b5 b5VarG1;
        String str2 = this.f71457o;
        super.v(i16, i17, str, cgVar, n1Var);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f71458p;
        try {
            StringBuilder sb6 = new StringBuilder("preloadByQBarRawString::onCgiBack, qbarString:");
            sb6.append(str2);
            sb6.append(", errType:");
            sb6.append(i16);
            sb6.append(", errCode:");
            sb6.append(i17);
            sb6.append(", errMsg:");
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            sb6.append(" cost:");
            sb6.append(jElapsedRealtime);
            m2.j("MicroMsg.WxaAttributesBatchPreLoader", sb6.toString(), null);
            LinkedList<String> linkedList = new LinkedList();
            p3 p3Var = (p3) h9.Ma(p3.class);
            kotlin.jvm.internal.o.d(cgVar);
            p3Var.G0(113, cgVar, linkedList);
            for (String str3 : linkedList) {
                if (!(str3 == null || str3.length() == 0) && (b5VarG1 = ((p3) h9.Ma(p3.class)).G1(str3, "appInfo")) != null) {
                    try {
                        if (b5VarG1.D0().b()) {
                            com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().O(LuggageServiceType.f29143f, r5.f83584J);
                        } else {
                            com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().O(LuggageServiceType.f29142e, r5.f83584J);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.WxaAttributesBatchPreLoader", "preloadByQBarRawString::batchUpdateWithProto with qbarString:" + str2 + ", failed exception=" + e16, null);
        }
    }
}
