package com.tencent.mm.plugin.game.luggage.liteapp;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.lite.w;
import gj4.e;
import i40.g0;
import org.json.JSONObject;
import vc.l;
import zc.h;
import zc.l0;

/* loaded from: classes6.dex */
public class b extends l0 {

    /* renamed from: f */
    public h f131395f;

    /* renamed from: g */
    public l f131396g;

    public b(Context context, Class cls, e eVar) {
        h hVar = (h) new hn5.b(cls, cls).d(context, eVar).f263458b;
        this.f131395f = hVar;
        this.f131396g = new l(hVar);
        this.f131395f.injectInitScript();
    }

    @Override // zc.l0
    public void a() {
        this.f131395f.destroy();
        this.f131395f = null;
    }

    @Override // zc.l0
    public void b(String str, JSONObject jSONObject) {
        if (((i) ((g0) n0.c(g0.class))).qc()) {
            ((i) ((g0) n0.c(g0.class))).getClass();
            w.l(str, jSONObject);
        }
    }

    @Override // zc.l0
    public l d() {
        return this.f131396g;
    }

    @Override // zc.l0
    public String e() {
        return this.f131395f.getUserAgent();
    }
}
