package com.tencent.mm.plugin.vlog.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f165600d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ m0[] f165601e;

    static {
        m0 m0Var = new m0("NO_ANIM", 0);
        f165600d = m0Var;
        m0[] m0VarArr = {m0Var, new m0("SLOW_SCALE", 1)};
        f165601e = m0VarArr;
        wh5.b.a(m0VarArr);
    }

    public m0(String str, int i16) {
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) f165601e.clone();
    }
}
