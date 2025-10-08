package androidx.activity;

import android.text.TextUtils;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f4880d;

    public b(ComponentActivity componentActivity) {
        this.f4880d = componentActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            super/*android.app.Activity*/.onBackPressed();
        } catch (IllegalStateException e16) {
            if (!TextUtils.equals(e16.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e16;
            }
        }
    }
}
