package com.tencent.mm.plugin.finder.live.plugin;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ri {

    /* renamed from: d, reason: collision with root package name */
    public static final ri f108111d;

    /* renamed from: e, reason: collision with root package name */
    public static final ri f108112e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ri[] f108113f;

    static {
        ri riVar = new ri("VISITOR", 0);
        f108111d = riVar;
        ri riVar2 = new ri("ANCHOR_SELECT", 1);
        f108112e = riVar2;
        ri[] riVarArr = {riVar, riVar2};
        f108113f = riVarArr;
        wh5.b.a(riVarArr);
    }

    public ri(String str, int i16) {
    }

    public static ri valueOf(String str) {
        return (ri) Enum.valueOf(ri.class, str);
    }

    public static ri[] values() {
        return (ri[]) f108113f.clone();
    }
}
