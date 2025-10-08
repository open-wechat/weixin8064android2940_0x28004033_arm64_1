package com.tencent.mm.pluginsdk.ui.span;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.jsapi.ec;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class j1 {

    /* renamed from: f, reason: collision with root package name */
    public static final j1 f180777f;

    /* renamed from: g, reason: collision with root package name */
    public static final j1 f180778g;

    /* renamed from: h, reason: collision with root package name */
    public static final j1 f180779h;

    /* renamed from: i, reason: collision with root package name */
    public static final j1 f180780i;

    /* renamed from: m, reason: collision with root package name */
    public static final j1 f180781m;

    /* renamed from: n, reason: collision with root package name */
    public static final j1 f180782n;

    /* renamed from: o, reason: collision with root package name */
    public static final j1 f180783o;

    /* renamed from: p, reason: collision with root package name */
    public static final j1 f180784p;

    /* renamed from: q, reason: collision with root package name */
    public static final j1 f180785q;

    /* renamed from: r, reason: collision with root package name */
    public static final j1 f180786r;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ j1[] f180787s;

    /* renamed from: d, reason: collision with root package name */
    public final int f180788d;

    /* renamed from: e, reason: collision with root package name */
    public final int f180789e;

    static {
        j1 j1Var = new j1("SINGLE_CHATTING", 0, 1007, 0);
        f180777f = j1Var;
        j1 j1Var2 = new j1("GROUP_CHATTING", 1, 1008, 0);
        f180778g = j1Var2;
        j1 j1Var3 = new j1("FAVORITE", 2, 1010, 0);
        j1 j1Var4 = new j1("TIME_LINE", 3, ec.CTRL_INDEX, 0);
        f180779h = j1Var4;
        j1 j1Var5 = new j1("FINDER", 4, s51.a.CTRL_INDEX, 0);
        j1 j1Var6 = new j1("CHATTING_RECORD_FROM_FAV", 5, 1096, 5);
        f180780i = j1Var6;
        j1 j1Var7 = new j1("CHATTING_RECORD_FROM_SINGLE_CHAT", 6, 1096, 1);
        f180781m = j1Var7;
        j1 j1Var8 = new j1("CHATTING_RECORD_FROM_GROUP_CHAT", 7, 1096, 2);
        f180782n = j1Var8;
        j1 j1Var9 = new j1("NOTE_FROM_FAV", 8, 1186, 5);
        f180783o = j1Var9;
        j1 j1Var10 = new j1("NOTE_FROM_SINGLE_CHAT", 9, 1186, 1);
        f180784p = j1Var10;
        j1 j1Var11 = new j1("NOTE_FROM_GROUP_CHAT", 10, 1186, 2);
        f180785q = j1Var11;
        j1 j1Var12 = new j1("NOTE_FROM_TIMELINE", 11, 1186, 3);
        f180786r = j1Var12;
        j1[] j1VarArr = {j1Var, j1Var2, j1Var3, j1Var4, j1Var5, j1Var6, j1Var7, j1Var8, j1Var9, j1Var10, j1Var11, j1Var12};
        f180787s = j1VarArr;
        wh5.b.a(j1VarArr);
    }

    public j1(String str, int i16, int i17, int i18) {
        this.f180788d = i17;
        this.f180789e = i18;
    }

    public static j1 valueOf(String str) {
        return (j1) Enum.valueOf(j1.class, str);
    }

    public static j1[] values() {
        return (j1[]) f180787s.clone();
    }

    public final Bundle a(int i16) {
        Bundle bundle = new Bundle();
        bundle.putString("key_wxa_short_link_launch_scene", name());
        bundle.putInt("key_wxa_short_link_launch_chat_type", i16);
        return bundle;
    }

    public final void b(Bundle date, int i16) {
        kotlin.jvm.internal.o.g(date, "date");
        date.putString("key_wxa_short_link_launch_scene", name());
        date.putInt("key_wxa_short_link_launch_chat_type", i16);
    }
}
