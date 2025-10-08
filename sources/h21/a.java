package h21;

import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f258088e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f258089f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f258090g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f258091h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f258092i;

    /* renamed from: m, reason: collision with root package name */
    public static final a f258093m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ a[] f258094n;

    /* renamed from: d, reason: collision with root package name */
    public final int f258095d;

    static {
        a aVar = new a("ShareToWeWork", 0, 0);
        a aVar2 = new a("ShareToFriend", 1, 1);
        f258088e = aVar2;
        a aVar3 = new a("CopyShortLink", 2, 2);
        f258089f = aVar3;
        a aVar4 = new a("SecFlagForSinglePageMode", 3, 3);
        f258090g = aVar4;
        a aVar5 = new a("ShowTradeComplaint", 4, 4);
        f258091h = aVar5;
        a aVar6 = new a("ScreenshotJumpWxaBtn", 5, 5);
        f258092i = aVar6;
        a aVar7 = new a("PosterJumpWxaBtn", 6, 6);
        f258093m = aVar7;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
        f258094n = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        this.f258095d = i17;
    }

    public static int b(a aVar, AppBrandSysConfigWC config, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getControlByte");
        }
        boolean z16 = false;
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        aVar.getClass();
        kotlin.jvm.internal.o.g(config, "config");
        byte[] bArr = config.f72913r1;
        if (!(bArr == null)) {
            int length = bArr.length - 1;
            int i18 = aVar.f258095d;
            if (length >= i18) {
                byte b16 = bArr[i18];
                if (b16 >= 0 && b16 < 4) {
                    z16 = true;
                }
                if (z16) {
                    i16 = b16;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionSheetControlIndex", "getControlByte for " + aVar.name() + " [" + i16 + ']', null);
        return i16;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f258094n.clone();
    }

    public final int a(AppBrandSysConfigWC config) {
        kotlin.jvm.internal.o.g(config, "config");
        return b(this, config, 0, 2, null);
    }
}
