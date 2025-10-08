package to;

import android.os.Handler;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes14.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public final String f366099a;

    /* renamed from: b, reason: collision with root package name */
    public Handler f366100b;

    /* renamed from: c, reason: collision with root package name */
    public vo.d f366101c;

    /* renamed from: d, reason: collision with root package name */
    public q3 f366102d;

    public t(vo.d dVar) {
        this.f366099a = "";
        this.f366101c = dVar;
        this.f366099a = dVar.f385238i + "_DanmakuMeasureManager";
    }

    public static void a(vo.d dVar, uo.a aVar) {
        if (aVar.e()) {
            return;
        }
        uo.b bVarB = dVar.b(aVar).b(aVar);
        aVar.f374531i = bVarB.f374548a + (vo.d.d().f385245e * 2);
        aVar.f374532j = bVarB.f374549b + (vo.d.d().f385244d * 2);
        uo.f fVar = (uo.f) aVar;
        fVar.f374545w = false;
        fVar.D = ((int) (fVar.b() + fVar.f374531i)) / fVar.f374527e.f425674a;
    }
}
