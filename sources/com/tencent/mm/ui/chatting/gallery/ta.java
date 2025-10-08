package com.tencent.mm.ui.chatting.gallery;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ta {

    /* renamed from: d, reason: collision with root package name */
    public static final ta f189369d;

    /* renamed from: e, reason: collision with root package name */
    public static final ta f189370e;

    /* renamed from: f, reason: collision with root package name */
    public static final ta f189371f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ ta[] f189372g;

    static {
        ta taVar = new ta("EXPIRED", 0);
        f189369d = taVar;
        ta taVar2 = new ta("NOT_DOWNLOADED", 1);
        f189370e = taVar2;
        ta taVar3 = new ta("DOWNLOADED", 2);
        f189371f = taVar3;
        ta[] taVarArr = {taVar, taVar2, taVar3};
        f189372g = taVarArr;
        wh5.b.a(taVarArr);
    }

    public ta(String str, int i16) {
    }

    public static ta valueOf(String str) {
        return (ta) Enum.valueOf(ta.class, str);
    }

    public static ta[] values() {
        return (ta[]) f189372g.clone();
    }
}
