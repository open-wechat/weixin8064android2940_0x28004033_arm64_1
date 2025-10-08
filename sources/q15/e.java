package q15;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wk5.h0;

/* loaded from: classes.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f332321d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strIa = ((oy1.e) ((e0) n0.c(e0.class))).Ia("clicfg_magicemoji_keepalive_timeout", "");
        o.f(strIa, "getExpt(...)");
        Long lH = h0.h(strIa);
        m2.j("MicroMsg.MEChattingMgr", "destroyTimeout value is " + lH, null);
        return Long.valueOf(lH != null ? lH.longValue() : 60000L);
    }
}
