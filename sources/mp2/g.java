package mp2;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import oh5.n;

@cv4.b(dependencies = {y20.i.class})
/* loaded from: classes2.dex */
public final class g extends w implements o00.e {

    /* renamed from: f, reason: collision with root package name */
    public r4 f306133f;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f306131d = oh5.h.a(f.f306130d);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f306132e = oh5.h.a(e.f306129d);

    /* renamed from: g, reason: collision with root package name */
    public final String f306134g = "FinderAudioService_showNewTipsKey";

    public final x00.h aa() {
        return (x00.h) ((n) this.f306131d).getValue();
    }

    public void da(Context context, byte[] bArr, Map map) {
        o.g(context, "context");
        x00.h hVarAa = aa();
        if (map == null) {
            map = new HashMap();
        }
        hVarAa.getClass();
        l.d(y0.b(), null, null, new x00.e(hVarAa, map, context, bArr, null), 3, null);
    }

    public void fa(Context context, byte[] bArr, Map map, boolean z16) {
        o.g(context, "context");
        x00.h hVarAa = aa();
        if (map == null) {
            map = new HashMap();
        }
        hVarAa.getClass();
        l.d(y0.b(), null, null, new x00.d(hVarAa, map, context, z16, bArr, null), 3, null);
    }

    public void ga(Context context) {
        o.g(context, "context");
        x00.h hVarAa = aa();
        hVarAa.getClass();
        l.d(y0.b(), null, null, new x00.f(hVarAa, context, null), 3, null);
    }

    public void ma() {
        x00.h hVarAa = aa();
        hVarAa.getClass();
        m2.j("start to destroyEngine", "MicroMsg.FinderAudioRoute", null);
        l.d(y0.b(), null, null, new x00.g(hVarAa, null), 3, null);
    }
}
