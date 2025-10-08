package u74;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.gc0;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gc0 f370817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService1 f370818e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f370819f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f370820g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f370821h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f370822i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(gc0 gc0Var, TingMediaBrowserService1 tingMediaBrowserService1, String str, int i16, h0 h0Var, h0 h0Var2) {
        super(1);
        this.f370817d = gc0Var;
        this.f370818e = tingMediaBrowserService1;
        this.f370819f = str;
        this.f370820g = i16;
        this.f370821h = h0Var;
        this.f370822i = h0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (kotlin.jvm.internal.o.b(this.f370817d, this.f370818e.f164719x)) {
            if (bitmap == null) {
                m2.e("MicroMsg.TingMediaBrowserService1", "fetch bitmap fail:" + this.f370819f, null);
            } else {
                zs4.b.g(new u(this.f370818e, this.f370819f, bitmap, this.f370817d, this.f370820g, this.f370821h, this.f370822i));
            }
        }
        return f0.f319900a;
    }
}
