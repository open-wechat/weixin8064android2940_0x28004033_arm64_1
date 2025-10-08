package com.tencent.mm.feature.lite;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class b1 implements ComponentCallbacks2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f63199f;

    public b1(i iVar, String str, String str2) {
        this.f63199f = iVar;
        this.f63197d = str;
        this.f63198e = str2;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i16) {
        if (i16 >= 40) {
            m2.j("MicroMsg.LiteAppFeatureService", "preloadLiteApp onTrimMemory, release", null);
            this.f63199f.Fd(this.f63197d, this.f63198e);
        }
    }
}
