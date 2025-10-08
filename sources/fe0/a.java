package fe0;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import i40.g0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f227973d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            i iVar = i.f227985a;
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).ae(a3.f181960a, bundle, true, true, new g(bundle));
        }
        return f0.f319900a;
    }
}
