package mk2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f305684d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f305685e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f305686f;

    static {
        c cVar = new c("PLAYER", 0);
        f305684d = cVar;
        c cVar2 = new c("EDITOR", 1);
        f305685e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f305686f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f305686f.clone();
    }
}
