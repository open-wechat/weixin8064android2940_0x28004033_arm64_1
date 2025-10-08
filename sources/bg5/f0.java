package bg5;

import android.graphics.Bitmap;
import android.webkit.ValueCallback;
import com.tencent.xweb.n2;
import java.util.Objects;

/* loaded from: classes6.dex */
public class f0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f15756a;

    public f0(i0 i0Var, ValueCallback valueCallback) {
        this.f15756a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Objects.toString(obj);
        n2 n2Var = new n2();
        ValueCallback valueCallback = this.f15756a;
        if (obj == null) {
            n2Var.f204334a = -1;
            valueCallback.onReceiveValue(n2Var);
            return;
        }
        try {
            try {
                gg5.j0 j0Var = new gg5.j0(obj, "getCaptureStatus", new Class[0]);
                gg5.j0 j0Var2 = new gg5.j0(obj, "getBitmap", new Class[0]);
                boolean z16 = true;
                if (j0Var2.f246961e == null) {
                    n2Var.f204335b = null;
                    n2Var.f204334a = -1;
                } else {
                    if (j0Var.f246961e != null) {
                        z16 = false;
                    }
                    if (z16) {
                        n2Var.f204335b = null;
                        n2Var.f204334a = -1;
                    } else {
                        int iIntValue = ((Integer) j0Var.b(new Object[0])).intValue();
                        n2Var.f204334a = iIntValue;
                        if (iIntValue == 0) {
                            n2Var.f204335b = (Bitmap) j0Var2.b(new Object[0]);
                        }
                        n2Var.toString();
                    }
                }
            } catch (Exception e16) {
                n2Var.f204335b = null;
                n2Var.f204334a = -1;
                e16.getMessage();
            }
            valueCallback.onReceiveValue(n2Var);
        } catch (Throwable th6) {
            valueCallback.onReceiveValue(n2Var);
            throw th6;
        }
    }
}
