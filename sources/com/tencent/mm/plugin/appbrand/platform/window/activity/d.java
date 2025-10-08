package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final d f82480d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new q3(Looper.getMainLooper());
    }
}
