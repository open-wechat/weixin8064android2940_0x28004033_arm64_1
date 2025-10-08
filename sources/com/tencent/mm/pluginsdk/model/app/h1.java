package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f178684d;

    public h1(Context context) {
        this.f178684d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f178684d;
        co.a.makeText(context, context.getString(R.string.hf7), 1).show();
    }
}
