package qe1;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes8.dex */
public class d extends z {

    /* renamed from: a */
    public final /* synthetic */ ImageView f336015a;

    /* renamed from: b */
    public final /* synthetic */ t f336016b;

    public d(t tVar, ImageView imageView) {
        this.f336016b = tVar;
        this.f336015a = imageView;
    }

    @Override // qe1.z
    public void a(Bitmap bitmap, y yVar) {
        super.a(bitmap, yVar);
        int i16 = t.f336053q;
        t tVar = this.f336016b;
        tVar.getClass();
        tVar.e(new f(tVar, this.f336015a, bitmap));
    }
}
