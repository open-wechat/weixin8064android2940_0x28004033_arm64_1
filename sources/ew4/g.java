package ew4;

import android.view.View;
import g4.f2;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class g extends f2 {

    /* renamed from: a */
    public final /* synthetic */ k f224417a;

    public g(k kVar) {
        this.f224417a = kVar;
    }

    @Override // g4.e2
    public void b(View view) {
        View view2;
        k kVar = this.f224417a;
        if (kVar.f224441o && (view2 = kVar.f224433g) != null) {
            WeakHashMap weakHashMap = o1.f235921a;
            view2.setTranslationY(0.0f);
            kVar.f224430d.setTranslationY(0.0f);
        }
        kVar.f224430d.setVisibility(8);
        kVar.f224430d.setTransitioning(false);
        kVar.f224446t = null;
        k0.a aVar = kVar.f224437k;
        if (aVar != null) {
            aVar.d(kVar.f224436j);
            kVar.f224436j = null;
            kVar.f224437k = null;
        }
    }
}
