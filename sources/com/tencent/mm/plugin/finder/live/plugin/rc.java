package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class rc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f108081d;

    public rc(wc wcVar) {
        this.f108081d = wcVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, Resources.NotFoundException {
        this.f108081d.z1(false, true);
    }
}
