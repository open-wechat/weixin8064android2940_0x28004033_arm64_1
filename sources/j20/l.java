package j20;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class l {
    public static final l A;
    public static final l B;
    public static final l C;
    public static final l D;
    public static final l E;
    public static final l F;
    public static final l G;
    public static final l H;
    public static final /* synthetic */ l[] I;

    /* renamed from: d, reason: collision with root package name */
    public static final l f276139d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f276140e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f276141f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f276142g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f276143h;

    /* renamed from: i, reason: collision with root package name */
    public static final l f276144i;

    /* renamed from: m, reason: collision with root package name */
    public static final l f276145m;

    /* renamed from: n, reason: collision with root package name */
    public static final l f276146n;

    /* renamed from: o, reason: collision with root package name */
    public static final l f276147o;

    /* renamed from: p, reason: collision with root package name */
    public static final l f276148p;

    /* renamed from: q, reason: collision with root package name */
    public static final l f276149q;

    /* renamed from: r, reason: collision with root package name */
    public static final l f276150r;

    /* renamed from: s, reason: collision with root package name */
    public static final l f276151s;

    /* renamed from: t, reason: collision with root package name */
    public static final l f276152t;

    /* renamed from: u, reason: collision with root package name */
    public static final l f276153u;

    /* renamed from: v, reason: collision with root package name */
    public static final l f276154v;

    /* renamed from: w, reason: collision with root package name */
    public static final l f276155w;

    /* renamed from: x, reason: collision with root package name */
    public static final l f276156x;

    /* renamed from: y, reason: collision with root package name */
    public static final l f276157y;

    /* renamed from: z, reason: collision with root package name */
    public static final l f276158z;

    static {
        l lVar = new l("IPCLiveControlActionUnknown", 0);
        f276139d = lVar;
        l lVar2 = new l("IPCLiveControlActionSyncLiveState", 1);
        f276140e = lVar2;
        l lVar3 = new l("IPCLiveControlActionStartPush", 2);
        f276141f = lVar3;
        l lVar4 = new l("IPCLiveControlActionStopPush", 3);
        f276142g = lVar4;
        l lVar5 = new l("IPCLiveControlActionMinimizeGameLive", 4);
        f276143h = lVar5;
        l lVar6 = new l("IPCLiveControlActionHideMinimizeGameLive", 5);
        f276144i = lVar6;
        l lVar7 = new l("IPCLiveControlActionSetOnScreenSurfaceTexture", 6);
        f276145m = lVar7;
        l lVar8 = new l("IPCLiveControlActionGetInputSurfaceTexture", 7);
        f276146n = lVar8;
        l lVar9 = new l("IPCLiveControlActionSetSize", 8);
        f276147o = lVar9;
        l lVar10 = new l("IPCLiveControlActionGetMemberList", 9);
        f276148p = lVar10;
        l lVar11 = new l("IPCLiveControlActionGetCurrentRoomInfo", 10);
        f276149q = lVar11;
        l lVar12 = new l("IPCLiveControlActionResumeLive", 11);
        f276150r = lVar12;
        l lVar13 = new l("IPCLiveControlActionPauseLive", 12);
        f276151s = lVar13;
        l lVar14 = new l("IPCLiveControlActionEnableMute", 13);
        f276152t = lVar14;
        l lVar15 = new l("IPCLiveControlActionDisableMute", 14);
        f276153u = lVar15;
        l lVar16 = new l("IPCLiveControlActionSendVolumnCallBackDuration", 15);
        f276154v = lVar16;
        l lVar17 = new l("IPCLiveControlActionAudioReconnect", 16);
        f276155w = lVar17;
        l lVar18 = new l("IPCLiveControlActionPlayGameCgi", 17);
        f276156x = lVar18;
        l lVar19 = new l("IPCLiveControlActionPlayGamePanelShowReport", 18);
        f276157y = lVar19;
        l lVar20 = new l("IPCLiveControlActionSetTopic", 19);
        f276158z = lVar20;
        l lVar21 = new l("IPCLiveControlActionReportAnchorEntranceEvent", 20);
        A = lVar21;
        l lVar22 = new l("IPCLiveEventUserCancel", 21);
        B = lVar22;
        l lVar23 = new l("IPCLiveEventUserStopLiveFromFinderLive", 22);
        C = lVar23;
        l lVar24 = new l("IPCLiveEventLiveDidStart", 23);
        D = lVar24;
        l lVar25 = new l("IPCLiveShareToFriendCallBack", 24);
        E = lVar25;
        l lVar26 = new l("IPCLiveSendCommentInfo", 25);
        F = lVar26;
        l lVar27 = new l("IPCLiveSendVolumnInfo", 26);
        G = lVar27;
        l lVar28 = new l("IPCLiveSendNetWorkInfo", 27);
        H = lVar28;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, lVar10, lVar11, lVar12, lVar13, lVar14, lVar15, lVar16, lVar17, lVar18, lVar19, lVar20, lVar21, lVar22, lVar23, lVar24, lVar25, lVar26, lVar27, lVar28};
        I = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) I.clone();
    }
}
