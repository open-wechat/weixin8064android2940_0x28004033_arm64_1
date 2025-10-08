package aj;

import bj.p;
import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import kotlin.jvm.internal.o;
import p23.r0;

/* loaded from: classes8.dex */
public final class b implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public static final b f3731d = new b();

    @Override // r11.f
    public final void a(String str, r11.b bVar) {
        m2.j("MicroMsg.MagicPlayable.JsApiInsertMiniProgramPlayableView", "onRunningStateChanged appId:" + str + " state:" + bVar, null);
        int i16 = bVar == null ? -1 : a.f3730a[bVar.ordinal()];
        if (i16 == 1) {
            m2.j("MagicPlayableMgr", "pausePlayableService", null);
            p pVar = bj.f.f16395b;
            if (pVar != null) {
                m2.j("MicroMsg.AppBrand.MagicPlayableService", "pause", null);
                if (pVar.f16415h) {
                    return;
                }
                e0 e0Var = pVar.f16411d;
                if (e0Var != null) {
                    ((r0) e0Var).r();
                    return;
                } else {
                    o.o("magicBrush");
                    throw null;
                }
            }
            return;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return;
            }
            bj.f.f16394a.a();
            return;
        }
        m2.j("MagicPlayableMgr", "resume", null);
        p pVar2 = bj.f.f16395b;
        if (pVar2 != null) {
            m2.j("MicroMsg.AppBrand.MagicPlayableService", "resume", null);
            e0 e0Var2 = pVar2.f16411d;
            if (e0Var2 != null) {
                ((r0) e0Var2).v();
            } else {
                o.o("magicBrush");
                throw null;
            }
        }
    }
}
