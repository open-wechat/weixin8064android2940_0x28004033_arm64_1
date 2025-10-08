package s54;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import d30.z;
import java.lang.reflect.InvocationTargetException;
import oh5.f0;

/* loaded from: classes7.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f352039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b64.f f352041f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f352042g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f352043h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f352044i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f352045m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f352046n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ImageView imageView, String str, b64.f fVar, Bitmap bitmap, String str2, int i16, Context context, String str3) {
        super(0);
        this.f352039d = imageView;
        this.f352040e = str;
        this.f352041f = fVar;
        this.f352042g = bitmap;
        this.f352043h = str2;
        this.f352044i = i16;
        this.f352045m = context;
        this.f352046n = str3;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ImageView imageView = this.f352039d;
        imageView.post(new j(imageView, this.f352044i, this.f352042g, this.f352041f, this.f352045m, this.f352046n));
        StringBuilder sb6 = new StringBuilder("handleImgOnlyByUrl update ");
        String str = this.f352040e;
        sb6.append(str);
        sb6.append(' ');
        sb6.append(this.f352041f.field_StatusID);
        m2.j("MicroMsg.TextStatus.StatusImgHandler", sb6.toString(), null);
        w.c(this.f352042g, str);
        Bitmap bitmapB = w.b(str);
        ((c30.i) ((z) n0.c(z.class))).ya(this.f352043h, bitmapB);
        return f0.f319900a;
    }
}
