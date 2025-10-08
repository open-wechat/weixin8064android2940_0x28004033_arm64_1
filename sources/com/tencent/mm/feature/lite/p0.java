package com.tencent.mm.feature.lite;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class p0 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f63304a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f63305b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f63306c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f63307d;

    public p0(i iVar, String str, int i16, i40.f0 f0Var) {
        this.f63307d = iVar;
        this.f63304a = str;
        this.f63305b = i16;
        this.f63306c = f0Var;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
        i iVar = this.f63307d;
        if (((Integer) ((ConcurrentHashMap) iVar.f63245n).get(str)) != null && Integer.valueOf(r0.intValue() - 1).intValue() <= 0) {
            ((ConcurrentHashMap) iVar.f63245n).remove(str);
        }
        i40.f0 f0Var = this.f63306c;
        if (f0Var != null) {
            f0Var.fail();
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        i iVar = this.f63307d;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) iVar.f63245n;
        String str = this.f63304a;
        if (((Integer) concurrentHashMap.get(str)) != null && Integer.valueOf(r0.intValue() - 1).intValue() <= 0) {
            ((ConcurrentHashMap) iVar.f63245n).remove(str);
        }
        LiteAppCenter.createStore(str, wxaLiteAppInfo.path, wxaLiteAppInfo.signatureKey, this.f63305b);
        i40.f0 f0Var = this.f63306c;
        if (f0Var != null) {
            f0Var.success();
        }
    }
}
