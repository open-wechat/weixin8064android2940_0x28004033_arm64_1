package p05;

import android.content.Intent;
import android.view.MenuItem;
import bu0.x2;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.bizchat.BizChatFavUI;
import com.tencent.mm.ui.conversation.presenter.BaseBizConversationUI;
import cu0.a0;
import cu0.d0;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;
import tw4.t4;

/* loaded from: classes7.dex */
public class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f323609d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f323610e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f323611f;

    public k(n nVar, boolean z16, String str) {
        this.f323611f = nVar;
        this.f323609d = z16;
        this.f323610e = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        a0 a0Var;
        int itemId = menuItem.getItemId();
        n nVar = this.f323611f;
        if (itemId == 1) {
            boolean zA = nVar.a();
            MMFragmentActivity mMFragmentActivity = nVar.f323614d;
            if (zA) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", nVar.f323620m.field_addMemberUrl);
                m2.j("EnterpriseConversationDropMenuPresenter", "KRawUrl :%s", nVar.f323620m.field_addMemberUrl);
                intent.putExtra("useJs", true);
                intent.addFlags(67108864);
                if (mMFragmentActivity instanceof MMActivity) {
                    ((MMActivity) mMFragmentActivity).mmSetOnActivityResultCallback(nVar);
                } else if (mMFragmentActivity instanceof BaseBizConversationUI) {
                    ((BaseBizConversationUI) mMFragmentActivity).f195093f = nVar;
                }
                oq4.l.n(mMFragmentActivity, "webview", ".ui.tools.WebViewUI", intent, 1);
                return;
            }
            co.a.makeText(mMFragmentActivity, nVar.b(R.string.f46748ao1), 0).show();
            d0 d0VarBa = x2.Ba();
            String str = nVar.f323619i;
            String strG0 = d0VarBa.G0(str);
            a0 a0VarX0 = x2.Ba().x0(strG0);
            nVar.f323620m = a0VarX0;
            Object[] objArr = new Object[3];
            objArr[0] = str;
            objArr[1] = strG0;
            objArr[2] = Boolean.valueOf(a0VarX0 == null);
            m2.j("EnterpriseConversationDropMenuPresenter", "updateBizChatMyUserInfo: %s:%s,myBizChatUserInfo is null:%s", objArr);
            if (x8.K0(strG0) || (a0Var = nVar.f323620m) == null || a0Var.D0() || x8.K0(nVar.f323620m.field_addMemberUrl)) {
                x2.ma().h(str, nVar);
                nVar.f323616f = e1.P(nVar.f323614d, nVar.b(R.string.f46545yv), nVar.b(R.string.f46576zq), true, true, new l(nVar));
                return;
            }
            return;
        }
        if (itemId == 2) {
            if (!this.f323609d) {
                nVar.f323621n.a(nVar.f323617g);
                nVar.f323621n.b(nVar.f323614d);
                return;
            }
            Intent intent2 = new Intent();
            String str2 = this.f323610e;
            intent2.putExtra("rawUrl", str2);
            m2.j("EnterpriseConversationDropMenuPresenter", "KRawUrl :%s", str2);
            intent2.putExtra("useJs", true);
            intent2.addFlags(67108864);
            oq4.l.n(nVar.f323614d, "webview", ".ui.tools.WebViewUI", intent2, 0);
            return;
        }
        if (itemId == 3) {
            Intent intent3 = new Intent();
            intent3.putExtra("Contact_User", nVar.f323617g);
            oq4.l.j(nVar.f323614d, Scopes.PROFILE, ".ui.ContactInfoUI", intent3, null);
            return;
        }
        if (itemId != 4) {
            return;
        }
        if (x8.K0(nVar.f323619i)) {
            m2.e("EnterpriseConversationDropMenuPresenter", "brandUserName null", null);
            return;
        }
        Intent intent4 = new Intent(nVar.f323614d, (Class<?>) BizChatFavUI.class);
        intent4.putExtra("Contact_User", nVar.f323619i);
        intent4.addFlags(67108864);
        MMFragmentActivity mMFragmentActivity2 = nVar.f323614d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent4);
        Collections.reverse(arrayList);
        ie0.a.d(mMFragmentActivity2, arrayList.toArray(), "com/tencent/mm/ui/conversation/presenter/EnterpriseConversationDropMenuPresenter$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMFragmentActivity2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMFragmentActivity2, "com/tencent/mm/ui/conversation/presenter/EnterpriseConversationDropMenuPresenter$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
