package lt0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d f300293d;

    /* renamed from: e */
    public final /* synthetic */ String f300294e;

    /* renamed from: f */
    public final /* synthetic */ Bitmap f300295f;

    /* renamed from: g */
    public final /* synthetic */ View f300296g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, String str, Bitmap bitmap, View view) {
        super(0);
        this.f300293d = dVar;
        this.f300294e = str;
        this.f300295f = bitmap;
        this.f300296g = view;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar = this.f300293d;
        String strB = dVar.b();
        StringBuilder sb6 = new StringBuilder("showCoverBitmapInternal ");
        sb6.append(this.f300294e);
        sb6.append(" bitmap:");
        Bitmap bitmap = this.f300295f;
        sb6.append(bitmap);
        m2.j(strB, sb6.toString(), null);
        View view = this.f300296g;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
        layoutParams.gravity = 17;
        ImageView imageView = dVar.f300299c;
        imageView.setImageBitmap(bitmap);
        if (view instanceof MMTextureViewRender) {
            Matrix transform = ((MMTextureViewRender) view).getTransform(null);
            o.f(transform, "getTransform(...)");
            float[] fArr = new float[9];
            transform.getValues(fArr);
            float f16 = fArr[0];
            float f17 = fArr[4];
            if (f16 > 0.0f && f17 > 0.0f) {
                imageView.setPivotX(r2.getWidth() / 2.0f);
                imageView.setPivotY(r2.getHeight() / 2.0f);
                imageView.setScaleX(f16);
                imageView.setScaleY(f17);
            }
        }
        dVar.f300297a.addView(imageView, layoutParams);
        return f0.f319900a;
    }
}
