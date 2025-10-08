package sz1;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.facedetectaction.ui.FaceAgreementUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f359819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f359820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n1 f359821f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f359822g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FaceAgreementUI f359823h;

    public v(FaceAgreementUI faceAgreementUI, int i16, int i17, n1 n1Var, String str) {
        this.f359823h = faceAgreementUI;
        this.f359819d = i16;
        this.f359820e = i17;
        this.f359821f = n1Var;
        this.f359822g = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f359820e;
        FaceAgreementUI faceAgreementUI = this.f359823h;
        int i17 = this.f359819d;
        if (i17 != 0 || i16 != 0) {
            g0.INSTANCE.idkeyStat(917L, 72L, 1L, false);
            faceAgreementUI.f94669s = false;
            m2.e("MicroMsg.FaceAgreementUIError", "[cgi-ret]net ret error, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i16), this.f359822g);
            FaceAgreementUI.K6(faceAgreementUI);
            Intent intent = new Intent();
            intent.putExtra("err_msg", "fail");
            intent.putExtra("err_code", 90110);
            lq2.c.h(90110);
            faceAgreementUI.setResult(1, intent);
            faceAgreementUI.finish();
            return;
        }
        FaceAgreementUI.K6(faceAgreementUI);
        n1 n1Var = this.f359821f;
        int i18 = ((qz1.d) n1Var).f341186e.f403797f;
        String str = ((qz1.d) n1Var).f341186e.f403798g;
        faceAgreementUI.f94663m = ((qz1.d) n1Var).f341186e.f403799h;
        faceAgreementUI.f94664n = ((qz1.d) n1Var).f341186e.f403800i;
        faceAgreementUI.f94665o = ((qz1.d) n1Var).f341186e.f403801m;
        m2.j("MicroMsg.FaceAgreementUI", "[cgi-ret]contractRet:%s  tip:%s url:%s contractTitle:%s contractDesc:%s", Integer.valueOf(i18), str, faceAgreementUI.f94663m, faceAgreementUI.f94664n, faceAgreementUI.f94665o);
        if (i18 == 1) {
            faceAgreementUI.f94669s = false;
            faceAgreementUI.f94659f.setEnabled(true);
        } else if (TextUtils.isEmpty(faceAgreementUI.f94663m)) {
            faceAgreementUI.f94669s = false;
            faceAgreementUI.f94660g.setVisibility(4);
            faceAgreementUI.f94659f.setEnabled(true);
        } else {
            faceAgreementUI.f94669s = true;
            rz1.u.B.f351130z = true;
        }
        if (faceAgreementUI.f94669s) {
            g0.INSTANCE.idkeyStat(917L, 62L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(917L, 61L, 1L, false);
        }
        faceAgreementUI.f94661h.setText(str);
    }
}
