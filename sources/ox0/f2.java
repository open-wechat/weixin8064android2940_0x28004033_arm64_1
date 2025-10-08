package ox0;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes4.dex */
public class f2 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g2 f322875a;

    public f2(i2 i2Var, g2 g2Var) {
        this.f322875a = g2Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        Bitmap bitmap;
        if (bVar.f439712a != 0 || (bitmap = bVar.f439715d) == null || bitmap.isRecycled()) {
            return;
        }
        this.f322875a.f322880a = bVar.f439715d;
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
