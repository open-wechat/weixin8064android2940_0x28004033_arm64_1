package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import d30.z;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f352066d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352067e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f352068f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f352069g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f352070h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f352071i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f352072m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f352073n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, String str2, Bitmap bitmap, ImageView imageView, String str3, boolean z16, Context context, float f16) {
        super(0);
        this.f352066d = str;
        this.f352067e = str2;
        this.f352068f = bitmap;
        this.f352069g = imageView;
        this.f352070h = str3;
        this.f352071i = z16;
        this.f352072m = context;
        this.f352073n = f16;
    }

    @Override // di5.a
    public final Object invoke() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sb6 = new StringBuilder("loadByUrl update ");
        String str = this.f352066d;
        sb6.append(str);
        sb6.append(" url:");
        String str2 = this.f352067e;
        sb6.append(str2);
        m2.j("MicroMsg.TextStatus.StatusImgHandler", sb6.toString(), null);
        w.c(this.f352068f, str);
        ((c30.i) ((z) n0.c(z.class))).ya(str2, w.b(str));
        ImageView imageView = this.f352069g;
        return Boolean.valueOf(imageView.post(new n(imageView, this.f352070h, this.f352068f, this.f352071i, this.f352072m, this.f352073n)));
    }
}
