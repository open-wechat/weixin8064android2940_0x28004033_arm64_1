package k83;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes7.dex */
public class e1 implements xu0.h {

    /* renamed from: a */
    public final /* synthetic */ f1 f287364a;

    public e1(f1 f1Var) {
        this.f287364a = f1Var;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        if (bVar.f439712a != 0 || bVar.f439715d == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new d1(this, bVar));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
