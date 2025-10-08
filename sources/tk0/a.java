package tk0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f365082d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f365083e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f365084f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f365085g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f365086h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ a[] f365087i;

    static {
        a aVar = new a("ExptA", 0);
        f365082d = aVar;
        a aVar2 = new a("ExptB", 1);
        f365083e = aVar2;
        a aVar3 = new a("ShowView", 2);
        f365084f = aVar3;
        a aVar4 = new a("HideView", 3);
        f365085g = aVar4;
        a aVar5 = new a("ViewFirstFrame", 4);
        f365086h = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, new a("ClickView", 5), new a("JumpTo", 6), new a("VideoPreloadStart", 7), new a("VideoPreloadStop", 8), new a("VideoPreloadEnd", 9), new a("VideoPreloadError", 10), new a("VideoPlayerStart", 11), new a("VideoPlayerStop", 12), new a("VideoPlayerResume", 13), new a("VideoPlayerPause", 14), new a("VideoPlayerFirstFrame", 15), new a("VideoPlayer1S", 16), new a("VideoPlayerEnd", 17), new a("VideoPlayerError", 18)};
        f365087i = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f365087i.clone();
    }
}
