package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.util.ArrayMap;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.w9;
import java.net.URL;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ JSONArray f76349d;

    /* renamed from: e */
    public final /* synthetic */ ICommLibReader f76350e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f76351f;

    /* renamed from: g */
    public final /* synthetic */ p5 f76352g;

    /* renamed from: h */
    public final /* synthetic */ int f76353h;

    /* renamed from: i */
    public final /* synthetic */ v0 f76354i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(JSONArray jSONArray, ICommLibReader iCommLibReader, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, p5 p5Var, int i16, v0 v0Var) {
        super(1);
        this.f76349d = jSONArray;
        this.f76350e = iCommLibReader;
        this.f76351f = tVar;
        this.f76352g = p5Var;
        this.f76353h = i16;
        this.f76354i = v0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONArray jSONArray = this.f76349d;
        ArrayMap arrayMap = new ArrayMap(jSONArray.length());
        je.c cVar = new je.c(new t0(arrayMap, this.f76352g, this.f76353h, this.f76354i), jSONArray.length());
        String string = obj != null ? obj.toString() : null;
        if (string == null || string.length() == 0) {
            cVar.a();
        } else {
            String strN = this.f76350e.n(string);
            if (strN == null || strN.length() == 0) {
                arrayMap.put(string, "file not exists");
                cVar.a();
            } else {
                com.tencent.mm.plugin.appbrand.utils.d3.b(this.f76351f, new URL("https", w9.a(R.string.fyj), string), strN, new s0(arrayMap, string, cVar));
            }
        }
        return oh5.f0.f319900a;
    }
}
