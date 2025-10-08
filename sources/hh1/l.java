package hh1;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes7.dex */
public final class l {

    /* renamed from: a */
    public static final l f261626a = new l();

    /* renamed from: b */
    public static final oh5.g f261627b = oh5.h.a(k.f261625d);

    public final ih1.d a() {
        String strT = ((r4) ((oh5.n) f261627b).getValue()).t("roam_at_device", "");
        kotlin.jvm.internal.o.d(strT);
        if (strT.length() == 0) {
            return new ih1.d("deviceId@raom-at", ih1.g.f270036h, "RoamATDevice", "", "", "primary", "");
        }
        ih1.d dVarB = ih1.d.f270020i.b(strT);
        kotlin.jvm.internal.o.d(dVarB);
        return dVarB;
    }
}
