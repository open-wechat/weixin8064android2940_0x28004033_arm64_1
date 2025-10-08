package be3;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout;

/* loaded from: classes12.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f14765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14766e;

    public m0(q0 q0Var, Bitmap bitmap) {
        this.f14765d = q0Var;
        this.f14766e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f14765d;
        ImageView imageView = q0Var.f14783m;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("finishBlurIv");
            throw null;
        }
        imageView.setImageBitmap(this.f14766e);
        ImageView imageView2 = q0Var.f14783m;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("finishBlurIv");
            throw null;
        }
        imageView2.setVisibility(0);
        AppCompatActivity activity = q0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        CameraKitRecordViewLayout cameraKitRecordViewLayout = ((y) d05.z.f207384a.a(activity).a(y.class)).f14807g;
        if (cameraKitRecordViewLayout == null) {
            return;
        }
        cameraKitRecordViewLayout.setVisibility(4);
    }
}
