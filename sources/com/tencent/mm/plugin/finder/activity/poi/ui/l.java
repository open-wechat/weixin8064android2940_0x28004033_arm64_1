package com.tencent.mm.plugin.finder.activity.poi.ui;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f96169d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f96170e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f96171f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f96172g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ l[] f96173h;

    static {
        l lVar = new l("ACTION_UNKNOWN", 0);
        l lVar2 = new l("ACTION_ENTER_POI_FEED_UI", 1);
        l lVar3 = new l("ACTION_GO_TO_MAP", 2);
        f96169d = lVar3;
        l lVar4 = new l("ACTION_CLICK_PHONE", 3);
        f96170e = lVar4;
        l lVar5 = new l("ACTION_SHARE_TO_CHAT", 4);
        f96171f = lVar5;
        l lVar6 = new l("ACTION_LEAVE_POI_FEED_UI", 5);
        l lVar7 = new l("ACTION_SHARE_TO_TIMELINE", 6);
        f96172g = lVar7;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7};
        f96173h = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f96173h.clone();
    }
}
