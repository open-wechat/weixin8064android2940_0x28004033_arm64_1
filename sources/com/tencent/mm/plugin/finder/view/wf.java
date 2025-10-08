package com.tencent.mm.plugin.finder.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class wf {

    /* renamed from: d, reason: collision with root package name */
    public static final wf f125257d;

    /* renamed from: e, reason: collision with root package name */
    public static final wf f125258e;

    /* renamed from: f, reason: collision with root package name */
    public static final wf f125259f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ wf[] f125260g;

    static {
        wf wfVar = new wf("Posting", 0);
        f125257d = wfVar;
        wf wfVar2 = new wf("Succeed", 1);
        f125258e = wfVar2;
        wf wfVar3 = new wf("Failed", 2);
        f125259f = wfVar3;
        wf[] wfVarArr = {wfVar, wfVar2, wfVar3};
        f125260g = wfVarArr;
        wh5.b.a(wfVarArr);
    }

    public wf(String str, int i16) {
    }

    public static wf valueOf(String str) {
        return (wf) Enum.valueOf(wf.class, str);
    }

    public static wf[] values() {
        return (wf[]) f125260g.clone();
    }
}
