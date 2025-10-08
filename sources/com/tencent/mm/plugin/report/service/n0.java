package com.tencent.mm.plugin.report.service;

import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f148958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f148959e;

    public n0(g0 g0Var, Map map, String str) {
        this.f148958d = map;
        this.f148959e = str;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        Map map = this.f148958d;
        return new JSONArray().put((map == null ? new JSONObject() : new JSONObject(map)).put("info", this.f148959e));
    }
}
