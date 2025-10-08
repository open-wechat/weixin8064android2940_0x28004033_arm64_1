package qp3;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.qrcode.ShareToQQUI;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;
import vz0.j0;

/* loaded from: classes7.dex */
public class k extends j0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareToQQUI f338788d;

    public k(ShareToQQUI shareToQQUI) {
        this.f338788d = shareToQQUI;
    }

    @Override // vz0.j0, vz0.h0
    public void a(int i16, String str) {
        super.a(i16, str);
        if (i16 == 3) {
            int i17 = ShareToQQUI.f150726m;
            ShareToQQUI shareToQQUI = this.f338788d;
            shareToQQUI.getClass();
            m2.e("MicroMsg.ShareToQQUI", "dealWithRefreshTokenFail", null);
            if (shareToQQUI.f150731i) {
                return;
            }
            String string = shareToQQUI.getContext().getString(R.string.f46545yv);
            e1.t(shareToQQUI.getContext(), shareToQQUI.getContext().getString(R.string.c8h), string, new l(shareToQQUI), null);
        }
    }

    @Override // vz0.j0, vz0.h0
    public void b(Bundle bundle) {
        super.b(bundle);
    }
}
