package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import com.tencent.mm.media.model.AppBrandMediaSource;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h6 implements k6 {

    /* renamed from: a */
    public final /* synthetic */ String[] f77002a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f77003b;

    /* renamed from: c */
    public final /* synthetic */ Context f77004c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.p5 f77005d;

    /* renamed from: e */
    public final /* synthetic */ String f77006e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f77007f;

    /* renamed from: g */
    public final /* synthetic */ int f77008g;

    /* renamed from: h */
    public final /* synthetic */ t8 f77009h;

    /* renamed from: i */
    public final /* synthetic */ int f77010i;

    /* renamed from: j */
    public final /* synthetic */ l6 f77011j;

    public h6(l6 l6Var, String[] strArr, ArrayList arrayList, Context context, com.tencent.mm.plugin.appbrand.page.p5 p5Var, String str, JSONObject jSONObject, int i16, t8 t8Var, int i17) {
        this.f77011j = l6Var;
        this.f77002a = strArr;
        this.f77003b = arrayList;
        this.f77004c = context;
        this.f77005d = p5Var;
        this.f77006e = str;
        this.f77007f = jSONObject;
        this.f77008g = i16;
        this.f77009h = t8Var;
        this.f77010i = i17;
    }

    public void a() {
        synchronized (this.f77011j.f77079m) {
            if (!this.f77011j.f77078i.isEmpty()) {
                int i16 = 0;
                for (String str : this.f77002a) {
                    if (this.f77011j.f77078i.containsKey(str)) {
                        this.f77002a[i16] = (String) this.f77011j.f77078i.get(str);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreviewMedia", "path:%s, replace url:%s", this.f77002a[i16], str);
                    }
                    i16++;
                }
                Iterator it = this.f77003b.iterator();
                while (it.hasNext()) {
                    AppBrandMediaSource appBrandMediaSource = (AppBrandMediaSource) it.next();
                    String str2 = appBrandMediaSource.f64927g;
                    if (this.f77011j.f77078i.containsKey(str2)) {
                        String str3 = (String) this.f77011j.f77078i.get(str2);
                        appBrandMediaSource.f64927g = str3;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreviewMedia", "path:%s, replace thumbUrl:%s", str3, str2);
                    }
                }
            }
        }
        this.f77009h.a(this.f77010i, this.f77011j.C(this.f77004c, this.f77005d, this.f77006e, this.f77007f, this.f77002a, this.f77008g, this.f77003b));
    }
}
