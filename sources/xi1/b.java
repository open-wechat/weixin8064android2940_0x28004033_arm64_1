package xi1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes7.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f423975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f423976e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f423977f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, ImageView imageView, String str2) {
        super(1);
        this.f423975d = str;
        this.f423976e = imageView;
        this.f423977f = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ImageView imageView = this.f423976e;
        if (kotlin.jvm.internal.o.b(this.f423975d, imageView.getTag(R.id.bph))) {
            h hVar = h.f423997a;
            m2.j("BizChatUtil", "setForegroundPic requestEffect effectBitmap:" + bitmap, null);
            vu0.a.b().o(this.f423977f, bitmap);
            imageView.setImageBitmap(bitmap);
        } else {
            h hVar2 = h.f423997a;
            m2.j("BizChatUtil", "recycled", null);
        }
        return f0.f319900a;
    }
}
