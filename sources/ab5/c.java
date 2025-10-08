package ab5;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Matrix;
import android.widget.ImageView;
import androidx.lifecycle.y;
import db5.m;
import db5.n;
import db5.w;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.jvm.internal.o;
import oh5.j;
import wa5.g;
import wa5.l;
import wa5.q;
import wa5.v;

/* loaded from: classes14.dex */
public abstract class c {
    public static Matrix a(Matrix applyTransform, v transform, long j16, boolean z16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        o.g(applyTransform, "$this$applyTransform");
        o.g(transform, "transform");
        if (z16) {
            applyTransform.reset();
        }
        long j17 = transform.f390272e;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j17 >> 32));
        int i17 = g.f390239c;
        float f16 = (int) (j16 >> 32);
        applyTransform.postRotate(transform.f390270c, fIntBitsToFloat * f16, Float.intBitsToFloat((int) (j17 & KeyboardMap.kValueMask)) * g.b(j16));
        long j18 = transform.f390268a;
        float fB = q.b(j18);
        float fC = q.c(j18);
        long j19 = transform.f390271d;
        applyTransform.postScale(fB, fC, Float.intBitsToFloat((int) (j19 >> 32)) * f16, Float.intBitsToFloat((int) (j19 & KeyboardMap.kValueMask)) * g.b(j16));
        long j26 = transform.f390269b;
        applyTransform.postTranslate(l.b(j26), l.c(j26));
        return applyTransform;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final androidx.lifecycle.o b(Context context) {
        o.g(context, "<this>");
        if (context instanceof y) {
            return ((y) context).getLifecycle();
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        o.f(baseContext, "getBaseContext(...)");
        return b(baseContext);
    }

    public static final db5.b c(ImageView.ScaleType scaleType) {
        o.g(scaleType, "<this>");
        int i16 = b.f2179a[scaleType.ordinal()];
        db5.b bVar = db5.a.f209837a;
        db5.b bVar2 = db5.a.f209841e;
        switch (i16) {
            case 1:
                int i17 = db5.b.f209847a;
                return bVar;
            case 2:
                int i18 = db5.b.f209847a;
                return bVar;
            case 3:
                int i19 = db5.b.f209847a;
                return bVar;
            case 4:
                int i26 = db5.b.f209847a;
                break;
            case 5:
                int i27 = db5.b.f209847a;
                return db5.a.f209845i;
            case 6:
                int i28 = db5.b.f209847a;
                break;
            case 7:
                int i29 = db5.b.f209847a;
                break;
            case 8:
                int i36 = db5.b.f209847a;
                break;
            default:
                throw new j();
        }
        return bVar2;
    }

    public static final n d(ImageView.ScaleType scaleType) {
        o.g(scaleType, "<this>");
        int i16 = b.f2179a[scaleType.ordinal()];
        w wVar = m.f209877f;
        n nVar = m.f209873b;
        switch (i16) {
            case 1:
                int i17 = n.f209879a;
                return wVar;
            case 2:
                int i18 = n.f209879a;
                return m.f209878g;
            case 3:
                int i19 = n.f209879a;
                break;
            case 4:
                int i26 = n.f209879a;
                break;
            case 5:
                int i27 = n.f209879a;
                break;
            case 6:
                int i28 = n.f209879a;
                return wVar;
            case 7:
                int i29 = n.f209879a;
                return m.f209872a;
            case 8:
                int i36 = n.f209879a;
                return m.f209876e;
            default:
                throw new j();
        }
        return nVar;
    }
}
