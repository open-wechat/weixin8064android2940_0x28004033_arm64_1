package me;

import android.view.View;

/* loaded from: classes12.dex */
public class b implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f304372a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f304373b;

    public b(e eVar, View view) {
        this.f304373b = eVar;
        this.f304372a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(final int i16) {
        this.f304372a.post(new Runnable() { // from class: me.b$$a
            @Override // java.lang.Runnable
            public final void run() {
                int i17 = i16 & 4;
                e eVar = this.f304374d.f304373b;
                if (i17 == 0) {
                    eVar.f304380b.systemChromeChanged(true);
                } else {
                    eVar.f304380b.systemChromeChanged(false);
                }
            }
        });
    }
}
