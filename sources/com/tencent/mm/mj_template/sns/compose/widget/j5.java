package com.tencent.mm.mj_template.sns.compose.widget;

import android.util.ArrayMap;

/* loaded from: classes6.dex */
public class j5 extends l5 {

    /* renamed from: m */
    public static final i5 f65901m = new i5(null);

    /* renamed from: n */
    public static final h5 f65902n = new h5();

    /* renamed from: o */
    public static final ArrayMap f65903o = new ArrayMap();

    /* renamed from: e */
    public final String f65904e;

    /* renamed from: f */
    public final String f65905f;

    /* renamed from: g */
    public final long f65906g;

    /* renamed from: h */
    public final long f65907h;

    /* renamed from: i */
    public final com.tencent.mm.protobuf.g f65908i;

    /* renamed from: j */
    public final j1.u2 f65909j;

    /* renamed from: k */
    public final String f65910k;

    /* renamed from: l */
    public String f65911l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(String dataId, String name, String str, long j16, long j17, com.tencent.mm.protobuf.g gVar, j1.u2 u2Var, String str2, String str3, int i16, kotlin.jvm.internal.i iVar) {
        super(dataId, null, false, 6, null);
        String thumbnailUrl = (i16 & 4) != 0 ? "" : str;
        long j18 = (i16 & 8) != 0 ? 0L : j16;
        long j19 = (i16 & 16) == 0 ? j17 : 0L;
        com.tencent.mm.protobuf.g gVar2 = (i16 & 32) != 0 ? null : gVar;
        j1.u2 switchingProgress = (i16 & 64) != 0 ? j1.r4.c(Float.valueOf(-1.0f), null, 2, null) : u2Var;
        String str4 = (i16 & 128) != 0 ? null : str2;
        String str5 = (i16 & 256) == 0 ? str3 : null;
        kotlin.jvm.internal.o.g(dataId, "dataId");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(thumbnailUrl, "thumbnailUrl");
        kotlin.jvm.internal.o.g(switchingProgress, "switchingProgress");
        this.f65904e = name;
        this.f65905f = thumbnailUrl;
        this.f65906g = j18;
        this.f65907h = j19;
        this.f65908i = gVar2;
        this.f65909j = switchingProgress;
        this.f65910k = str4;
        this.f65911l = str5;
    }
}
