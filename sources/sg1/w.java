package sg1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class w {

    /* renamed from: d, reason: collision with root package name */
    public static final w f355963d;

    /* renamed from: e, reason: collision with root package name */
    public static final w f355964e;

    /* renamed from: f, reason: collision with root package name */
    public static final w f355965f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ w[] f355966g;

    static {
        w wVar = new w("None", 0);
        f355963d = wVar;
        w wVar2 = new w("Entry", 1);
        f355964e = wVar2;
        w wVar3 = new w("Task", 2);
        f355965f = wVar3;
        w[] wVarArr = {wVar, wVar2, wVar3};
        f355966g = wVarArr;
        wh5.b.a(wVarArr);
    }

    public w(String str, int i16) {
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f355966g.clone();
    }
}
