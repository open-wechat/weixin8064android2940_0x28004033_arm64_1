package gf0;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f237960d;

    /* renamed from: e */
    public final /* synthetic */ Rect f237961e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, Rect rect) {
        super(0);
        this.f237960d = nVar;
        this.f237961e = rect;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        Size size;
        n nVar = this.f237960d;
        Rect safeInteractRect = nVar.G;
        Rect layerRect = this.f237961e;
        kotlin.jvm.internal.o.g(layerRect, "layerRect");
        kotlin.jvm.internal.o.g(safeInteractRect, "safeInteractRect");
        BitmapFactory.Options optionsJ0 = x.j0(nVar.H);
        int iMin = Math.min(safeInteractRect.width(), safeInteractRect.height());
        if (optionsJ0.outWidth >= optionsJ0.outHeight) {
            float fHeight = safeInteractRect.height() * 0.2f;
            float f16 = optionsJ0.outWidth;
            float f17 = optionsJ0.outHeight;
            float f18 = (f16 * fHeight) / f17;
            float f19 = iMin;
            if (f18 >= f19) {
                f18 = f19 * 0.95f;
                fHeight = (f17 * f18) / f16;
            }
            size = new Size((int) f18, (int) fHeight);
        } else {
            float fWidth = safeInteractRect.width() * 0.3f;
            float f26 = optionsJ0.outHeight;
            float f27 = optionsJ0.outWidth;
            float f28 = (f26 * fWidth) / f27;
            float f29 = iMin;
            if (f28 >= f29) {
                f28 = f29 * 0.95f;
                fWidth = (f27 * f28) / f26;
            }
            size = new Size((int) fWidth, (int) f28);
        }
        m2.j(nVar.H(), "createDefaultThumbBitmapSize: result:[w:" + size.getWidth() + " h:" + size.getHeight() + "], decode:[w:" + optionsJ0.outWidth + ",h:" + optionsJ0.outHeight + "], safeInteractRect:[w:" + safeInteractRect.width() + ",h:" + safeInteractRect.height() + ']', null);
        return size;
    }
}
