package com.tencent.mm.plugin.appbrand.task;

import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final Map f84007a;

    public z() {
        EnumMap enumMap = new EnumMap(v0.class);
        this.f84007a = enumMap;
        v0 v0Var = v0.WASERVICE;
        c0 c0Var = c0.NOT_PRELOAD;
        enumMap.put((EnumMap) v0Var, (v0) new a0(2, c0Var));
        enumMap.put((EnumMap) v0.WAGAME, (v0) new a0(2, c0Var));
    }

    public c0 a(v0 v0Var) {
        a0 a0Var = (a0) ((EnumMap) this.f84007a).get(v0Var);
        if (a0Var != null) {
            return a0Var.f83794b;
        }
        return null;
    }

    public void b(v0 v0Var, int i16, c0 c0Var) {
        ((EnumMap) this.f84007a).put((EnumMap) v0Var, (v0) new a0(i16, c0Var));
    }

    public void c(v0 v0Var, c0 c0Var) {
        Map map = this.f84007a;
        a0 a0Var = (a0) ((EnumMap) map).get(v0Var);
        ((EnumMap) map).put((EnumMap) v0Var, (v0) new a0((a0Var == null || c0.NOT_PRELOAD == c0Var) ? 2 : a0Var.f83793a, c0Var));
    }
}
