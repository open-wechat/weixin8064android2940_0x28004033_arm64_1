package androidx.appcompat.widget;

import android.view.View;

/* loaded from: classes12.dex */
public class y2 extends g4.f2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5600a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5601b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z2 f5602c;

    public y2(z2 z2Var, int i16) {
        this.f5602c = z2Var;
        this.f5601b = i16;
    }

    @Override // g4.f2, g4.e2
    public void a(View view) {
        this.f5600a = true;
    }

    @Override // g4.e2
    public void b(View view) {
        if (this.f5600a) {
            return;
        }
        this.f5602c.f5606a.setVisibility(this.f5601b);
    }

    @Override // g4.f2, g4.e2
    public void c(View view) {
        this.f5602c.f5606a.setVisibility(0);
    }
}
