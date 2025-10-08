package x72;

import ah0.v;
import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f421201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f421202b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f421203c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f421204d;

    public f(ImageView imageView, h hVar, String str, Continuation continuation) {
        this.f421201a = imageView;
        this.f421202b = hVar;
        this.f421203c = str;
        this.f421204d = continuation;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        v.V(new e((Bitmap) obj, this.f421201a, this.f421202b, this.f421203c, this.f421204d));
    }
}
