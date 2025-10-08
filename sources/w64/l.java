package w64;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPOptionalParam;
import java.util.HashMap;
import java.util.HashSet;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f389427a = new l();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f389428b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public static final HashSet f389429c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f389430d = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(android.content.Context r22, java.lang.String r23, java.lang.Object r24, boolean r25, boolean r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w64.l.a(android.content.Context, java.lang.String, java.lang.Object, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(g gVar, boolean z16) {
        m2.j("MicroMsg.TPFlexiblePlayerManager", "initPlayer", null);
        gVar.setPlayerOptionalParam(new TPOptionalParam().buildBoolean(147, q64.a.f333486c));
        gVar.setPlayerOptionalParam(new TPOptionalParam().buildLong(102, q64.a.f333487d));
        gVar.setPlayerOptionalParam(new TPOptionalParam().buildLong(148, q64.a.f333488e));
        gVar.setPlayerOptionalParam(new TPOptionalParam().buildBoolean(445, z16));
        gVar.setPlayerOptionalParam(new TPOptionalParam().buildString(452, "assets/shaders"));
        gVar.setLoopback(true);
    }

    public final void c(g gVar, boolean z16) {
        if (gVar == null) {
            return;
        }
        gVar.setOnInfoListener(null);
        gVar.setOnPreparedListener(null);
        gVar.f389409r = kotlinx.coroutines.l.d(y0.b(), p1.f293214a, null, new k(gVar, null), 2, null);
        if (z16) {
            return;
        }
        v.N("MicroMsg.TPFlexiblePlayerManager_release", new j(gVar));
    }
}
