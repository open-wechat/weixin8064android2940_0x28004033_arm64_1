package androidx.appcompat.app;

import android.view.View;
import g4.f2;

/* loaded from: classes12.dex */
public class s extends f2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f5069a;

    public s(t tVar) {
        this.f5069a = tVar;
    }

    @Override // g4.e2
    public void b(View view) {
        t tVar = this.f5069a;
        tVar.f5072d.f4974t.setAlpha(1.0f);
        tVar.f5072d.f4977w.d(null);
        tVar.f5072d.f4977w = null;
    }

    @Override // g4.f2, g4.e2
    public void c(View view) {
        this.f5069a.f5072d.f4974t.setVisibility(0);
    }
}
