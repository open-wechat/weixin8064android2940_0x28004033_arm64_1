package i05;

import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.privacy.SnsTagDetailUI;

/* loaded from: classes7.dex */
public class t0 extends y {

    /* renamed from: s */
    public final /* synthetic */ SnsTagDetailUI f266058s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(SnsTagDetailUI snsTagDetailUI, k4 k4Var) {
        super(snsTagDetailUI, k4Var);
        this.f266058s = snsTagDetailUI;
    }

    @Override // i05.y
    public String v() {
        long j16 = this.f266058s.H;
        if (j16 == 4) {
            return "@sns.black.android";
        }
        if (j16 == 5) {
            return "@sns.unlike.android";
        }
        return null;
    }
}
