package s54;

import android.graphics.Bitmap;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import d30.z;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f351988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f351989e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f351990f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b64.f f351991g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bitmap f351992h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f351993i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ImageView f351994m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f351995n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ WeakReference f351996o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f351997p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ a f351998q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(long j16, String str, String str2, b64.f fVar, Bitmap bitmap, String str3, ImageView imageView, int i16, WeakReference weakReference, String str4, a aVar) {
        super(0);
        this.f351988d = j16;
        this.f351989e = str;
        this.f351990f = str2;
        this.f351991g = fVar;
        this.f351992h = bitmap;
        this.f351993i = str3;
        this.f351994m = imageView;
        this.f351995n = i16;
        this.f351996o = weakReference;
        this.f351997p = str4;
        this.f351998q = aVar;
    }

    @Override // di5.a
    public final Object invoke() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sb6 = new StringBuilder("handleImgUrl update ");
        sb6.append(System.currentTimeMillis() - this.f351988d);
        sb6.append(' ');
        sb6.append(this.f351989e);
        sb6.append(' ');
        String str = this.f351990f;
        sb6.append(str);
        m2.j("MicroMsg.TextStatus.StatusImgHandler", sb6.toString(), null);
        b64.f fVar = this.f351991g;
        ImageView imageView = this.f351994m;
        int i16 = this.f351995n;
        WeakReference weakReference = this.f351996o;
        String str2 = this.f351997p;
        a aVar = this.f351998q;
        w.c(this.f351992h, str);
        Bitmap bitmapB = w.b(str);
        ((c30.i) ((z) n0.c(z.class))).ya(this.f351993i, bitmapB);
        return Boolean.valueOf(imageView.post(new c(imageView, i16, bitmapB, fVar, weakReference, str2, aVar)));
    }
}
