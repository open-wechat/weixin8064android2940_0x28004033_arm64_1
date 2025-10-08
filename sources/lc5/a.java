package lc5;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import eo.d0;
import kotlin.jvm.internal.o;
import y20.i;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f297474a;

    public static final void a(di5.a aVar) {
        Boolean bool = f297474a;
        Boolean bool2 = Boolean.TRUE;
        if (o.b(bool, bool2)) {
            m2.j("MicroMsg.AffQBarSoLoader", "loadQBarSo loaded success already", null);
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        try {
            ((s01.f) ((i) n0.c(i.class))).aa();
            d0.n("XNet");
            d0.n("opencv_world");
            d0.n("QBar");
            if (aVar != null) {
                aVar.invoke();
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.AffQBarSoLoader", th6, "loadQBarSo exception", new Object[0]);
            bool2 = Boolean.FALSE;
        }
        f297474a = bool2;
        m2.j("MicroMsg.AffQBarSoLoader", "loadQBarSo soLoaded: " + f297474a, null);
    }
}
