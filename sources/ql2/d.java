package ql2;

import ah0.v;
import android.app.Activity;
import com.tencent.mm.plugin.finder.assist.j9;

/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f338006d;

    public d(Activity activity) {
        this.f338006d = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v.V(new c(this.f338006d, j9.f96800a.b()));
    }
}
