package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class pa0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ za0 f107810d;

    public pa0(za0 za0Var) {
        this.f107810d = za0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, Resources.NotFoundException {
        za0.A1(this.f107810d, false, 1, null);
    }
}
