package u64;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f370287d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c[] f370288e;

    static {
        c cVar = new c("Default", 0);
        c cVar2 = new c("RightToLeft", 1);
        c cVar3 = new c("LeftToRight", 2);
        c cVar4 = new c("ZoomOutAspectFit", 3);
        c cVar5 = new c("ZoomInAspectFit", 4);
        c cVar6 = new c("ZoomOutAspectFill", 5);
        c cVar7 = new c("ZoomInAspectFill", 6);
        c cVar8 = new c("Unknown", 7);
        f370287d = cVar8;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8};
        f370288e = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f370288e.clone();
    }
}
