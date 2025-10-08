package com.tencent.mm.plugin.finder.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ar {

    /* renamed from: d, reason: collision with root package name */
    public static final ar f123832d;

    /* renamed from: e, reason: collision with root package name */
    public static final ar f123833e;

    /* renamed from: f, reason: collision with root package name */
    public static final ar f123834f;

    /* renamed from: g, reason: collision with root package name */
    public static final ar f123835g;

    /* renamed from: h, reason: collision with root package name */
    public static final ar f123836h;

    /* renamed from: i, reason: collision with root package name */
    public static final ar f123837i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ ar[] f123838m;

    static {
        ar arVar = new ar("None", 0);
        ar arVar2 = new ar("Member", 1);
        f123832d = arVar2;
        ar arVar3 = new ar("Followed", 2);
        f123833e = arVar3;
        ar arVar4 = new ar("MyFollow", 3);
        f123834f = arVar4;
        ar arVar5 = new ar("GrayCustom", 4);
        f123835g = arVar5;
        ar arVar6 = new ar("Author", 5);
        f123836h = arVar6;
        ar arVar7 = new ar("GreenCustom", 6);
        f123837i = arVar7;
        ar[] arVarArr = {arVar, arVar2, arVar3, arVar4, arVar5, arVar6, arVar7};
        f123838m = arVarArr;
        wh5.b.a(arVarArr);
    }

    public ar(String str, int i16) {
    }

    public static ar valueOf(String str) {
        return (ar) Enum.valueOf(ar.class, str);
    }

    public static ar[] values() {
        return (ar[]) f123838m.clone();
    }
}
