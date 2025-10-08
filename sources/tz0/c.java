package tz0;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.import_old_account_contactsStruct;
import gr.k;
import java.util.ArrayList;
import java.util.LinkedList;
import nt0.w1;

/* loaded from: classes7.dex */
public class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f368255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f368256e;

    public c(d dVar, e eVar) {
        this.f368256e = dVar;
        this.f368255d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/widget/RecoverFriendSortView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        import_old_account_contactsStruct import_old_account_contactsstruct = new import_old_account_contactsStruct();
        import_old_account_contactsstruct.f60210d = 4;
        import_old_account_contactsstruct.f60212f = import_old_account_contactsstruct.b("newaccountusername", w1.c(), true);
        d dVar = this.f368256e;
        import_old_account_contactsstruct.f60211e = import_old_account_contactsstruct.b("oldaccountusername", dVar.f368257a.f68942s, true);
        e eVar = this.f368255d;
        import_old_account_contactsstruct.f60213g = import_old_account_contactsstruct.b("friendusername", eVar.f368264g.f351052a.field_encryptUsername, true);
        import_old_account_contactsstruct.k();
        k kVar = (k) n0.c(k.class);
        Context context = dVar.f368257a.getContext();
        a aVar = new a(this);
        ((fr.a) kVar).getClass();
        xp4.a aVar2 = new xp4.a(context, aVar);
        aVar2.m(eVar.f368264g.f351052a.field_ticket);
        LinkedList linkedList = new LinkedList();
        linkedList.add(17);
        aVar2.f425863e = new b(this);
        aVar2.b(eVar.f368264g.f351052a.field_encryptUsername, linkedList, false, "");
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/widget/RecoverFriendSortView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
