package qe1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class g0 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f336033d;

    public g0(h0 h0Var) {
        this.f336033d = h0Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "TempFileIconLoader";
    }

    @Override // java.lang.Runnable
    public void run() {
        h0 h0Var = this.f336033d;
        r6 absoluteFile = h0Var.f336066b.getFileSystem().getAbsoluteFile(h0Var.f336065a);
        if (absoluteFile == null) {
            h0Var.f336067c.a("Failed to load icon via temp file", h0Var);
            return;
        }
        String strT = absoluteFile.t();
        ArrayList arrayList = new ArrayList();
        arrayList.add(strT);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/tabbar/TempFileIconLoader$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0));
        ie0.a.e(obj, bitmapDecodeFile, "com/tencent/mm/plugin/appbrand/widget/tabbar/TempFileIconLoader$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
        if (bitmapDecodeFile == null) {
            h0Var.f336067c.a("Failed to load icon via temp file", h0Var);
            return;
        }
        z zVar = h0Var.f336070f;
        if (zVar != null) {
            zVar.a(bitmapDecodeFile, h0Var);
        }
    }
}
