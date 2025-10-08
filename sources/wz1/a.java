package wz1;

import com.tencent.mm.sdk.platformtools.m2;
import gl.h3;
import ht4.e0;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a extends h3 {
    public static final e0 F = h3.initAutoDBInfo(h3.class);
    public static final SimpleDateFormat G = new SimpleDateFormat("yyyy.MM.dd HH:mm", Locale.ENGLISH);

    public final String Q0(long j16) {
        try {
            String str = G.format(Long.valueOf(j16));
            o.d(str);
            return str;
        } catch (Throwable th6) {
            m2.n("MicroMsg.FavDelMgr", th6, "format err", new Object[0]);
            return String.valueOf(j16);
        }
    }

    @Override // gl.h3, ht4.f0
    public e0 getDBInfo() {
        return F;
    }

    public String toString() {
        return toJSON().toString() + "delTimeF:" + Q0(D0()) + " updateTimeF:" + Q0(E0());
    }
}
