package ho0;

import com.tencent.maas.moviecomposing.EqualizerPeakingFilterParams;
import com.tencent.maas.moviecomposing.VocalEnhancementParams;
import com.tencent.maas.moviecomposing.VocalEnhancementProcessor;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final zj0.r0 f263493a;

    /* renamed from: b, reason: collision with root package name */
    public final jo0.a f263494b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f263495c;

    /* renamed from: d, reason: collision with root package name */
    public final x0 f263496d;

    public b(zj0.r0 r0Var, jo0.a requestListener) {
        kotlin.jvm.internal.o.g(requestListener, "requestListener");
        this.f263493a = r0Var;
        this.f263494b = requestListener;
        this.f263495c = new ConcurrentHashMap();
        this.f263496d = y0.a(p1.f293214a.plus(r3.a(null, 1, null)));
    }

    public static final String a(b bVar, String str, String str2, EqualizerPeakingFilterParams[] equalizerPeakingFilterParamsArr) {
        bVar.getClass();
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m() || !r6Var.x() || r6Var.z() <= 0 || equalizerPeakingFilterParamsArr == null) {
            return str;
        }
        String strA = go0.l.a("wav", bVar.b(str, str2));
        boolean zIa = ((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Ia();
        VocalEnhancementParams vocalEnhancementParams = new VocalEnhancementParams();
        vocalEnhancementParams.f29876a = true;
        vocalEnhancementParams.f29877b = com.tencent.maas.moviecomposing.h.Peaking;
        vocalEnhancementParams.f29878c = equalizerPeakingFilterParamsArr;
        vocalEnhancementParams.f29880e = false;
        vocalEnhancementParams.f29884i = false;
        vocalEnhancementParams.f29892q = false;
        vocalEnhancementParams.f29895t = false;
        vocalEnhancementParams.f29896u = zIa;
        vocalEnhancementParams.f29897v = -18.0f;
        vocalEnhancementParams.f29898w = -40.0f;
        vocalEnhancementParams.f29899x = -10.0f;
        VocalEnhancementProcessor.b(str, strA, vocalEnhancementParams);
        kotlin.jvm.internal.o.d(strA);
        return strA;
    }

    public final String b(String str, String str2) throws NoSuchAlgorithmException {
        byte[] bytes = (str + '_' + str2).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        kotlin.jvm.internal.o.f(strG, "getMessageDigest(...)");
        return strG;
    }
}
