package u74;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.support.v4.media.session.MediaSessionCompat$Token;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;
import gf5.gc0;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService1 f370810d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370811e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f370812f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gc0 f370813g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f370814h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f370815i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h0 f370816m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(TingMediaBrowserService1 tingMediaBrowserService1, String str, Bitmap bitmap, gc0 gc0Var, int i16, h0 h0Var, h0 h0Var2) {
        super(0);
        this.f370810d = tingMediaBrowserService1;
        this.f370811e = str;
        this.f370812f = bitmap;
        this.f370813g = gc0Var;
        this.f370814h = i16;
        this.f370815i = h0Var;
        this.f370816m = h0Var2;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String coverUrl = this.f370811e;
        kotlin.jvm.internal.o.f(coverUrl, "$coverUrl");
        TingMediaBrowserService1 tingMediaBrowserService1 = this.f370810d;
        tingMediaBrowserService1.f164714s = coverUrl;
        tingMediaBrowserService1.f164715t = this.f370812f;
        i84.a aVar = tingMediaBrowserService1.f164713r;
        if (aVar != null) {
            gc0 gc0Var = this.f370813g;
            int i16 = this.f370814h;
            Object element = this.f370815i.f292782d;
            kotlin.jvm.internal.o.f(element, "element");
            String str = (String) element;
            String str2 = (String) this.f370816m.f292782d;
            Bitmap bitmap = this.f370812f;
            android.support.v4.media.session.y yVar = tingMediaBrowserService1.f164710o;
            if (yVar == null) {
                kotlin.jvm.internal.o.o("mSession");
                throw null;
            }
            MediaSessionCompat$Token mediaSessionCompat$TokenB = yVar.b();
            kotlin.jvm.internal.o.f(mediaSessionCompat$TokenB, "getSessionToken(...)");
            ((i84.h) aVar).e(gc0Var, i16, str, str2, bitmap, mediaSessionCompat$TokenB);
        }
        return f0.f319900a;
    }
}
