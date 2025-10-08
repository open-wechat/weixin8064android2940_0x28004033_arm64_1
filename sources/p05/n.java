package p05;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import bu0.d2;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.conversation.presenter.BaseBizConversationUI;
import com.tencent.mm.ui.tools.q5;
import com.tencent.mm.ui.v9;
import com.tencent.mm.ui.widget.dialog.r3;
import cu0.a0;
import cu0.g0;
import wq4.j60;
import wq4.zi;

/* loaded from: classes7.dex */
public class n implements MenuItem.OnMenuItemClickListener, v9, d2 {

    /* renamed from: d */
    public final MMFragmentActivity f323614d;

    /* renamed from: e */
    public q5 f323615e;

    /* renamed from: f */
    public r3 f323616f;

    /* renamed from: g */
    public final String f323617g;

    /* renamed from: h */
    public final bu0.m f323618h;

    /* renamed from: i */
    public final String f323619i;

    /* renamed from: m */
    public a0 f323620m;

    /* renamed from: n */
    public final fu0.c f323621n = new fu0.c();

    public n(MMFragmentActivity mMFragmentActivity, String str) {
        this.f323614d = mMFragmentActivity;
        this.f323617g = str;
        bu0.m mVarX0 = x2.Ia().x0(str);
        this.f323618h = mVarX0;
        if (mVarX0 == null) {
            m2.s("EnterpriseConversationDropMenuPresenter", "init fatherAttr is null, username=%s", str);
        }
        this.f323619i = x2.Ka().m1(str);
    }

    @Override // bu0.d2
    public void I1(int i16, n1 n1Var) {
        r3 r3Var = this.f323616f;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f323616f = null;
        }
        if (n1Var.getType() == 1355) {
            j60 j60VarK = ((g0) n1Var).K();
            if (j60VarK.f402114e == null) {
                m2.j("EnterpriseConversationDropMenuPresenter", "onBizChatSceneEnd full_chat is null", null);
                co.a.makeText(a3.f181960a, b(R.string.i48), 0).show();
                return;
            }
            cu0.h hVarO0 = x2.ya().O0(j60VarK.f402114e.f402720d.f402388d);
            if (hVarO0 == null) {
                co.a.makeText(a3.f181960a, b(R.string.i48), 0).show();
            } else {
                c(hVarO0.field_bizChatLocalId);
            }
        }
    }

    public final boolean a() {
        a0 a0VarX0 = x2.Ba().x0(x2.Ba().G0(this.f323619i));
        this.f323620m = a0VarX0;
        return (a0VarX0 == null || x8.K0(a0VarX0.field_addMemberUrl)) ? false : true;
    }

    public final String b(int i16) {
        return this.f323614d.getString(i16);
    }

    public final void c(long j16) {
        MMFragmentActivity mMFragmentActivity = this.f323614d;
        if (mMFragmentActivity instanceof BaseBizConversationUI) {
            Bundle bundle = new Bundle();
            bundle.putLong("key_biz_chat_id", j16);
            bundle.putBoolean("finish_direct", false);
            bundle.putBoolean("key_need_send_video", false);
            bundle.putBoolean("key_is_biz_chat", true);
            ((BaseBizConversationUI) mMFragmentActivity).startChatting(this.f323619i, bundle, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0072  */
    @Override // com.tencent.mm.ui.qc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mmOnActivityResult(int r7, int r8, android.content.Intent r9) {
        /*
            r6 = this;
            r0 = -1
            if (r8 != r0) goto L85
            if (r9 != 0) goto L7
            goto L85
        L7:
            r8 = 1
            if (r7 == r8) goto Lb
            return
        Lb:
            java.lang.String r7 = "result_data"
            android.os.Bundle r7 = r9.getBundleExtra(r7)
            r9 = 0
            if (r7 == 0) goto L72
            java.lang.String r0 = "EnterpriseConversationDropMenuPresenter"
            java.lang.String r1 = "bundle != null"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            java.lang.String r0 = "enterprise_members"
            java.lang.String r7 = r7.getString(r0)
            wq4.jw2 r0 = new wq4.jw2
            r0.<init>()
            cu0.h r1 = new cu0.h
            r1.<init>()
            cu0.a0 r3 = r6.f323620m
            if (r3 == 0) goto L33
            java.lang.String r3 = r3.field_addMemberUrl
            goto L34
        L33:
            r3 = r2
        L34:
            r1.field_addMemberUrl = r3
            java.lang.String r3 = r6.f323619i
            r1.field_brandUserName = r3
            boolean r7 = cu0.r.a(r1, r7, r2, r0)
            if (r7 == 0) goto L72
            long r1 = r1.field_bizChatLocalId
            r4 = -1
            int r7 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r7 == 0) goto L4c
            r6.c(r1)
            goto L73
        L4c:
            cu0.y r7 = bu0.x2.ma()
            cu0.g0 r7 = r7.e(r3, r0, r6)
            com.tencent.mm.ui.MMFragmentActivity r0 = r6.f323614d
            r1 = 2131756318(0x7f10051e, float:1.914354E38)
            java.lang.String r1 = r6.b(r1)
            r2 = 2131756357(0x7f100545, float:1.914362E38)
            java.lang.String r2 = r6.b(r2)
            r3 = 1
            r4 = 1
            p05.m r5 = new p05.m
            r5.<init>(r6, r7)
            com.tencent.mm.ui.widget.dialog.r3 r7 = tw4.e1.P(r0, r1, r2, r3, r4, r5)
            r6.f323616f = r7
            goto L73
        L72:
            r8 = r9
        L73:
            if (r8 != 0) goto L85
            r7 = 2131774533(0x7f104c45, float:1.9180485E38)
            java.lang.String r7 = r6.b(r7)
            com.tencent.mm.ui.MMFragmentActivity r8 = r6.f323614d
            android.widget.Toast r7 = co.a.makeText(r8, r7, r9)
            r7.show()
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p05.n.mmOnActivityResult(int, int, android.content.Intent):void");
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws Resources.NotFoundException {
        String str;
        String str2 = this.f323617g;
        try {
            bu0.m mVarX0 = x2.Ia().x0(str2);
            zi ziVar = new zi();
            ziVar.parseFrom(mVarX0.field_raw_attrs);
            str = ziVar.f416032g;
        } catch (Throwable unused) {
            str = "";
        }
        boolean z16 = !x8.K0(str);
        if (!z16) {
            this.f323621n.a(str2);
        }
        q5 q5Var = this.f323615e;
        if (q5Var != null) {
            q5Var.a();
            this.f323615e = null;
        }
        q5 q5Var2 = new q5(this.f323614d);
        this.f323615e = q5Var2;
        q5Var2.f197367u = new j(this);
        q5Var2.f197368v = new k(this, z16, str);
        q5Var2.d();
        return false;
    }
}
