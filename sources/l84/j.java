package l84;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppMediaBrowserService;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.gc0;
import kotlin.jvm.internal.h0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gc0 f296706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TingPlayAppMediaBrowserService f296707e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f296708f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f296709g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f296710h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f296711i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(gc0 gc0Var, TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService, String str, int i16, h0 h0Var, h0 h0Var2) {
        super(1);
        this.f296706d = gc0Var;
        this.f296707e = tingPlayAppMediaBrowserService;
        this.f296708f = str;
        this.f296709g = i16;
        this.f296710h = h0Var;
        this.f296711i = h0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService = this.f296707e;
        if (kotlin.jvm.internal.o.b(this.f296706d, tingPlayAppMediaBrowserService.f164741x)) {
            if (bitmap == null) {
                m2.e(tingPlayAppMediaBrowserService.f164731n, "fetch bitmap fail:" + this.f296708f, null);
            } else {
                zs4.b.g(new i(this.f296707e, this.f296708f, bitmap, this.f296706d, this.f296709g, this.f296710h, this.f296711i));
            }
        }
        return f0.f319900a;
    }
}
