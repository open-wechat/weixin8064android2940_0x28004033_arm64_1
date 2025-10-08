package l84;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.support.v4.media.session.MediaSessionCompat$Token;
import com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppMediaBrowserService;
import gf5.gc0;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingPlayAppMediaBrowserService f296699d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f296700e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f296701f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gc0 f296702g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f296703h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f296704i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h0 f296705m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService, String str, Bitmap bitmap, gc0 gc0Var, int i16, h0 h0Var, h0 h0Var2) {
        super(0);
        this.f296699d = tingPlayAppMediaBrowserService;
        this.f296700e = str;
        this.f296701f = bitmap;
        this.f296702g = gc0Var;
        this.f296703h = i16;
        this.f296704i = h0Var;
        this.f296705m = h0Var2;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String coverUrl = this.f296700e;
        kotlin.jvm.internal.o.f(coverUrl, "$coverUrl");
        TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService = this.f296699d;
        tingPlayAppMediaBrowserService.f164737t = coverUrl;
        tingPlayAppMediaBrowserService.f164738u = this.f296701f;
        t tVar = tingPlayAppMediaBrowserService.f164736s;
        if (tVar != null) {
            gc0 gc0Var = this.f296702g;
            int i16 = this.f296703h;
            Object element = this.f296704i.f292782d;
            kotlin.jvm.internal.o.f(element, "element");
            String str = (String) element;
            String str2 = (String) this.f296705m.f292782d;
            Bitmap bitmap = this.f296701f;
            android.support.v4.media.session.y yVar = tingPlayAppMediaBrowserService.f164733p;
            if (yVar == null) {
                kotlin.jvm.internal.o.o("mSession");
                throw null;
            }
            MediaSessionCompat$Token mediaSessionCompat$TokenB = yVar.b();
            kotlin.jvm.internal.o.f(mediaSessionCompat$TokenB, "getSessionToken(...)");
            tVar.d(gc0Var, i16, str, str2, bitmap, mediaSessionCompat$TokenB);
        }
        return f0.f319900a;
    }
}
