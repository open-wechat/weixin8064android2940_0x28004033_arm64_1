package com.tencent.mm.plugin.lite;

import android.content.Context;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.ui.nk;

/* loaded from: classes12.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.SystemInfo f135517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f135518e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f135519f;

    public o0(w wVar, LiteAppCenter.SystemInfo systemInfo, Context context, float f16) {
        this.f135517d = systemInfo;
        this.f135518e = context;
        this.f135519f = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f135517d.navigationBarHeight = nk.c(this.f135518e) / this.f135519f;
    }
}
