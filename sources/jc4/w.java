package jc4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class w {

    /* renamed from: d, reason: collision with root package name */
    public static final w f279232d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ w[] f279233e;

    static {
        w wVar = new w("CENTER_CROP", 0);
        w wVar2 = new w("CENTER_INSIDE", 1);
        w wVar3 = new w("FIT_CENTER", 2);
        f279232d = wVar3;
        w[] wVarArr = {wVar, wVar2, wVar3};
        f279233e = wVarArr;
        wh5.b.a(wVarArr);
    }

    public w(String str, int i16) {
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f279233e.clone();
    }
}
