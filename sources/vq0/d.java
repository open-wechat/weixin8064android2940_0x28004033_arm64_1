package vq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f385394d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f385395e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f385396f;

    static {
        d dVar = new d("IDLE", 0);
        f385394d = dVar;
        d dVar2 = new d("RUNNING", 1);
        f385395e = dVar2;
        d[] dVarArr = {dVar, dVar2};
        f385396f = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f385396f.clone();
    }
}
