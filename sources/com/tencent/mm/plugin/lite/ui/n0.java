package com.tencent.mm.plugin.lite.ui;

import java.util.HashMap;
import xp4.m3;

/* loaded from: classes.dex */
public class n0 implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f135792a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppApiProxyUI f135793b;

    public n0(WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI, int i16) {
        this.f135793b = wxaLiteAppApiProxyUI;
        this.f135792a = i16;
    }

    @Override // xp4.m3
    public void a(int i16) {
        HashMap map = vz2.j.f387517f;
        int i17 = this.f135792a;
        com.tencent.mm.plugin.lite.api.p pVar = (com.tencent.mm.plugin.lite.api.p) map.get(Integer.valueOf(i17));
        if (pVar != null) {
            pVar.d(i16);
            map.remove(Integer.valueOf(i17));
        }
        this.f135793b.finish();
    }
}
