package xb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f422270e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f422271f;

    /* renamed from: d, reason: collision with root package name */
    public final int f422272d;

    static {
        d dVar = new d("Chat", 0, 1);
        d dVar2 = new d("SNS", 1, 2);
        f422270e = dVar2;
        d[] dVarArr = {dVar, dVar2, new d("BIZ", 2, 3), new d("OpenReplay", 3, 4), new d("Notice", 4, 5), new d("FinderFeed", 5, 6), new d("LiveFeed", 6, 7), new d("ClosePage", 7, 8), new d("LiveRoom", 8, 9), new d("StatusSquare", 9, 10), new d("SNSAutoPlayAD", 10, 11)};
        f422271f = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16, int i17) {
        this.f422272d = i17;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f422271f.clone();
    }

    public final int h() {
        return this.f422272d;
    }
}
