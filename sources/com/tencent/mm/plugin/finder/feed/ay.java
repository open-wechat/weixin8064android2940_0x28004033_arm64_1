package com.tencent.mm.plugin.finder.feed;

import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClientBase;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ay {

    /* renamed from: d, reason: collision with root package name */
    public static final ay f100439d;

    /* renamed from: e, reason: collision with root package name */
    public static final ay f100440e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ ay[] f100441f;

    static {
        ay ayVar = new ay(TMAssistantDownloadSDKClientBase.CONNTECTSTATE_INIT, 0);
        ay ayVar2 = new ay("LOADMORE", 1);
        f100439d = ayVar2;
        ay ayVar3 = new ay("REFRESH", 2);
        f100440e = ayVar3;
        ay[] ayVarArr = {ayVar, ayVar2, ayVar3};
        f100441f = ayVarArr;
        wh5.b.a(ayVarArr);
    }

    public ay(String str, int i16) {
    }

    public static ay valueOf(String str) {
        return (ay) Enum.valueOf(ay.class, str);
    }

    public static ay[] values() {
        return (ay[]) f100441f.clone();
    }
}
