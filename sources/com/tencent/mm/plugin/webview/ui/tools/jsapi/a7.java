package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class a7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f174863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g7 f174864e;

    public a7(g7 g7Var) {
        this.f174864e = g7Var;
        this.f174863d = new WeakReference(g7Var.f175028g.f175432d);
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = (Context) this.f174863d.get();
        if (context != null) {
            g7 g7Var = this.f174864e;
            if (g7Var.f175028g.f175436h && (context instanceof Activity) && !((Activity) context).isFinishing()) {
                g7Var.f175028g.f175435g = tw4.e1.P(context, null, context.getString(R.string.gz5), true, false, null);
            }
        }
    }
}
