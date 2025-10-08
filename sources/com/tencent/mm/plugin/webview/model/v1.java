package com.tencent.mm.plugin.webview.model;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f173080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f173081e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f173082f;

    public v1(Context context, String str, h2 h2Var) {
        this.f173080d = context;
        this.f173081e = str;
        this.f173082f = h2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f173080d;
        if (context == null || !(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        tw4.e1.s(context, this.f173081e, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l8b), new u1(this));
    }
}
