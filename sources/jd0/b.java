package jd0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final a f279310d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f279311e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f279312f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f279313g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f279314h;

    static {
        b bVar = new b("None", 0);
        f279311e = bVar;
        b bVar2 = new b("Image", 1);
        f279312f = bVar2;
        b bVar3 = new b("Video", 2);
        f279313g = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f279314h = bVarArr;
        wh5.b.a(bVarArr);
        f279310d = new a(null);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f279314h.clone();
    }
}
