package com.tencent.mm.plugin.finder.feed;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class cy {

    /* renamed from: d, reason: collision with root package name */
    public static final cy f100656d;

    /* renamed from: e, reason: collision with root package name */
    public static final cy f100657e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ cy[] f100658f;

    static {
        cy cyVar = new cy("System", 0);
        f100656d = cyVar;
        cy cyVar2 = new cy("Business", 1);
        f100657e = cyVar2;
        cy[] cyVarArr = {cyVar, cyVar2};
        f100658f = cyVarArr;
        wh5.b.a(cyVarArr);
    }

    public cy(String str, int i16) {
    }

    public static cy valueOf(String str) {
        return (cy) Enum.valueOf(cy.class, str);
    }

    public static cy[] values() {
        return (cy[]) f100658f.clone();
    }
}
