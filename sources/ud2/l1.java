package ud2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class l1 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f372303a;

    public l1(m1 m1Var) {
        this.f372303a = m1Var;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        StringBuilder sb6 = new StringBuilder("[parseRichText] successfully load resource=[");
        sb6.append(bitmap.getWidth());
        sb6.append(':');
        sb6.append(bitmap.getHeight());
        sb6.append("] dst=[");
        m1 m1Var = this.f372303a;
        sb6.append(m1Var.f372308h.getBitmap().getWidth());
        sb6.append(':');
        BitmapDrawable bitmapDrawable = m1Var.f372308h;
        sb6.append(bitmapDrawable.getBitmap().getHeight());
        sb6.append(']');
        m2.j("PrivilegeDanmakuItemText", sb6.toString(), null);
        Canvas canvas = new Canvas(bitmapDrawable.getBitmap());
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        j1 j1Var = m1Var.f372309i;
        int i16 = j1Var.f372294c;
        int i17 = j1Var.f372293b;
        canvas.drawBitmap(bitmap, rect, new Rect(i16, 0, i17, i17), new Paint(3));
        ah0.v.V(new k1(m1Var));
    }
}
