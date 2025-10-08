package com.tencent.mm.plugin.appbrand.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f85373d;

    /* renamed from: e */
    public final /* synthetic */ c0 f85374e;

    public z(String str, c0 c0Var) {
        this.f85373d = str;
        this.f85374e = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = d0.f85166b;
        String str = this.f85373d;
        if (!((HashMap) map).containsKey(str)) {
            ((HashMap) map).put(str, new ArrayList());
        }
        ((List) ((HashMap) map).get(str)).add(this.f85374e);
    }
}
