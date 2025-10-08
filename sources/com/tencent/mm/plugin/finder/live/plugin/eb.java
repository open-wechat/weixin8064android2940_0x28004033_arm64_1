package com.tencent.mm.plugin.finder.live.plugin;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class eb {

    /* renamed from: d, reason: collision with root package name */
    public static final eb f106492d;

    /* renamed from: e, reason: collision with root package name */
    public static final eb f106493e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ eb[] f106494f;

    static {
        eb ebVar = new eb("CHARGE_FREE", 0);
        f106492d = ebVar;
        eb ebVar2 = new eb("INCREASE_CHARGE_FREE_DURATION", 1);
        f106493e = ebVar2;
        eb[] ebVarArr = {ebVar, ebVar2};
        f106494f = ebVarArr;
        wh5.b.a(ebVarArr);
    }

    public eb(String str, int i16) {
    }

    public static eb valueOf(String str) {
        return (eb) Enum.valueOf(eb.class, str);
    }

    public static eb[] values() {
        return (eb[]) f106494f.clone();
    }
}
