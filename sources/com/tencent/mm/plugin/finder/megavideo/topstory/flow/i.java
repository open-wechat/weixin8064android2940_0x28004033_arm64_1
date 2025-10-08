package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final i f114004e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f114005f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f114006g;

    /* renamed from: h, reason: collision with root package name */
    public static final i f114007h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ i[] f114008i;

    /* renamed from: d, reason: collision with root package name */
    public final int f114009d;

    static {
        i iVar = new i("PAGE_DEFAULT", 0, 0);
        f114004e = iVar;
        i iVar2 = new i("PAGE_FRONT_PAGE", 1, 1);
        i iVar3 = new i("PAGE_LONG_VIDEO_SHARE", 2, 2);
        f114005f = iVar3;
        i iVar4 = new i("PAGE_SEE_LATER_DETAIL", 3, 3);
        f114006g = iVar4;
        i iVar5 = new i("PAGE_FEED_DETAIL", 4, 4);
        f114007h = iVar5;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5};
        f114008i = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16, int i17) {
        this.f114009d = i17;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f114008i.clone();
    }
}
