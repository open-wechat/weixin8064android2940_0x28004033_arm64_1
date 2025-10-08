package com.tencent.mm.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p0[] f183673d;

    static {
        p0[] p0VarArr = {new p0("RECYCLE_CARD_SCENE_NEW_MSG", 0, 1), new p0("RECYCLE_CARD_SCENE_ENTER_BOX", 1, 2), new p0("RECYCLE_CARD_SCENE_FEEDBACK", 2, 3), new p0("RECYCLE_CARD_SCENE_RESORT", 3, 4)};
        f183673d = p0VarArr;
        wh5.b.a(p0VarArr);
    }

    public p0(String str, int i16, int i17) {
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) f183673d.clone();
    }
}
