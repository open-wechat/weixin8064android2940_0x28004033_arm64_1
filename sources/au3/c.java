package au3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final AdClickActionInfo f9309a;

    /* renamed from: b, reason: collision with root package name */
    public final SnsInfo f9310b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9311c;

    /* renamed from: d, reason: collision with root package name */
    public final k4 f9312d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9313e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9314f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f9315g;

    /* renamed from: h, reason: collision with root package name */
    public final zt3.d f9316h;

    public c(AdClickActionInfo adClickActionInfo, SnsInfo snsInfo) {
        this(adClickActionInfo, snsInfo, 0, null, false, 0, false, null, 252, null);
    }

    public c(AdClickActionInfo adClickActionInfo, SnsInfo snsInfo, int i16, k4 k4Var) {
        this(adClickActionInfo, snsInfo, i16, k4Var, false, 0, false, null, 240, null);
    }

    public c(AdClickActionInfo adClickActionInfo, SnsInfo snsInfo, int i16, k4 k4Var, boolean z16, int i17, boolean z17, zt3.d dVar, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 4) != 0 ? 0 : i16;
        k4Var = (i18 & 8) != 0 ? null : k4Var;
        z16 = (i18 & 16) != 0 ? false : z16;
        i17 = (i18 & 32) != 0 ? 0 : i17;
        z17 = (i18 & 64) != 0 ? true : z17;
        dVar = (i18 & 128) != 0 ? null : dVar;
        this.f9309a = adClickActionInfo;
        this.f9310b = snsInfo;
        this.f9311c = i16;
        this.f9312d = k4Var;
        this.f9313e = z16;
        this.f9314f = i17;
        this.f9315g = z17;
        this.f9316h = dVar;
    }
}
