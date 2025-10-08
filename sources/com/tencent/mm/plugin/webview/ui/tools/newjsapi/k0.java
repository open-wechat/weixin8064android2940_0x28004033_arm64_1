package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f176162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176163e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176164f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(HashMap map, gj4.j jVar, gj4.y2 y2Var) {
        super(2);
        this.f176162d = map;
        this.f176163e = jVar;
        this.f176164f = y2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str = (String) obj2;
        Integer numValueOf = Integer.valueOf(((Number) obj).intValue());
        HashMap map = this.f176162d;
        map.put("err_code", numValueOf);
        gj4.g gVar = this.f176163e.f247399d;
        gj4.y2 y2Var = this.f176164f;
        String str2 = y2Var.f247558c;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(y2Var.f247564i);
        sb6.append(':');
        if (str == null) {
            str = "fail";
        }
        sb6.append(str);
        gVar.c(str2, sb6.toString(), map);
        return oh5.f0.f319900a;
    }
}
