package p10;

import com.tencent.mm.plugin.lite.LiteAppCenter;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final c f323652e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f323653f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f323654g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f323655h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ c[] f323656i;

    /* renamed from: d, reason: collision with root package name */
    public final int f323657d;

    static {
        c cVar = new c(LiteAppCenter.FRAMEWORK_TYPE_NONE, 0, 0);
        f323652e = cVar;
        c cVar2 = new c("teach_bottom", 1, 1);
        f323653f = cVar2;
        c cVar3 = new c("teach_top", 2, 2);
        f323654g = cVar3;
        c cVar4 = new c("actionbar_right", 3, 3);
        c cVar5 = new c("actionbar_yb_right", 4, 4);
        f323655h = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
        f323656i = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16, int i17) {
        this.f323657d = i17;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f323656i.clone();
    }
}
