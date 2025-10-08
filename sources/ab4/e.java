package ab4;

import com.tencent.mm.autogen.mmdata.rpt.EffectRenderReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import o65.x;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ f f2172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(1);
        this.f2172d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x it = (x) obj;
        o.g(it, "it");
        String str = this.f2172d.f2173d;
        StringBuilder sb6 = new StringBuilder("report : ");
        sb6.append(it.f316976a);
        sb6.append(", ");
        sb6.append(it.f316977b);
        sb6.append(", ");
        sb6.append(it.f316979d);
        sb6.append(", ");
        int i16 = it.f316982g;
        sb6.append(i16 <= 0 ? 0L : it.f316981f / i16);
        m2.j(str, sb6.toString(), null);
        EffectRenderReportStruct effectRenderReportStruct = new EffectRenderReportStruct();
        effectRenderReportStruct.f53211d = it.f316977b;
        effectRenderReportStruct.f53212e = it.f316976a;
        effectRenderReportStruct.f53213f = it.f316979d;
        int i17 = it.f316982g;
        effectRenderReportStruct.f53214g = i17 > 0 ? it.f316981f / i17 : 0L;
        effectRenderReportStruct.f53215h = it.f316983h ? 1 : 0;
        effectRenderReportStruct.f53216i = it.f316984i ? 1 : 0;
        effectRenderReportStruct.f53217j = it.f316985j ? 1 : 0;
        effectRenderReportStruct.k();
        return f0.f319900a;
    }
}
