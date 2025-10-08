package jp1;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static final u f281696d;

    /* renamed from: e, reason: collision with root package name */
    public static final u f281697e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f281698f;

    /* renamed from: g, reason: collision with root package name */
    public static final u f281699g;

    /* renamed from: h, reason: collision with root package name */
    public static final u f281700h;

    /* renamed from: i, reason: collision with root package name */
    public static final u f281701i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ u[] f281702m;

    static {
        u uVar = new u(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f281696d = uVar;
        u uVar2 = new u("APPEND", 1);
        f281697e = uVar2;
        u uVar3 = new u("ACTIONTRACE", 2);
        f281698f = uVar3;
        u uVar4 = new u("ELAPSE", 3);
        f281699g = uVar4;
        u uVar5 = new u("UNREPEAT", 4);
        f281700h = uVar5;
        u uVar6 = new u("REPEAT", 5);
        f281701i = uVar6;
        u[] uVarArr = {uVar, uVar2, uVar3, uVar4, uVar5, uVar6};
        f281702m = uVarArr;
        wh5.b.a(uVarArr);
    }

    public u(String str, int i16) {
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f281702m.clone();
    }
}
