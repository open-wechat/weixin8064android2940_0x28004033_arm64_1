package aa1;

import bv4.n0;
import c70.h3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import je3.d;
import kotlin.jvm.internal.q;
import oh5.g;

/* loaded from: classes6.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f2001d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4VarG;
        boolean zBooleanValue = false;
        try {
            if (((h3) n0.c(h3.class)) != null) {
                boolean zC = d.c();
                g gVar = b.f2002a;
                Boolean boolValueOf = Boolean.valueOf(zC);
                if (boolValueOf != null && (r4VarG = r4.G()) != null) {
                    r4VarG.x("WeAppV8LiteStrategy#cachedIs3GUserSpace", boolValueOf.booleanValue() ? 1 : 2);
                }
                zBooleanValue = zC;
            }
        } catch (Exception e16) {
            Boolean bool = null;
            m2.j("MicroMsg.AppBrand.WeAppMemoryStrategy", "query is3GUserSpace fail since " + e16, null);
            g gVar2 = b.f2002a;
            r4 r4VarG2 = r4.G();
            int i16 = r4VarG2 != null ? r4VarG2.getInt("WeAppV8LiteStrategy#cachedIs3GUserSpace", 0) : 0;
            if (i16 == 1) {
                bool = Boolean.TRUE;
            } else if (i16 == 2) {
                bool = Boolean.FALSE;
            }
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
