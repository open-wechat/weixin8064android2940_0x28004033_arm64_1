package pz1;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f331905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f331906e;

    public o(p pVar, Bitmap bitmap) {
        this.f331906e = pVar;
        this.f331905d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVar = this.f331906e;
        View view = pVar.f331908e.f94598v;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/views/FaceDetectView$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/facedetect/views/FaceDetectView$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        pVar.f331908e.f94598v.setBackgroundDrawable(new BitmapDrawable(this.f331905d));
    }
}
