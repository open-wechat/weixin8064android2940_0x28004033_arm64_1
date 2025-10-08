package com.tencent.mm.pluginsdk.model.app;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f178667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f3 f178668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f178669f;

    public g(f fVar, int i16, f3 f3Var) {
        this.f178669f = fVar;
        this.f178667d = i16;
        this.f178668e = f3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f178669f;
        Map map = fVar.f178655d;
        int i16 = this.f178667d;
        if (!((HashMap) map).containsKey(Integer.valueOf(i16))) {
            ((HashMap) fVar.f178655d).put(Integer.valueOf(i16), new HashSet());
        }
        if (((HashMap) fVar.f178655d).get(Integer.valueOf(i16)) != null) {
            Set set = (Set) ((HashMap) fVar.f178655d).get(Integer.valueOf(i16));
            f3 f3Var = this.f178668e;
            if (set.contains(f3Var)) {
                return;
            }
            ((Set) ((HashMap) fVar.f178655d).get(Integer.valueOf(i16))).add(f3Var);
        }
    }
}
