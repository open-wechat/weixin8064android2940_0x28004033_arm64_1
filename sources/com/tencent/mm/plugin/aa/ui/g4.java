package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class g4 implements iz0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f68467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f68468b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f68469c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f68470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68471e;

    public g4(LaunchAAUI launchAAUI, Context context, String str, boolean z16, ArrayList arrayList) {
        this.f68471e = launchAAUI;
        this.f68467a = context;
        this.f68468b = str;
        this.f68469c = z16;
        this.f68470d = arrayList;
    }

    @Override // iz0.g
    public void j(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "IImgUploadCallback onError", null);
        com.tencent.mm.sdk.platformtools.x3.h(new f4(this));
    }

    @Override // iz0.g
    public void k(String str, int i16, String str2, int i17, String str3, String str4) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "IImgUploadCallback onSuccess", null);
        com.tencent.mm.sdk.platformtools.x3.h(new e4(this, str, str2));
    }
}
