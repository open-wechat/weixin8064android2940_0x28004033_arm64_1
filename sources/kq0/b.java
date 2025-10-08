package kq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f293544e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f293545f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f293546g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f293547h;

    /* renamed from: i, reason: collision with root package name */
    public static final b f293548i;

    /* renamed from: m, reason: collision with root package name */
    public static final b f293549m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f293550n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ b[] f293551o;

    /* renamed from: d, reason: collision with root package name */
    public final String f293552d;

    static {
        b bVar = new b("OTHER", 0, "other");
        f293544e = bVar;
        b bVar2 = new b("HANDLE_BOX", 1, "handleBox");
        f293545f = bVar2;
        b bVar3 = new b("BOTTOM_BAR_STICKER_BUTTON", 2, "BottomBarStickerButton");
        f293546g = bVar3;
        b bVar4 = new b("BOTTOM_BAR_TEXT_BUTTON", 3, "BottomBarTextButton");
        f293547h = bVar4;
        b bVar5 = new b("BOTTOM_BAR_NARRATION_BUTTON", 4, "BottomBarNarrationButton");
        f293548i = bVar5;
        b bVar6 = new b("BOTTOM_BAR_CLIPPING_BUTTON", 5, "BottomBarClippingButton");
        f293549m = bVar6;
        b bVar7 = new b("BOTTOM_BAR_CAPTION_BUTTON", 6, "BottomBarCaptionButton");
        f293550n = bVar7;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7};
        f293551o = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, String str2) {
        this.f293552d = str2;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f293551o.clone();
    }
}
