package a74;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f1484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f1485e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f1486f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f1487g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, String str, Bitmap bitmap, View view) {
        super(0);
        this.f1484d = hVar;
        this.f1485e = str;
        this.f1486f = bitmap;
        this.f1487g = view;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f1484d;
        String strD = hVar.d();
        StringBuilder sb6 = new StringBuilder("showCoverBitmapInternal ");
        sb6.append(this.f1485e);
        sb6.append(" bitmap:");
        Bitmap bitmap = this.f1486f;
        sb6.append(bitmap);
        m2.j(strD, sb6.toString(), null);
        View view = this.f1487g;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
        layoutParams.gravity = 17;
        ImageView imageView = hVar.f1490c;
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
        hVar.f1488a.addView(imageView, layoutParams);
        return f0.f319900a;
    }
}
