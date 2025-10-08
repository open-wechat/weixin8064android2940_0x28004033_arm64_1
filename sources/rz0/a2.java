package rz0;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.mmdata.rpt.import_old_account_contactsStruct;
import com.tencent.mm.plugin.account.friend.model.RecoverFriendPresenter;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import r53.i3;

/* loaded from: classes7.dex */
public class a2 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecoverFriendPresenter f350875d;

    public a2(RecoverFriendPresenter recoverFriendPresenter) {
        this.f350875d = recoverFriendPresenter;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/model/RecoverFriendPresenter$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        RecoverFriendPresenter recoverFriendPresenter = this.f350875d;
        w0 w0Var = ((x1) ((vw4.n) recoverFriendPresenter.f68880i.get(i16)).f387048b).f351052a;
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(w0Var.field_encryptUsername, true);
        Intent intent = new Intent();
        intent.putExtra("Contact_ShowUserName", false);
        intent.putExtra("Contact_ShowFMessageList", true);
        intent.putExtra("AntispamTicket", w0Var.field_ticket);
        intent.putExtra("User_From_Fmessage", true);
        intent.putExtra("Contact_ShowFMessageList", true);
        intent.putExtra("Contact_Nick", w0Var.field_nickname);
        intent.putExtra("Contact_Scene", 17);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 7);
        if (((int) d3VarN.f61774x2) <= 0 || !d3VarN.u2()) {
            intent.putExtra("Contact_User", w0Var.field_encryptUsername);
        } else {
            intent.putExtra("Contact_User", d3VarN.h1());
            intent.putExtra("force_get_contact", true);
        }
        oq4.l.j(recoverFriendPresenter.f68875d, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        import_old_account_contactsStruct import_old_account_contactsstruct = new import_old_account_contactsStruct();
        import_old_account_contactsstruct.f60210d = 5;
        import_old_account_contactsstruct.f60212f = import_old_account_contactsstruct.b("newaccountusername", nt0.w1.c(), true);
        import_old_account_contactsstruct.f60211e = import_old_account_contactsstruct.b("oldaccountusername", recoverFriendPresenter.f68878g, true);
        import_old_account_contactsstruct.f60213g = import_old_account_contactsstruct.b("friendusername", w0Var.field_encryptUsername, true);
        import_old_account_contactsstruct.k();
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/model/RecoverFriendPresenter$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
