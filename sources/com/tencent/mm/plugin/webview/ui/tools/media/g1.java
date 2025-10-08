package com.tencent.mm.plugin.webview.ui.tools.media;

import gj4.y2;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f175721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 f175722e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f175723f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(HashMap map, com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0Var, y2 y2Var) {
        super(2);
        this.f175721d = map;
        this.f175722e = y0Var;
        this.f175723f = y2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj2;
        Integer numValueOf = Integer.valueOf(((Number) obj).intValue());
        HashMap map = this.f175721d;
        map.put("err_code", numValueOf);
        StringBuilder sb6 = new StringBuilder();
        y2 y2Var = this.f175723f;
        sb6.append(y2Var.f247564i);
        sb6.append(':');
        if (str == null) {
            str = "fail";
        }
        sb6.append(str);
        this.f175722e.j5(y2Var, sb6.toString(), map);
        return oh5.f0.f319900a;
    }
}
