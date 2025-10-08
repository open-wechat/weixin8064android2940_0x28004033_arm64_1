package com.tencent.mm.plugin.webview.luggage.menu;

import android.content.Context;
import com.tencent.mm.R;
import tw4.e1;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f172529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f172530e;

    public d(e eVar, boolean z16) {
        this.f172530e = eVar;
        this.f172529d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f172529d;
        e eVar = this.f172530e;
        if (z16) {
            e1.o(eVar.f172532e, R.string.la9, R.string.f46545yv, false, new c(this));
        } else {
            Context context = eVar.f172532e;
            co.a.makeText(context, context.getString(R.string.la8), 0).show();
        }
    }
}
