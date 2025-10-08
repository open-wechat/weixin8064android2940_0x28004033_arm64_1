package sf2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f355275d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f355276e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f355277f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f355278g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f355279h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f355280i;

    /* renamed from: m, reason: collision with root package name */
    public static final c f355281m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ c[] f355282n;

    static {
        c cVar = new c("DESCRIPTION", 0, 0);
        f355275d = cVar;
        c cVar2 = new c("RINGTONE", 1, 1);
        f355276e = cVar2;
        c cVar3 = new c("HOT_COMMENT", 2, 2);
        f355277f = cVar3;
        c cVar4 = new c("AD_CAROUSEL", 3, 3);
        c cVar5 = new c("MUSIC_FOLLOW_PAT", 4, 4);
        f355278g = cVar5;
        c cVar6 = new c("MUSIC_LIKE", 5, 5);
        f355279h = cVar6;
        c cVar7 = new c("COMMENT_CONTENT", 6, 6);
        f355280i = cVar7;
        c cVar8 = new c("ACCOUNT_UPDATE_INFO", 7, 7);
        f355281m = cVar8;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8};
        f355282n = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16, int i17) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f355282n.clone();
    }
}
