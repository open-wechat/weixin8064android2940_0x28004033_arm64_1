package we2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;

/* loaded from: classes2.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ int f391283d;

    /* renamed from: e */
    public final /* synthetic */ us4.n f391284e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i16, us4.n nVar) {
        super(1);
        this.f391283d = i16;
        this.f391284e = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        int i16 = this.f391283d;
        if (i16 != 0 && bitmap != null) {
            i iVar = i.f391342a;
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Canvas canvas = new Canvas(bitmap);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawColor(i16);
        }
        this.f391284e.a(bitmap);
        return oh5.f0.f319900a;
    }
}
