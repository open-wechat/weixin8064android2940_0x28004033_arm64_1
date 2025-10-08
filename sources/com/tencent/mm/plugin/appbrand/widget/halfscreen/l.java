package com.tencent.mm.plugin.appbrand.widget.halfscreen;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f85944d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f85945e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l[] f85946f;

    static {
        l lVar = new l("DRAG_STATE_IDLE", 0);
        f85944d = lVar;
        l lVar2 = new l("DRAG_STATE_DRAGGING", 1);
        f85945e = lVar2;
        l[] lVarArr = {lVar, lVar2};
        f85946f = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f85946f.clone();
    }
}
