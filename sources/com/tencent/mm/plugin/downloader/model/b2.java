package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f91629d;

    public b2(Context context) {
        this.f91629d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f91629d;
        co.a.makeText(context, context.getString(R.string.f48055fm3), 0).show();
    }
}
