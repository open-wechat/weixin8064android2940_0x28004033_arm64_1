package com.tencent.mm.pluginsdk.model.app;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f178681d;

    /* renamed from: e */
    public final /* synthetic */ f3 f178682e;

    /* renamed from: f */
    public final /* synthetic */ f f178683f;

    public h(f fVar, int i16, f3 f3Var) {
        this.f178683f = fVar;
        this.f178681d = i16;
        this.f178682e = f3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f178683f;
        Map map = fVar.f178655d;
        int i16 = this.f178681d;
        if (((HashMap) map).get(Integer.valueOf(i16)) != null) {
            ((Set) ((HashMap) fVar.f178655d).get(Integer.valueOf(i16))).remove(this.f178682e);
        }
    }
}
