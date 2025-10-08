package v35;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.k9;

/* loaded from: classes7.dex */
public final class m implements k9 {

    /* renamed from: d */
    public final /* synthetic */ p f378090d;

    public m(p pVar) {
        this.f378090d = pVar;
    }

    @Override // com.tencent.mm.ui.k9
    public final void n(String str) {
        p pVar = this.f378090d;
        String strV = pVar.f186947d.v();
        if (kotlin.jvm.internal.o.b(strV, str)) {
            m2.j("LiveTipsBarProcessor", "liveTipsBarStorage notify, hostRoomId:%s", strV);
            pVar.k0();
        }
    }
}
