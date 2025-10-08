package cv;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import com.tencent.pigeon.biz.BizShareInfo;

/* loaded from: classes7.dex */
public final class r1 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizShareInfo f206312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f206313e;

    public r1(BizShareInfo bizShareInfo, MMActivity mMActivity) {
        this.f206312d = bizShareInfo;
        this.f206313e = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        e2 e2Var;
        BizShareInfo bizShareInfo;
        WXMediaMessage wXMediaMessageA;
        if (e2.f206206b == i16 && i17 == -1 && (wXMediaMessageA = e2.a((e2Var = e2.f206205a), (bizShareInfo = this.f206312d))) != null && i17 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("Select_Conv_User") : null;
            if (stringExtra == null || stringExtra.length() == 0) {
                return;
            }
            e2.b(e2Var, wXMediaMessageA, stringExtra, bizShareInfo, intent.getStringExtra("custom_send_text"));
            MMActivity mMActivity = this.f206313e;
            tw4.e1.S(mMActivity, js4.m.a(mMActivity).getString(R.string.f46532yi));
        }
    }
}
