package qv;

import android.graphics.Bitmap;
import di5.l;

/* loaded from: classes5.dex */
public final class d implements c93.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f340427a;

    public d(l lVar) {
        this.f340427a = lVar;
    }

    @Override // c93.d
    public void c(Bitmap bitmap, int i16) {
        l lVar = this.f340427a;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    @Override // c93.d
    public void e(Bitmap bitmap, boolean z16, int i16) {
    }

    @Override // c93.d
    public void f(int i16) {
        l lVar = this.f340427a;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }
}
