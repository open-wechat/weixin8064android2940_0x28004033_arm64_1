package com.tencent.mm.feature.lite;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes12.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f63274d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f63275e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f63276f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f63277g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.OpenExtraData f63278h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f63279i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i f63280m;

    public k(i iVar, Context context, Bundle bundle, boolean z16, boolean z17, LiteAppCenter.OpenExtraData openExtraData, i40.f0 f0Var) {
        this.f63280m = iVar;
        this.f63274d = context;
        this.f63275e = bundle;
        this.f63276f = z16;
        this.f63277g = z17;
        this.f63278h = openExtraData;
        this.f63279i = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f63280m.je(this.f63274d, this.f63275e, this.f63276f, this.f63277g, this.f63278h, this.f63279i);
    }
}
