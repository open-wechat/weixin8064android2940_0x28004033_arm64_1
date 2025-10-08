package eb3;

import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.plugin.mv.ui.uic.h6;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import oh5.f0;
import xa3.g0;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h6 f220080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f220081e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d74.c f220082f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f220083g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f220084h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h6 h6Var, int i16, d74.c cVar, long j16, List list) {
        super(2);
        this.f220080d = h6Var;
        this.f220081e = i16;
        this.f220082f = cVar;
        this.f220083g = j16;
        this.f220084h = list;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        xa3.b bVar = (xa3.b) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", "preview transition: " + bVar, null);
        this.f220080d.B3(this.f220081e, bVar);
        MultiMediaEffectVideoLayout multiMediaEffectVideoLayout = (MultiMediaEffectVideoLayout) this.f220082f;
        long j16 = this.f220083g;
        multiMediaEffectVideoLayout.d(j16);
        multiMediaEffectVideoLayout.c();
        ca3.t.g().a().c((int) j16);
        ca3.t.g().a().resume();
        Iterator it = this.f220084h.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (kotlin.jvm.internal.o.b(((xa3.b) it.next()).f421871a, bVar != null ? bVar.f421871a : null)) {
                break;
            }
            i16++;
        }
        int i17 = i16 + 1;
        if (i17 < 0) {
            i17 = 0;
        }
        if (zBooleanValue) {
            MvCreateActionStruct mvCreateActionStructC = g0.f421913a.c();
            mvCreateActionStructC.f56575k = 16L;
            mvCreateActionStructC.G = 0;
            mvCreateActionStructC.F = i17;
            mvCreateActionStructC.k();
        } else {
            MvCreateActionStruct mvCreateActionStructC2 = g0.f421913a.c();
            mvCreateActionStructC2.f56575k = 15L;
            mvCreateActionStructC2.G = 0;
            mvCreateActionStructC2.F = i17;
            mvCreateActionStructC2.k();
        }
        return f0.f319900a;
    }
}
