package qb4;

import android.text.TextUtils;
import com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditResultStruct;
import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335407d;

    /* renamed from: e */
    public final /* synthetic */ long f335408e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, long j16) {
        super(0);
        this.f335407d = multiVideoFullScreenPluginLayout;
        this.f335408e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335407d;
        long j16 = multiVideoFullScreenPluginLayout.A1 ? 1L : 4L;
        mb4.i iVar = new mb4.i();
        ArrayList arrayListE = multiVideoFullScreenPluginLayout.f165779r.E();
        com.tencent.mm.plugin.vlog.model.h1 h1Var = multiVideoFullScreenPluginLayout.H.f165671t;
        MultiMediaEditResultStruct multiMediaEditResultStruct = iVar.f303795a;
        multiMediaEditResultStruct.f56416d = multiMediaEditResultStruct.b("EditId", multiVideoFullScreenPluginLayout.D1, true);
        iVar.f303795a.f56426n = w4.d(multiVideoFullScreenPluginLayout.getContext());
        iVar.f303795a.f56423k = j16;
        iVar.c(arrayListE);
        iVar.b(h1Var);
        MultiMediaEditResultStruct multiMediaEditResultStruct2 = iVar.f303795a;
        k kVar = multiVideoFullScreenPluginLayout.f165789w;
        if (kVar == null) {
            kotlin.jvm.internal.o.o("addMusicPlugin");
            throw null;
        }
        multiMediaEditResultStruct2.f56421i = kVar.f335321r == null ? 0L : 1L;
        bc4.a aVar = multiVideoFullScreenPluginLayout.getMultiPreviewPlugin().f363156q;
        MultiMediaEditResultStruct multiMediaEditResultStruct3 = iVar.f303795a;
        multiMediaEditResultStruct3.f56427o = multiMediaEditResultStruct3.b("SeekTimeStr", ph5.n0.e0(aVar.f14176a, "#", null, null, 0, null, null, 62, null), true);
        MultiMediaEditResultStruct multiMediaEditResultStruct4 = iVar.f303795a;
        multiMediaEditResultStruct4.f56428p = multiMediaEditResultStruct4.b("UpdateCompositionTimeStr", ph5.n0.e0(aVar.f14177b, "#", null, null, 0, null, null, 62, null), true);
        StringBuilder sb6 = new StringBuilder();
        if (!TextUtils.isEmpty(iVar.f303795a.f56427o)) {
            Iterator it = h1Var.f165526c.iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.vlog.model.i1 i1Var = (com.tencent.mm.plugin.vlog.model.i1) it.next();
                if (i1Var.f165546b == 2) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(vc4.c.f380935a.b(i1Var.f165545a));
                    sb7.append('#');
                    sb6.append(sb7.toString());
                }
            }
        }
        MultiMediaEditResultStruct multiMediaEditResultStruct5 = iVar.f303795a;
        multiMediaEditResultStruct5.f56429q = multiMediaEditResultStruct5.b("VideoGOPStr", sb6.toString(), true);
        MultiMediaEditResultStruct multiMediaEditResultStruct6 = iVar.f303795a;
        multiMediaEditResultStruct6.f56422j = this.f335408e;
        multiVideoFullScreenPluginLayout.y(multiMediaEditResultStruct6);
        iVar.a();
        return oh5.f0.f319900a;
    }
}
