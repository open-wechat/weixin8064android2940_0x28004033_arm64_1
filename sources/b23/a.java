package b23;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsLuckyMoneyIDKeyReportEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import tw4.e1;
import w95.b0;

/* loaded from: classes10.dex */
public class a extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f11292c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f11292c = bVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        this.f390011b.d(new c23.a(1, (String) objArr[0], ""), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof c23.a)) {
            return false;
        }
        m2.j("MicroMsg.ProcessManager", "OpenSnsPayProcess onSceneEnd, errType:" + i16 + " errCode:" + i17 + " errMsg:" + str, null);
        MMActivity mMActivity = this.f390010a;
        b bVar = this.f11292c;
        if (i16 == 0 && i17 == 0) {
            e1.S(mMActivity, mMActivity.getString(R.string.gml));
            bVar.getClass();
            SnsLuckyMoneyIDKeyReportEvent snsLuckyMoneyIDKeyReportEvent = new SnsLuckyMoneyIDKeyReportEvent();
            snsLuckyMoneyIDKeyReportEvent.f52164g.f212752a = 121;
            snsLuckyMoneyIDKeyReportEvent.e();
            bVar.f200444c.putBoolean("is_open_sns_pay", true);
            bVar.f(mMActivity, bVar.f200444c);
        } else {
            e1.S(mMActivity, mMActivity.getString(R.string.gmk));
            bVar.getClass();
            SnsLuckyMoneyIDKeyReportEvent snsLuckyMoneyIDKeyReportEvent2 = new SnsLuckyMoneyIDKeyReportEvent();
            snsLuckyMoneyIDKeyReportEvent2.f52164g.f212752a = 122;
            snsLuckyMoneyIDKeyReportEvent2.e();
            bVar.f(mMActivity, null);
        }
        return true;
    }
}
