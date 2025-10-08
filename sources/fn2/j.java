package fn2;

import com.tencent.mm.sdk.platformtools.m2;
import sf2.d3;

/* loaded from: classes14.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f232117d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f232118e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f232119f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y f232120g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f232121h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f232122i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(e eVar, g gVar, String str, y yVar, boolean z16, h hVar) {
        super(0);
        this.f232117d = eVar;
        this.f232118e = gVar;
        this.f232119f = str;
        this.f232120g = yVar;
        this.f232121h = z16;
        this.f232122i = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        long j16;
        e eVar = this.f232117d;
        eVar.C = true;
        long j17 = eVar.f232051j;
        g gVar = this.f232118e;
        dm.g gVar2 = gVar.f232103d;
        d dVar = e.V;
        d3 d3Var = gVar.f232102c;
        y yVar = this.f232120g;
        String str = this.f232119f;
        if (gVar2 != null) {
            dVar.e(eVar, gVar2);
            e eVar2 = eVar.S;
            dm.g gVar3 = gVar.f232103d;
            if (eVar2 != null) {
                eVar.G = d3Var != null ? d3Var.field_cacheSize : 0L;
                kotlin.jvm.internal.o.d(gVar3);
                long j18 = gVar3.field_recvedBytes;
                j16 = j17;
                long j19 = eVar.G - eVar.F;
                long j26 = j18 - j19;
                if (j19 < 0 || j26 < 0) {
                    e eVar3 = eVar.S;
                    kotlin.jvm.internal.o.d(eVar3);
                    eVar3.f232051j = 0L;
                    eVar.f232051j = j18;
                    e eVar4 = eVar.S;
                    kotlin.jvm.internal.o.d(eVar4);
                    eVar4.N = true;
                    m2.j("FinderNetworkFlowReport", "PLAY_handleOnPlayItemClose#closeitem segment invalid trp:" + j18 + '-' + j26 + '-' + j19 + "  " + eVar.Q + ' ' + str, null);
                } else {
                    e eVar5 = eVar.S;
                    kotlin.jvm.internal.o.d(eVar5);
                    eVar5.N = true;
                    e eVar6 = eVar.S;
                    kotlin.jvm.internal.o.d(eVar6);
                    eVar6.f232051j = j26;
                    eVar.f232051j = j19;
                    m2.s("FinderNetworkFlowReport", "PLAY_handleOnPlayItemClose#closeitem segment valid trp:" + j18 + '-' + j26 + '-' + j19 + "  " + eVar.Q + ' ' + str, null);
                }
            } else {
                j16 = j17;
                m2.j("FinderNetworkFlowReport", "PLAY_handleOnPlayItemClose#closeitem " + eVar.Q + ' ' + str, null);
            }
            kotlin.jvm.internal.o.d(gVar3);
            yVar.c(gVar3.field_recvedBytes);
        } else {
            j16 = j17;
            if (d3Var != null) {
                dVar.d(eVar, d3Var);
                m2.j("FinderNetworkFlowReport", "PLAY_handleOnPlayItemClose#closeitem " + eVar.Q + ' ' + str + " updateFromMediaCacheOnStop from " + eVar.f232051j, null);
            } else {
                m2.j("FinderNetworkFlowReport", "PLAY_handleOnPlayItemClose#closeitem " + eVar.Q + ' ' + str + " invalid state.", null);
            }
        }
        boolean z16 = this.f232121h;
        if (j16 > 0) {
            eVar.f232051j += j16;
            m2.j("FinderNetworkFlowReport", "PLAY_handleOnPlayItemClose#onDownloaderStop " + z16 + ' ' + eVar.Q + ' ' + str + " beforeItemSize:" + j16 + ' ' + eVar, null);
        } else {
            m2.j("FinderNetworkFlowReport", "PLAY_handleOnPlayItemClose#onDownloaderStop " + z16 + ' ' + eVar.Q + ' ' + str + ' ' + eVar, null);
        }
        if (z16) {
            y.a(yVar, eVar.f232063v, this.f232122i, "handleOnPlayItemClose#" + str);
        }
        return oh5.f0.f319900a;
    }
}
