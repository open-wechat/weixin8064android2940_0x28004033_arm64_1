package vi3;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.model.ImproveRecordMaasFilterItem;

/* loaded from: classes3.dex */
public final class e4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m4 f382531d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(m4 m4Var) {
        super(2);
        this.f382531d = m4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        ImproveRecordMaasFilterItem item = (ImproveRecordMaasFilterItem) obj2;
        kotlin.jvm.internal.o.g(item, "item");
        m4 m4Var = this.f382531d;
        int i16 = m4Var.f382636q;
        int i17 = item.f146489e;
        if (i17 != i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuFilterPlugin", "select type >> " + i17, null);
            zi3.h hVar = zi3.h.f445070e;
            boolean z16 = i17 != 0;
            li3.a aVar = m4Var.f382626d;
            Bundle bundle = new Bundle();
            bundle.putParcelable("PARAM_1_PARCELABLE", item);
            li3.a.J3(aVar, 5, z16, bundle, false, false, 24, null);
            m4Var.f382636q = i17;
        }
        return oh5.f0.f319900a;
    }
}
