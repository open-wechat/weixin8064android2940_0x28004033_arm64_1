package uo;

import android.view.View;

/* loaded from: classes14.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f374553d;

    public g(h hVar, View view) {
        this.f374553d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f374553d.performClick();
    }
}
