package px2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final w f331784d = new w();

    public w() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("HandOffService", "onAppForeground", null);
        l0.f331759n = true;
        m2.j("HandOffService", "onAppForeground, send alllist", null);
        if (!l0.f331758m.f72932f) {
            m2.j("HandOffService", "webwx is offline, do not sync!", null);
        }
        return oh5.f0.f319900a;
    }
}
