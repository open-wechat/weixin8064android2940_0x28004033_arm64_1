package wd2;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f390790d;

    public a(b bVar) {
        this.f390790d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f390790d;
        Context context = bVar.f106398d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((z5) zVar.a((AppCompatActivity) context).a(z5.class)).f391216n = true;
        Context context2 = bVar.f106398d.getContext();
        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
        if (activity != null) {
            activity.finish();
        }
        Context context3 = bVar.f106398d.getContext();
        kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((AppCompatActivity) context3).overridePendingTransition(0, 0);
    }
}
