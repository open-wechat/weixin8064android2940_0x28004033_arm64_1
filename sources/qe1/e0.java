package qe1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class e0 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f336024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f336025e;

    public e0(f0 f0Var, AppBrandRuntime appBrandRuntime) {
        this.f336025e = f0Var;
        this.f336024d = appBrandRuntime;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "PackageIconLoader";
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f336025e;
        InputStream inputStreamQ = u9.q(this.f336024d, f0Var.f336065a);
        ArrayList arrayList = new ArrayList();
        arrayList.add(inputStreamQ);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/tabbar/PackageIconLoader$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList.get(0));
        ie0.a.e(obj, bitmapDecodeStream, "com/tencent/mm/plugin/appbrand/widget/tabbar/PackageIconLoader$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;");
        if (bitmapDecodeStream == null) {
            f0Var.f336067c.a("Failed to load icon via package path", f0Var);
        } else {
            z zVar = f0Var.f336070f;
            if (zVar != null) {
                zVar.a(bitmapDecodeStream, f0Var);
            }
        }
        if (inputStreamQ != null) {
            x8.v1(inputStreamQ);
        }
    }
}
