package qb4;

import android.graphics.Rect;
import android.util.Size;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import java.util.ArrayList;
import tb4.d2;
import tb4.n1;
import wq4.c40;

/* loaded from: classes13.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335364d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f335365e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.vlog.model.h1 f335366f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.vlog.model.p f335367g;

    /* renamed from: h */
    public final /* synthetic */ String f335368h;

    /* renamed from: i */
    public final /* synthetic */ Size f335369i;

    /* renamed from: m */
    public final /* synthetic */ Rect f335370m;

    /* renamed from: n */
    public final /* synthetic */ Rect f335371n;

    /* renamed from: o */
    public final /* synthetic */ kotlin.jvm.internal.h0 f335372o;

    /* renamed from: p */
    public final /* synthetic */ boolean f335373p;

    /* renamed from: q */
    public final /* synthetic */ di5.q f335374q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, ArrayList arrayList, com.tencent.mm.plugin.vlog.model.h1 h1Var, com.tencent.mm.plugin.vlog.model.p pVar, String str, Size size, Rect rect, Rect rect2, kotlin.jvm.internal.h0 h0Var, boolean z16, di5.q qVar) {
        super(0);
        this.f335364d = multiVideoFullScreenPluginLayout;
        this.f335365e = arrayList;
        this.f335366f = h1Var;
        this.f335367g = pVar;
        this.f335368h = str;
        this.f335369i = size;
        this.f335370m = rect;
        this.f335371n = rect2;
        this.f335372o = h0Var;
        this.f335373p = z16;
        this.f335374q = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = MultiVideoFullScreenPluginLayout.M1;
        MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335364d;
        multiVideoFullScreenPluginLayout.getClass();
        ah0.v.K("MultiVideoPluginLayout_report", true, new y(multiVideoFullScreenPluginLayout, 1L));
        mb4.a aVar = mb4.a.f303760a;
        ArrayList arrayList = this.f335365e;
        aVar.d(arrayList);
        com.tencent.mm.plugin.vlog.model.h1 h1Var = this.f335366f;
        aVar.c(h1Var);
        if (multiVideoFullScreenPluginLayout.A1) {
            aVar.b(116L);
            k kVar = multiVideoFullScreenPluginLayout.f165789w;
            if (kVar == null) {
                kotlin.jvm.internal.o.o("addMusicPlugin");
                throw null;
            }
            AudioCacheInfo audioCacheInfo = kVar.f335321r;
            if (audioCacheInfo != null && audioCacheInfo.f146507s) {
                aVar.b(117L);
            }
        }
        com.tencent.mm.plugin.vlog.model.p pVar = this.f335367g;
        String outPath = this.f335368h;
        kotlin.jvm.internal.o.f(outPath, "$outPath");
        RecordConfigProvider recordConfigProvider = multiVideoFullScreenPluginLayout.F;
        kotlin.jvm.internal.o.d(recordConfigProvider);
        VideoTransPara videoParam = recordConfigProvider.f146462n;
        kotlin.jvm.internal.o.f(videoParam, "videoParam");
        Size size = this.f335369i;
        Rect rect = this.f335370m;
        d2 d2Var = multiVideoFullScreenPluginLayout.f165782s1;
        com.tencent.mm.plugin.vlog.model.g0.a(pVar, outPath, videoParam, size, rect, false, !d2Var.f363081z, 16, null);
        float[] fArr = (float[]) this.f335372o.f292782d;
        com.tencent.mm.plugin.vlog.model.p pVar2 = this.f335367g;
        pVar2.b(this.f335371n, fArr, arrayList);
        n1 n1Var = multiVideoFullScreenPluginLayout.U;
        if (n1Var == null) {
            kotlin.jvm.internal.o.o("editMagicPlugin");
            throw null;
        }
        pVar2.c(n1Var.f363227r.f279045a);
        if (multiVideoFullScreenPluginLayout.f165798z1) {
            multiVideoFullScreenPluginLayout.f165770l1.z();
            pVar2.d(null);
            throw null;
        }
        c40 c40VarF = pVar2.f();
        c40VarF.f396138s = multiVideoFullScreenPluginLayout.D1;
        tb4.k0 multiPreviewPlugin = multiVideoFullScreenPluginLayout.getMultiPreviewPlugin();
        c40VarF.f396139t = !kotlin.jvm.internal.o.b(multiPreviewPlugin.C(), multiPreviewPlugin.f363165z);
        boolean z16 = this.f335373p;
        di5.q qVar = this.f335374q;
        if (z16) {
            if (d2Var.f363081z) {
                Rect rect2 = new Rect();
                com.tencent.mm.plugin.vlog.model.x.f(c40VarF.f396131i.f397057g, rect2);
                h1Var.t(rect2);
            }
            gk3.c cVarE = com.tencent.mm.plugin.vlog.model.x.e(c40VarF);
            ((gk3.f) cVarE).e();
            h1Var.p(cVarE);
            h1Var.l(c40VarF.f396131i.f397059i, new q(cVarE, qVar, c40VarF));
        } else {
            com.tencent.mm.plugin.vlog.model.n nVar = new com.tencent.mm.plugin.vlog.model.n();
            nVar.f165612b = false;
            RecordConfigProvider recordConfigProvider2 = multiVideoFullScreenPluginLayout.F;
            kotlin.jvm.internal.o.d(recordConfigProvider2);
            VideoTransPara videoParam2 = recordConfigProvider2.f146462n;
            kotlin.jvm.internal.o.f(videoParam2, "videoParam");
            nVar.h(true, videoParam2);
            com.tencent.mm.plugin.vlog.model.f0.a(nVar, c40VarF, false, new s(qVar), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
