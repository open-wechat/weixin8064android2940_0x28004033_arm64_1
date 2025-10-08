package rp3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class q implements o4 {

    /* renamed from: d */
    public final /* synthetic */ y f347709d;

    public q(y yVar, i1 i1Var) {
        this.f347709d = yVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        kotlin.jvm.internal.o.d(g4Var);
        y yVar = this.f347709d;
        yVar.getClass();
        a[] aVarArr = a.f347691d;
        MMActivity mMActivity = yVar.f347718a;
        g4Var.h(0, mMActivity.getString(R.string.hqb), R.raw.icons_filled_share, mMActivity.getResources().getColor(R.color.m));
        g4Var.h(1, mMActivity.getString(R.string.hqe), R.raw.bottomsheet_icon_moment, 0);
        g4Var.h(2, mMActivity.getString(R.string.hpt), R.raw.bottomsheet_icon_fav, 0);
        try {
        } catch (Exception e16) {
            m2.e("MicroMsg.ColorfulSelfQRCodeDialogHelper", "exception has occurred in isQQSupportShare(), e : %s.", e16.getMessage());
        }
        boolean z16 = zc1.b.a(mMActivity, "com.tencent.mobileqq") != null;
        if (z16) {
            a[] aVarArr2 = a.f347691d;
            g4Var.h(3, mMActivity.getString(R.string.hqc), R.raw.bottomsheet_icon_qq, 0);
            g4Var.h(4, mMActivity.getString(R.string.hqd), R.raw.bottomsheet_icon_qzone, 0);
        }
    }
}
