package n23;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes8.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f308342d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.e("MagicBrushClientMgr", "remote exception: ".concat(it), null);
        y33.i.Lb(y33.j.f429387e, "magicbrush", "remoteException-IMBServerMgr", it, null, 0.0f, 24, null);
        return f0.f319900a;
    }
}
