package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f91649d;

    public c2(Context context) {
        this.f91649d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f91649d;
        co.a.makeText(context, context.getString(R.string.f48054fm2), 0).show();
    }
}
