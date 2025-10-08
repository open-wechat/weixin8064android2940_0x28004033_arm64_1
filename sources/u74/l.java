package u74;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.support.v4.media.session.MediaSessionCompat$Token;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import gf5.kb0;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService f370789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370790e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f370791f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kb0 f370792g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f370793h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f370794i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h0 f370795m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(TingMediaBrowserService tingMediaBrowserService, String str, Bitmap bitmap, kb0 kb0Var, int i16, h0 h0Var, h0 h0Var2) {
        super(0);
        this.f370789d = tingMediaBrowserService;
        this.f370790e = str;
        this.f370791f = bitmap;
        this.f370792g = kb0Var;
        this.f370793h = i16;
        this.f370794i = h0Var;
        this.f370795m = h0Var2;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        TingMediaBrowserService tingMediaBrowserService = this.f370789d;
        tingMediaBrowserService.f164702t = this.f370790e;
        tingMediaBrowserService.f164703u = this.f370791f;
        y74.c cVar = (y74.c) ((oh5.n) tingMediaBrowserService.f164708z).getValue();
        kb0 kb0Var = this.f370792g;
        int i16 = this.f370793h;
        String str = (String) this.f370794i.f292782d;
        String str2 = (String) this.f370795m.f292782d;
        Bitmap bitmap = this.f370791f;
        android.support.v4.media.session.y yVar = tingMediaBrowserService.f164696n;
        if (yVar == null) {
            kotlin.jvm.internal.o.o("mSession");
            throw null;
        }
        MediaSessionCompat$Token mediaSessionCompat$TokenB = yVar.b();
        kotlin.jvm.internal.o.f(mediaSessionCompat$TokenB, "getSessionToken(...)");
        cVar.c(kb0Var, i16, str, str2, bitmap, mediaSessionCompat$TokenB);
        return f0.f319900a;
    }
}
