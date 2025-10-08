package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCString;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ci implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ fi f123941d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f123942e;

    /* renamed from: f */
    public final /* synthetic */ Context f123943f;

    public ci(fi fiVar, di5.l lVar, Context context) {
        this.f123941d = fiVar;
        this.f123942e = lVar;
        this.f123943f = context;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        di5.l lVar = this.f123942e;
        fi fiVar = this.f123941d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareProductWxaCoverWidget", "fetch data onCallback " + iPCString.f64406d, null);
        try {
            String value = iPCString.f64406d;
            kotlin.jvm.internal.o.f(value, "value");
            fiVar.f124199b = value;
            JSONObject jSONObject = new JSONObject(iPCString.f64406d);
            String strOptString = jSONObject.optString("feedId");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            fiVar.f124200c = strOptString;
            kotlin.jvm.internal.o.f(jSONObject.optString("nonceId"), "optString(...)");
            if (fiVar.f124200c.length() > 0) {
                lVar.invoke(fiVar.e(this.f123943f));
            } else {
                lVar.invoke(null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderShareProductWxaCoverWidget", th6, "createWidgetAsync parse result failed", new Object[0]);
            lVar.invoke(null);
        }
    }
}
