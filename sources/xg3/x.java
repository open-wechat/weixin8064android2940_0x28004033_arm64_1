package xg3;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class x implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ z f423537d;

    public x(z zVar) {
        this.f423537d = zVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        z zVar = this.f423537d;
        LinkedList linkedListB = zVar.f423556b.b();
        if (linkedListB == null) {
            linkedListB = new LinkedList();
        }
        ArrayList<Bundle> parcelableArrayList = bundle.getParcelableArrayList("sync_add_list");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            for (Bundle bundle2 : parcelableArrayList) {
                u uVar = new u();
                uVar.f423518e = bundle2.getString(oa.b.ITEM_NAME);
                String string = bundle2.getString("item_addr");
                uVar.f423519f = string;
                if (!x8.K0(string)) {
                    uVar.f423517d = uVar.f423519f.hashCode();
                }
                uVar.f423521h = yy0.k.a(uVar.f423518e);
                e1 e1Var = new e1(uVar);
                if (!linkedListB.contains(e1Var)) {
                    linkedListB.add(e1Var);
                    m2.j("MicroMsg.Plugin.MailAddrMgr", "add contact (%s,%s)", uVar.f423519f, uVar.f423518e);
                }
            }
        }
        ArrayList<Bundle> parcelableArrayList2 = bundle.getParcelableArrayList("sync_update_list");
        if (parcelableArrayList2 != null && !parcelableArrayList2.isEmpty()) {
            for (Bundle bundle3 : parcelableArrayList2) {
                u uVar2 = new u();
                uVar2.f423518e = bundle3.getString(oa.b.ITEM_NAME);
                String string2 = bundle3.getString("item_addr");
                uVar2.f423519f = string2;
                if (!x8.K0(string2)) {
                    uVar2.f423517d = uVar2.f423519f.hashCode();
                }
                uVar2.f423521h = yy0.k.a(uVar2.f423518e);
                e1 e1Var2 = new e1(uVar2);
                int iIndexOf = linkedListB.indexOf(e1Var2);
                if (iIndexOf != -1) {
                    linkedListB.set(iIndexOf, e1Var2);
                    m2.j("MicroMsg.Plugin.MailAddrMgr", "update contact (%s,%s)", uVar2.f423519f, uVar2.f423518e);
                }
            }
        }
        ArrayList<Bundle> parcelableArrayList3 = bundle.getParcelableArrayList("sync_delete_list");
        if (parcelableArrayList3 != null && !parcelableArrayList3.isEmpty()) {
            for (Bundle bundle4 : parcelableArrayList3) {
                u uVar3 = new u();
                uVar3.f423518e = bundle4.getString(oa.b.ITEM_NAME);
                String string3 = bundle4.getString("item_addr");
                uVar3.f423519f = string3;
                if (!x8.K0(string3)) {
                    uVar3.f423517d = uVar3.f423519f.hashCode();
                }
                uVar3.f423521h = yy0.k.a(uVar3.f423518e);
                linkedListB.remove(new e1(uVar3));
                m2.j("MicroMsg.Plugin.MailAddrMgr", "delete contact (%s,%s)", uVar3.f423519f, uVar3.f423518e);
            }
        }
        zVar.f423556b.c(linkedListB);
        rg0.j1.u().d().x(y2.USERINFO_XMAIL_SYNC_CONTACT_KEY_LONG_SYNC, Long.valueOf(bundle.getLong("last_sync_key")));
        zVar.f423560f = zVar.f423559e;
        x3.h(new w(this));
    }
}
