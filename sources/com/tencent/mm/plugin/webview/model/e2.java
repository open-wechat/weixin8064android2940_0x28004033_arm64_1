package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f172813d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f172814e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f172815f;

    public e2(Context context, String str, h2 h2Var) {
        this.f172813d = context;
        this.f172814e = str;
        this.f172815f = h2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        tw4.e1.s(this.f172813d, this.f172814e, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l8b), new d2(this));
    }
}
