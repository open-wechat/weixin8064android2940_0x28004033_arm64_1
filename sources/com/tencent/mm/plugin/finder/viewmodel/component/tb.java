package com.tencent.mm.plugin.finder.viewmodel.component;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class tb {
    public static final /* synthetic */ tb[] A;

    /* renamed from: e, reason: collision with root package name */
    public static final tb f127893e;

    /* renamed from: f, reason: collision with root package name */
    public static final tb f127894f;

    /* renamed from: g, reason: collision with root package name */
    public static final tb f127895g;

    /* renamed from: h, reason: collision with root package name */
    public static final tb f127896h;

    /* renamed from: i, reason: collision with root package name */
    public static final tb f127897i;

    /* renamed from: m, reason: collision with root package name */
    public static final tb f127898m;

    /* renamed from: n, reason: collision with root package name */
    public static final tb f127899n;

    /* renamed from: o, reason: collision with root package name */
    public static final tb f127900o;

    /* renamed from: p, reason: collision with root package name */
    public static final tb f127901p;

    /* renamed from: q, reason: collision with root package name */
    public static final tb f127902q;

    /* renamed from: r, reason: collision with root package name */
    public static final tb f127903r;

    /* renamed from: s, reason: collision with root package name */
    public static final tb f127904s;

    /* renamed from: t, reason: collision with root package name */
    public static final tb f127905t;

    /* renamed from: u, reason: collision with root package name */
    public static final tb f127906u;

    /* renamed from: v, reason: collision with root package name */
    public static final tb f127907v;

    /* renamed from: w, reason: collision with root package name */
    public static final tb f127908w;

    /* renamed from: x, reason: collision with root package name */
    public static final tb f127909x;

    /* renamed from: y, reason: collision with root package name */
    public static final tb f127910y;

    /* renamed from: z, reason: collision with root package name */
    public static final tb f127911z;

    /* renamed from: d, reason: collision with root package name */
    public final int f127912d;

    static {
        tb tbVar = new tb("LIKE", 0, 1);
        f127893e = tbVar;
        tb tbVar2 = new tb("FORWARD", 1, 2);
        f127894f = tbVar2;
        tb tbVar3 = new tb("SWITCH_FEED", 2, 3);
        f127895g = tbVar3;
        tb tbVar4 = new tb("LONG_CLICK_AVATAR", 3, 4);
        f127896h = tbVar4;
        tb tbVar5 = new tb("STAR", 4, 5);
        f127897i = tbVar5;
        tb tbVar6 = new tb("UNSTAR", 5, 6);
        f127898m = tbVar6;
        tb tbVar7 = new tb("COMMENT", 6, 9);
        f127899n = tbVar7;
        tb tbVar8 = new tb("COMMENT_LIKE", 7, 10);
        f127900o = tbVar8;
        tb tbVar9 = new tb("FOLLOW", 8, 11);
        f127901p = tbVar9;
        tb tbVar10 = new tb("FAST_SLIP", 9, 12);
        f127902q = tbVar10;
        tb tbVar11 = new tb("DISLIKE", 10, 13);
        f127903r = tbVar11;
        tb tbVar12 = new tb("PLAY_PROGRESS", 11, 14);
        f127904s = tbVar12;
        tb tbVar13 = new tb("FIN_WATCH_AND_LIKE", 12, 15);
        f127905t = tbVar13;
        tb tbVar14 = new tb("TEENAGER_REST", 13, 16);
        f127906u = tbVar14;
        tb tbVar15 = new tb("UNFOLLOW", 14, 1000);
        f127907v = tbVar15;
        tb tbVar16 = new tb("UNLIKE", 15, 1001);
        f127908w = tbVar16;
        tb tbVar17 = new tb("COMMENT_UNLIKE", 16, 1002);
        f127909x = tbVar17;
        tb tbVar18 = new tb("COMMENT_DELETE", 17, 1003);
        f127910y = tbVar18;
        tb tbVar19 = new tb(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 18, 0);
        f127911z = tbVar19;
        tb[] tbVarArr = {tbVar, tbVar2, tbVar3, tbVar4, tbVar5, tbVar6, tbVar7, tbVar8, tbVar9, tbVar10, tbVar11, tbVar12, tbVar13, tbVar14, tbVar15, tbVar16, tbVar17, tbVar18, tbVar19};
        A = tbVarArr;
        wh5.b.a(tbVarArr);
    }

    public tb(String str, int i16, int i17) {
        this.f127912d = i17;
    }

    public static tb valueOf(String str) {
        return (tb) Enum.valueOf(tb.class, str);
    }

    public static tb[] values() {
        return (tb[]) A.clone();
    }
}
