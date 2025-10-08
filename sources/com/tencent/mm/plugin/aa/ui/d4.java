package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d4 implements iz0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f68412a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f68413b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f68414c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f68415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f68416e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f68417f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f68418g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68419h;

    public d4(LaunchAAUI launchAAUI, boolean z16, Context context, String str, int i16, String str2, double d16, ArrayList arrayList) {
        this.f68419h = launchAAUI;
        this.f68412a = z16;
        this.f68413b = context;
        this.f68414c = str;
        this.f68415d = i16;
        this.f68416e = str2;
        this.f68417f = d16;
        this.f68418g = arrayList;
    }

    @Override // iz0.g
    public void j(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "IImgUploadCallback onError", null);
        com.tencent.mm.sdk.platformtools.x3.h(new c4(this));
    }

    @Override // iz0.g
    public void k(String str, int i16, String str2, int i17, String str3, String str4) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "IImgUploadCallback onSuccess", null);
        com.tencent.mm.sdk.platformtools.x3.h(new b4(this, str, str2));
    }
}
