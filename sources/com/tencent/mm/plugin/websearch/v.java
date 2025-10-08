package com.tencent.mm.plugin.websearch;

import java.util.Map;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f171671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f171672e;

    public v(d0 d0Var, Map map) {
        this.f171672e = d0Var;
        this.f171671d = map;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        d0 d0Var = this.f171672e;
        d0Var.f171502p.a(d0Var.b(this.f171671d));
    }
}
