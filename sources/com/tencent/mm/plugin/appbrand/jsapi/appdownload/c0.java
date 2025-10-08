package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
public class c0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f74482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f74483e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f74484f;

    public c0(e0 e0Var, t8 t8Var, int i16) {
        this.f74484f = e0Var;
        this.f74482d = t8Var;
        this.f74483e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        int i16 = this.f74483e;
        t8 t8Var = this.f74482d;
        if (iPCString == null || iPCString.f64406d == null) {
            t8Var.a(i16, null);
            return;
        }
        HashMap map = new HashMap();
        try {
            map.put("result", new JSONArray(iPCString.f64406d));
        } catch (JSONException unused) {
        }
        t8Var.a(i16, this.f74484f.r("ok", map));
    }
}
