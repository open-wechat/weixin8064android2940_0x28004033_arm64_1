package com.tencent.mm.vfs;

import com.tencent.wcdb.database.SQLiteGlobal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class v {

    /* renamed from: e, reason: collision with root package name */
    public static final v f199898e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ v[] f199899f;

    /* renamed from: d, reason: collision with root package name */
    public final int f199900d;

    static {
        v vVar = new v(SQLiteGlobal.defaultJournalMode, 0, 0);
        v vVar2 = new v("LRU_EXPIRE", 1, 1);
        v vVar3 = new v("EXPIRE", 2, 2);
        f199898e = vVar3;
        v[] vVarArr = {vVar, vVar2, vVar3, new v("LRU", 3, 3)};
        f199899f = vVarArr;
        wh5.b.a(vVarArr);
    }

    public v(String str, int i16, int i17) {
        this.f199900d = i17;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f199899f.clone();
    }
}
