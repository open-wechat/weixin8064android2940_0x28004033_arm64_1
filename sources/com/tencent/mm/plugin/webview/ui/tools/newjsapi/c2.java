package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import java.util.Map;
import wq4.oi3;

/* loaded from: classes.dex */
public final class c2 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f175910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175911e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175912f;

    public c2(Map map, String str, String str2, gj4.j jVar, gj4.y2 y2Var) {
        this.f175910d = map;
        this.f175911e = jVar;
        this.f175912f = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        oi3 oi3Var = new oi3();
        byte[] byteArray = bundle != null ? bundle.getByteArray("responseKey") : null;
        if (byteArray == null) {
            oi3Var = null;
        } else {
            try {
                oi3Var.parseFrom(byteArray);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        gj4.j jVar = this.f175911e;
        gj4.y2 y2Var = this.f175912f;
        if (oi3Var == null) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return;
        }
        Long lValueOf = Long.valueOf(oi3Var.f406582d);
        Map map = this.f175910d;
        map.put("balance", lValueOf);
        map.put("newUserDiscount", Integer.valueOf(oi3Var.f406583e ? 1 : 0));
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
    }
}
