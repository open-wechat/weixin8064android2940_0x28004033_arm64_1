package com.tencent.mm.plugin.wallet_core.utils;

/* loaded from: classes8.dex */
public final class m0 extends Enum {

    /* renamed from: e */
    public static final l0 f170895e;

    /* renamed from: f */
    public static final m0 f170896f;

    /* renamed from: g */
    public static final m0 f170897g;

    /* renamed from: h */
    public static final m0 f170898h;

    /* renamed from: i */
    public static final m0 f170899i;

    /* renamed from: m */
    public static final m0 f170900m;

    /* renamed from: n */
    public static final m0 f170901n;

    /* renamed from: o */
    public static final m0 f170902o;

    /* renamed from: p */
    public static final m0 f170903p;

    /* renamed from: q */
    public static final /* synthetic */ m0[] f170904q;

    /* renamed from: d */
    public final int f170905d;

    static {
        m0 m0Var = new m0("Unknown", 0, 0);
        f170896f = m0Var;
        m0 m0Var2 = new m0("Single", 1, 1);
        f170897g = m0Var2;
        m0 m0Var3 = new m0("EnterpriseSingle", 2, 2);
        f170898h = m0Var3;
        m0 m0Var4 = new m0("Group", 3, 3);
        f170899i = m0Var4;
        m0 m0Var5 = new m0("EnterpriseGroup", 4, 4);
        f170900m = m0Var5;
        m0 m0Var6 = new m0("Timeline", 5, 5);
        f170901n = m0Var6;
        m0 m0Var7 = new m0("EnterpriseTimeline", 6, 6);
        f170902o = m0Var7;
        m0 m0Var8 = new m0("EnterpriseCustomSession", 7, 7);
        f170903p = m0Var8;
        m0[] m0VarArr = {m0Var, m0Var2, m0Var3, m0Var4, m0Var5, m0Var6, m0Var7, m0Var8};
        f170904q = m0VarArr;
        wh5.b.a(m0VarArr);
        f170895e = new l0(null);
    }

    public m0(String str, int i16, int i17) {
        super(str, i16);
        this.f170905d = i17;
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) f170904q.clone();
    }
}
