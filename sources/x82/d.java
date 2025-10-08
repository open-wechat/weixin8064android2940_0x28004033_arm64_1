package x82;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import ld2.k1;
import ld2.l1;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f421461d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map it = (Map) obj;
        o.g(it, "it");
        m2.j("KTVReverbTMECore", "reportReverb: " + it, null);
        l1.f297701a.a(k1.f297692f, it);
        return f0.f319900a;
    }
}
