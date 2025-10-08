package com.tencent.mm.feature.finder.live;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import kotlin.coroutines.Continuation;
import wq4.vi2;

@cv4.b
/* loaded from: classes9.dex */
public final class j6 extends bv4.w implements s00.b1 {

    /* renamed from: d */
    public final String f62933d = "Finder.FinderLiveUtilService";

    public boolean aa(long j16, int i16) {
        md2.k4 k4Var = md2.k4.f304092a;
        z52.k kVarG0 = ((v4) bv4.n0.c(v4.class)).dd().G0(j16);
        if (!(kVarG0.systemRowid != -1)) {
            kVarG0 = null;
        }
        if (kVarG0 != null) {
            return ah0.v.y(kVarG0.field_controlFlag, i16);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object da(android.app.Activity r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.j6.da(android.app.Activity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public String fa(vi2 value, String str, String str2, Integer num, String gmsgId) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(gmsgId, "gmsgId");
        return md2.w.f304256a.c(value, str, str2, num, gmsgId);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object ga(java.lang.String r15, int r16, java.lang.String r17, long r18, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.j6.ga(java.lang.String, int, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object ma(Context context, vi2 vi2Var, Continuation continuation) {
        md2.w wVar = md2.w.f304256a;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        md2.w.k(wVar, context, vi2Var, new md2.p(new us4.n(rVar)), true, 0, 16, null);
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public void sa(vi2 value, String eventName, String params) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(params, "params");
        md2.w.f304256a.i(value, eventName, params);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ya(Activity activity, String orderId, di5.l callback) {
        kotlin.jvm.internal.o.g(orderId, "orderId");
        kotlin.jvm.internal.o.g(callback, "callback");
        ma5.g gVarJ = new li2.c(orderId).j();
        gVarJ.K(new i6(callback));
        if (activity == 0 || !(activity instanceof MMActivity)) {
            return;
        }
        gVarJ.m((c65.b) activity);
    }
}
