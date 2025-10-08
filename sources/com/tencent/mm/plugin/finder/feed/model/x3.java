package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import wq4.tr1;

/* loaded from: classes.dex */
public final class x3 extends IResponse {

    /* renamed from: a, reason: collision with root package name */
    public final tr1 f102581a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f102582b;

    /* renamed from: c, reason: collision with root package name */
    public String f102583c;

    /* renamed from: d, reason: collision with root package name */
    public String f102584d;

    /* renamed from: e, reason: collision with root package name */
    public int f102585e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(int i16, int i17, String str, tr1 tr1Var, boolean z16, String str2, String str3, int i18, int i19, kotlin.jvm.internal.i iVar) {
        super(i16, i17, str);
        tr1Var = (i19 & 8) != 0 ? null : tr1Var;
        z16 = (i19 & 16) != 0 ? false : z16;
        str2 = (i19 & 32) != 0 ? "" : str2;
        str3 = (i19 & 64) != 0 ? "" : str3;
        i18 = (i19 & 128) != 0 ? 0 : i18;
        this.f102581a = tr1Var;
        this.f102582b = z16;
        this.f102583c = str2;
        this.f102584d = str3;
        this.f102585e = i18;
    }
}
