package ec2;

import com.tencent.mm.plugin.finder.live.plugin.fy;
import oh5.f0;
import y62.ge;
import zd2.v0;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ q f220427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar) {
        super(2);
        this.f220427d = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        fy fyVar = (fy) this.f220427d.f220429a;
        fyVar.getClass();
        if (((v0) fyVar.P0(v0.class)).D1 || ((v0) fyVar.P0(v0.class)).Q) {
            fyVar.w1(0);
        } else {
            ge geVar = (ge) fyVar.T0(ge.class);
            if (geVar != null) {
                geVar.N3(iIntValue, iIntValue2);
            }
        }
        return f0.f319900a;
    }
}
