package p64;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ k f325351d;

    /* renamed from: e */
    public final /* synthetic */ String f325352e;

    /* renamed from: f */
    public final /* synthetic */ boolean f325353f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, String str, boolean z16) {
        super(1);
        this.f325351d = kVar;
        this.f325352e = str;
        this.f325353f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        k kVar = this.f325351d;
        ImageView imageView = (ImageView) kVar.f325365f.get();
        if (imageView != null) {
            if (kotlin.jvm.internal.o.b(this.f325352e, imageView.getTag(R.id.nwm))) {
                imageView.setImageDrawable(i.a().i(bitmap, this.f325353f, kVar.f325361b, kVar.f325362c));
            }
        }
        return oh5.f0.f319900a;
    }
}
