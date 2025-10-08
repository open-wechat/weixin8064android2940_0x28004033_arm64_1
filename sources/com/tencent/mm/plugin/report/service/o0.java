package com.tencent.mm.plugin.report.service;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class o0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f148961d;

    public o0(g0 g0Var, List list) {
        this.f148961d = list;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f148961d.iterator();
        while (it.hasNext()) {
            jSONArray.put(new JSONObject().put("info", (String) it.next()));
        }
        return jSONArray;
    }
}
