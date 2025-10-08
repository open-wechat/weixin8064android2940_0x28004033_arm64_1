package y62;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class af extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f430227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f430228e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(jf jfVar, Bitmap bitmap) {
        super(0);
        this.f430227d = jfVar;
        this.f430228e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        View viewF3 = this.f430227d.F3(R.id.opb);
        ImageView imageView = viewF3 != null ? (ImageView) viewF3.findViewById(R.id.oiw) : null;
        if (imageView != null) {
            imageView.setImageBitmap(this.f430228e);
        }
        return oh5.f0.f319900a;
    }
}
