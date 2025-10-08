package v85;

import android.content.ContentResolver;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.wxmm.v2helper;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final b f380249a;

    /* renamed from: b, reason: collision with root package name */
    public int f380250b;

    /* renamed from: c, reason: collision with root package name */
    public int f380251c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f380252d;

    /* renamed from: e, reason: collision with root package name */
    public int f380253e;

    /* renamed from: f, reason: collision with root package name */
    public final g f380254f;

    /* renamed from: g, reason: collision with root package name */
    public final ContentResolver f380255g;

    /* renamed from: h, reason: collision with root package name */
    public final a f380256h;

    /* renamed from: i, reason: collision with root package name */
    public final v63.d f380257i;

    public f(Context context, b listener, int i16, i iVar) {
        if ((i16 & 1) != 0) {
            context = a3.f181960a;
            o.f(context, "getContext(...)");
        }
        o.g(context, "context");
        o.g(listener, "listener");
        this.f380249a = listener;
        this.f380254f = h.a(new c(this));
        this.f380255g = context.getContentResolver();
        this.f380256h = new a(new e(this));
        v63.d dVar = new v63.d(context);
        dVar.f379358g = new d(this);
        this.f380257i = dVar;
    }

    public final boolean a() {
        if (this.f380252d) {
            if ((((this.f380250b + this.f380253e) % v2helper.VOIP_ENC_HEIGHT_LV1) / 90) % 2 != 1) {
                return false;
            }
        } else if (((((this.f380253e + this.f380251c) + this.f380250b) % v2helper.VOIP_ENC_HEIGHT_LV1) / 90) % 2 != 1) {
            return false;
        }
        return true;
    }

    public final int b() {
        return ((Number) ((n) this.f380254f).getValue()).intValue() == 1 ? this.f380251c : (this.f380251c + 90) % v2helper.VOIP_ENC_HEIGHT_LV1;
    }

    public final int c() {
        return ((Number) ((n) this.f380254f).getValue()).intValue() == 1 ? this.f380250b : (this.f380250b + 270) % v2helper.VOIP_ENC_HEIGHT_LV1;
    }

    public final void d() {
        int iL = nk.l(a3.f181960a);
        int i16 = 0;
        if (iL != 0) {
            if (iL == 1) {
                i16 = 90;
            } else if (iL == 2) {
                i16 = 180;
            } else if (iL == 3) {
                i16 = 270;
            }
        }
        if (this.f380250b != i16) {
            this.f380250b = i16;
            ((s85.n) this.f380249a).f353931a.G0();
            m2.j("MicroMsg.VoIPMPDeviceController", "ui rotate changed to " + i16, null);
        }
    }
}
