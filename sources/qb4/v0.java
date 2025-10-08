package qb4;

import android.graphics.Rect;
import android.util.Size;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import java.util.ArrayList;
import wq4.c40;

/* loaded from: classes13.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoPluginLayout f335387d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f335388e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.vlog.model.h1 f335389f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.vlog.model.p f335390g;

    /* renamed from: h */
    public final /* synthetic */ String f335391h;

    /* renamed from: i */
    public final /* synthetic */ Size f335392i;

    /* renamed from: m */
    public final /* synthetic */ Rect f335393m;

    /* renamed from: n */
    public final /* synthetic */ Rect f335394n;

    /* renamed from: o */
    public final /* synthetic */ kotlin.jvm.internal.h0 f335395o;

    /* renamed from: p */
    public final /* synthetic */ kotlin.jvm.internal.c0 f335396p;

    /* renamed from: q */
    public final /* synthetic */ di5.q f335397q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(MultiVideoPluginLayout multiVideoPluginLayout, ArrayList arrayList, com.tencent.mm.plugin.vlog.model.h1 h1Var, com.tencent.mm.plugin.vlog.model.p pVar, String str, Size size, Rect rect, Rect rect2, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.c0 c0Var, di5.q qVar) {
        super(0);
        this.f335387d = multiVideoPluginLayout;
        this.f335388e = arrayList;
        this.f335389f = h1Var;
        this.f335390g = pVar;
        this.f335391h = str;
        this.f335392i = size;
        this.f335393m = rect;
        this.f335394n = rect2;
        this.f335395o = h0Var;
        this.f335396p = c0Var;
        this.f335397q = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = MultiVideoPluginLayout.F1;
        MultiVideoPluginLayout multiVideoPluginLayout = this.f335387d;
        multiVideoPluginLayout.getClass();
        ah0.v.K("MultiVideoPluginLayout_report", true, new z0(multiVideoPluginLayout, 1L));
        mb4.a aVar = mb4.a.f303760a;
        ArrayList arrayList = this.f335388e;
        aVar.d(arrayList);
        com.tencent.mm.plugin.vlog.model.h1 h1Var = this.f335389f;
        aVar.c(h1Var);
        if (multiVideoPluginLayout.f165818u1) {
            aVar.b(116L);
            AudioCacheInfo audioCacheInfo = multiVideoPluginLayout.f165819v.f335321r;
            if (audioCacheInfo != null && audioCacheInfo.f146507s) {
                aVar.b(117L);
            }
        }
        com.tencent.mm.plugin.vlog.model.p pVar = this.f335390g;
        String outPath = this.f335391h;
        kotlin.jvm.internal.o.f(outPath, "$outPath");
        RecordConfigProvider recordConfigProvider = multiVideoPluginLayout.E;
        kotlin.jvm.internal.o.d(recordConfigProvider);
        VideoTransPara videoParam = recordConfigProvider.f146462n;
        kotlin.jvm.internal.o.f(videoParam, "videoParam");
        com.tencent.mm.plugin.vlog.model.g0.a(pVar, outPath, videoParam, this.f335392i, this.f335393m, false, false, 48, null);
        float[] fArr = (float[]) this.f335395o.f292782d;
        com.tencent.mm.plugin.vlog.model.p pVar2 = this.f335390g;
        pVar2.b(this.f335394n, fArr, arrayList);
        pVar2.c(multiVideoPluginLayout.T.f363227r.f279045a);
        if (multiVideoPluginLayout.f165816t1) {
            multiVideoPluginLayout.f165827y0.z();
            pVar2.d(null);
            throw null;
        }
        c40 c40VarF = pVar2.f();
        c40VarF.f396138s = multiVideoPluginLayout.f165822w1;
        boolean z16 = this.f335396p.f292771d;
        di5.q qVar = this.f335397q;
        if (z16) {
            Rect rect = new Rect();
            com.tencent.mm.plugin.vlog.model.x.f(c40VarF.f396131i.f397057g, rect);
            h1Var.t(rect);
            gk3.c cVarE = com.tencent.mm.plugin.vlog.model.x.e(c40VarF);
            ((gk3.f) cVarE).e();
            h1Var.p(cVarE);
            h1Var.l(c40VarF.f396131i.f397059i, new s0(cVarE, qVar, c40VarF));
        } else {
            com.tencent.mm.plugin.vlog.model.n nVar = new com.tencent.mm.plugin.vlog.model.n();
            nVar.f165612b = false;
            RecordConfigProvider recordConfigProvider2 = multiVideoPluginLayout.E;
            kotlin.jvm.internal.o.d(recordConfigProvider2);
            VideoTransPara videoParam2 = recordConfigProvider2.f146462n;
            kotlin.jvm.internal.o.f(videoParam2, "videoParam");
            nVar.h(true, videoParam2);
            com.tencent.mm.plugin.vlog.model.f0.a(nVar, c40VarF, false, new u0(qVar), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
