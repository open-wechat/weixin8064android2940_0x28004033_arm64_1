package ew4;

import android.view.View;
import g4.g2;

/* loaded from: classes12.dex */
public class i implements g2 {

    /* renamed from: a */
    public final /* synthetic */ k f224419a;

    public i(k kVar) {
        this.f224419a = kVar;
    }

    @Override // g4.g2
    public void a(View view) {
        ((View) this.f224419a.f224430d.getParent()).invalidate();
    }
}
