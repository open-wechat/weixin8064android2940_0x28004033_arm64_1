package u74;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.kb0;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb0 f370796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService f370797e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f370798f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f370799g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f370800h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f370801i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(kb0 kb0Var, TingMediaBrowserService tingMediaBrowserService, String str, int i16, h0 h0Var, h0 h0Var2) {
        super(1);
        this.f370796d = kb0Var;
        this.f370797e = tingMediaBrowserService;
        this.f370798f = str;
        this.f370799g = i16;
        this.f370800h = h0Var;
        this.f370801i = h0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (kotlin.jvm.internal.o.b(this.f370796d, this.f370797e.f164701s)) {
            if (bitmap == null) {
                m2.e("MicroMsg.TingMediaBrowserService", "fetch bitmap fail:" + this.f370798f, null);
            } else {
                zs4.b.g(new l(this.f370797e, this.f370798f, bitmap, this.f370796d, this.f370799g, this.f370800h, this.f370801i));
            }
        }
        return f0.f319900a;
    }
}
