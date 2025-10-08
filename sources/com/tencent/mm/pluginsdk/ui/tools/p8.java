package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class p8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f181387d;

    public p8(Context context) {
        this.f181387d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f181387d;
        co.a.makeText(context, context.getString(R.string.f49426lb1), 1).show();
    }
}
