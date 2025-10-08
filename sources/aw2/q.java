package aw2;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public class q implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f10122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f10123b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f10124c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f10125d;

    public q(y yVar, x xVar, w wVar, ImageView imageView) {
        this.f10125d = yVar;
        this.f10122a = xVar;
        this.f10123b = wVar;
        this.f10124c = imageView;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapO0;
        if (bVar == null || (bitmapO0 = bVar.f439715d) == null) {
            return;
        }
        w wVar = this.f10123b;
        boolean z16 = wVar.f10152d;
        y yVar = this.f10125d;
        if (z16) {
            yVar.getClass();
            if (bitmapO0 != null && !bitmapO0.isRecycled()) {
                int width = bitmapO0.getHeight() > bitmapO0.getWidth() ? bitmapO0.getWidth() : bitmapO0.getHeight();
                bitmapO0 = com.tencent.mm.sdk.platformtools.x.f0(bitmapO0, width, width, false);
            }
        }
        wVar.getClass();
        if (wVar.f10155g > 0.0f) {
            bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmapO0, false, bitmapO0.getWidth() * wVar.f10155g);
        }
        if (wVar.f10149a) {
            ((mn0.h) yVar.f10161d).j(str, bitmapO0);
        }
        x3.h(new p(this, bitmapO0));
        x xVar = this.f10122a;
        if (xVar != null) {
            xVar.a(view, bitmapO0);
        }
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
        x xVar = this.f10122a;
        if (xVar != null) {
            xVar.b(str, view);
        }
    }
}
