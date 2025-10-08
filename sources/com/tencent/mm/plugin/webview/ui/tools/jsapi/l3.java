package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public class l3 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175132e;

    public l3(y0 y0Var, gj4.y2 y2Var) {
        this.f175132e = y0Var;
        this.f175131d = y2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        HashMap map = new HashMap();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        map.put("data", str);
        this.f175132e.j5(this.f175131d, "handleHaokanAction:ok", map);
        return null;
    }
}
