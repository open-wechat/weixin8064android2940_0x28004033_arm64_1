package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f91816d;

    public u1(Context context) {
        this.f91816d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f91816d;
        co.a.makeText(context, context.getString(R.string.f48053fm1), 0).show();
    }
}
