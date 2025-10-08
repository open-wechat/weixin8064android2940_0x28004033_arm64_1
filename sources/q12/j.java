package q12;

import java.util.Set;
import ph5.r0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class j {
    public static final j A;
    public static final j B;
    public static final j C;
    public static final j D;
    public static final /* synthetic */ j[] E;

    /* renamed from: e, reason: collision with root package name */
    public static final j f332226e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f332227f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f332228g;

    /* renamed from: h, reason: collision with root package name */
    public static final j f332229h;

    /* renamed from: i, reason: collision with root package name */
    public static final j f332230i;

    /* renamed from: m, reason: collision with root package name */
    public static final j f332231m;

    /* renamed from: n, reason: collision with root package name */
    public static final j f332232n;

    /* renamed from: o, reason: collision with root package name */
    public static final j f332233o;

    /* renamed from: p, reason: collision with root package name */
    public static final j f332234p;

    /* renamed from: q, reason: collision with root package name */
    public static final j f332235q;

    /* renamed from: r, reason: collision with root package name */
    public static final j f332236r;

    /* renamed from: s, reason: collision with root package name */
    public static final j f332237s;

    /* renamed from: t, reason: collision with root package name */
    public static final j f332238t;

    /* renamed from: u, reason: collision with root package name */
    public static final j f332239u;

    /* renamed from: v, reason: collision with root package name */
    public static final j f332240v;

    /* renamed from: w, reason: collision with root package name */
    public static final j f332241w;

    /* renamed from: x, reason: collision with root package name */
    public static final j f332242x;

    /* renamed from: y, reason: collision with root package name */
    public static final j f332243y;

    /* renamed from: z, reason: collision with root package name */
    public static final j f332244z;

    /* renamed from: d, reason: collision with root package name */
    public final Set f332245d;

    static {
        j jVar = new j("UPGRADE", 0, null, 1, null);
        f332226e = jVar;
        j jVar2 = new j("ACCOUNT_CREATE", 1, null, 1, null);
        f332227f = jVar2;
        j jVar3 = new j("ACCOUNT_MODIFY", 2, null, 1, null);
        f332228g = jVar3;
        j jVar4 = new j("FINDER_GET_MENTION_LIST", 3, null, 1, null);
        f332229h = jVar4;
        j jVar5 = new j("FINDER_ORIGINAL", 4, null, 1, null);
        f332230i = jVar5;
        j jVar6 = new j("FINDER_INIT", 5, null, 1, null);
        f332231m = jVar6;
        j jVar7 = new j("FINDER_RE_INIT", 6, null, 1, null);
        f332232n = jVar7;
        j jVar8 = new j("SAVE_ROLE_CHOOSER", 7, null, 1, null);
        f332233o = jVar8;
        j jVar9 = new j("MODIFY_USER", 8, null, 1, null);
        f332234p = jVar9;
        j jVar10 = new j("USER_PAGE", 9, null, 1, null);
        f332235q = jVar10;
        j jVar11 = new j("USER_PREPARE", 10, null, 1, null);
        f332236r = jVar11;
        j jVar12 = new j("JOIN_LIVE", 11, null, 1, null);
        f332237s = jVar12;
        j jVar13 = new j("LIVE_LOTTERY_CREATE", 12, null, 1, null);
        f332238t = jVar13;
        j jVar14 = new j("LIVE_UPDATE_ANCHOR_STATUS", 13, null, 1, null);
        f332239u = jVar14;
        j jVar15 = new j("AGREE_SAVE_PHONE", 14, null, 1, null);
        f332240v = jVar15;
        j jVar16 = new j("FINDER_CONFIG", 15, null, 1, null);
        f332241w = jVar16;
        j jVar17 = new j("FINDER_SETTING_PERSONALIZED", 16, null, 1, null);
        f332242x = jVar17;
        j jVar18 = new j("MOD_OVERSEA", 17, null, 1, null);
        f332243y = jVar18;
        j jVar19 = new j("APP_START_UP", 18, null, 1, null);
        f332244z = jVar19;
        j jVar20 = new j("SYS_MSG_COUNT", 19, null, 1, null);
        A = jVar20;
        j jVar21 = new j("FINDER_MSG_STATUS_SETTING", 20, null, 1, null);
        B = jVar21;
        j jVar22 = new j("FINDER_SYNC", 21, null, 1, null);
        C = jVar22;
        j jVar23 = new j("MY_TAB_FINDER_CLICK", 22, null, 1, null);
        D = jVar23;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, new j("NEW_XML_ORDER_CENTER_REDDOT_CONSUMER", 23, null, 1, null)};
        E = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16, Set set, int i17, kotlin.jvm.internal.i iVar) {
        this.f332245d = (i17 & 1) != 0 ? r0.f327433d : set;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) E.clone();
    }
}
