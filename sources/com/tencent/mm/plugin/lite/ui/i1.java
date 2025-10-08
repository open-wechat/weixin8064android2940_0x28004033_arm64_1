package com.tencent.mm.plugin.lite.ui;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes12.dex */
public class i1 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.lite.s f135765a;

    public i1(k1 k1Var, com.tencent.mm.plugin.lite.s sVar) {
        this.f135765a = sVar;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public boolean onDispatch(long j16, String str, Object obj, int i16) {
        boolean zEquals = str.equals("setData");
        com.tencent.mm.plugin.lite.s sVar = this.f135765a;
        if (zEquals) {
            HashMap map = new HashMap();
            map.put("nativePointer", "setData from native");
            sVar.d(map);
            return false;
        }
        if (!str.equals("throwError")) {
            sVar.c(j16, i16, "dispatch from native");
            return false;
        }
        sVar.getClass();
        ((HashSet) sVar.f135533a).remove(String.format("%d_%d", Long.valueOf(j16), Integer.valueOf(i16)));
        LiteAppCenter.storeSendResult(sVar.f135535c, j16, i16, "error", com.tencent.mm.plugin.lite.s.b("throwError from native", "{}"));
        return false;
    }
}
