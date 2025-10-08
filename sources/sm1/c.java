package sm1;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class c extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f357328d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f357329e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, ImageView imageView) {
        super(2);
        this.f357328d = str;
        this.f357329e = imageView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        mj0.n imageView = (mj0.n) obj;
        Bitmap bitmap = (Bitmap) obj2;
        kotlin.jvm.internal.o.g(imageView, "imageView");
        if (bitmap != null) {
            Context context = a3.f181960a;
            int iD = is4.a.d(context, R.color.a0);
            b bVar = new b(bitmap, this.f357328d, context, this.f357329e);
            if (bitmap.isRecycled()) {
                m2.j("MicroMsg.CardViewUtils", "getPrimaryColor, bitmap is null", null);
                bVar.a(iD);
            } else {
                new b5.f(bitmap).a(new d(bVar, iD));
            }
        }
        return oh5.f0.f319900a;
    }
}
