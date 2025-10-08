package p05;

import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.gk;
import tw4.g4;
import tw4.o4;
import wq4.zi;

/* loaded from: classes7.dex */
public class j implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f323608d;

    public j(n nVar) {
        this.f323608d = nVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        String str;
        n nVar = this.f323608d;
        bu0.m mVar = nVar.f323618h;
        String str2 = nVar.f323617g;
        boolean z16 = false;
        boolean z17 = true;
        if (!(mVar != null && mVar.field_hide_create_chat) && nVar.a()) {
            z16 = true;
        }
        if (z16) {
            g4Var.b(1, R.string.f46747ao0, R.raw.actionbar_create_biz_chat_icon);
        }
        try {
            z17 = x2.Ia().x0(str2).field_hide_colleage_invite;
        } catch (Throwable unused) {
        }
        if (!z17) {
            try {
                bu0.m mVarX0 = x2.Ia().x0(str2);
                zi ziVar = new zi();
                ziVar.parseFrom(mVarX0.field_raw_attrs);
                str = ziVar.f416031f;
            } catch (Throwable unused2) {
                str = "";
            }
            if (x8.K0(str)) {
                g4Var.b(2, R.string.anz, R.raw.ofm_add_icon);
            } else {
                g4Var.g(2, str, R.raw.ofm_add_icon);
            }
        }
        MMFragmentActivity mMFragmentActivity = nVar.f323614d;
        if (z16) {
            g4Var.m(4, mMFragmentActivity.getResources().getString(R.string.any), gk.e(mMFragmentActivity, R.raw.actionbar_facefriend_icon, -1));
        }
        g4Var.m(3, mMFragmentActivity.getResources().getString(R.string.f45791cm), gk.e(mMFragmentActivity, R.raw.actionbar_setting_white_icon, -1));
    }
}
