package xm2;

import com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout;

/* loaded from: classes13.dex */
public final class c5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ xi3.b f424848d;

    /* renamed from: e */
    public final /* synthetic */ ou4.j f424849e;

    /* renamed from: f */
    public final /* synthetic */ FinderRecordPluginLayout f424850f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(xi3.b bVar, ou4.j jVar, FinderRecordPluginLayout finderRecordPluginLayout) {
        super(0);
        this.f424848d = bVar;
        this.f424849e = jVar;
        this.f424850f = finderRecordPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        xi3.b bVar = this.f424848d;
        wm4.k4 k4Var = bVar.f424026v;
        ou4.j jVar = this.f424849e;
        if (k4Var != null) {
            k4Var.i(jVar);
        }
        if (jVar != null) {
            ah0.v.T(2000L, new b5(bVar, this.f424850f));
        }
        return oh5.f0.f319900a;
    }
}
