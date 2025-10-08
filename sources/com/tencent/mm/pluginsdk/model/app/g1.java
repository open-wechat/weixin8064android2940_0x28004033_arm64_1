package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f178674d;

    public g1(Context context) {
        this.f178674d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f178674d;
        co.a.makeText(context, context.getString(R.string.hf6), 1).show();
    }
}
