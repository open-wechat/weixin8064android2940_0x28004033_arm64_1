package b45;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ic;
import com.tencent.mm.ui.transmit.MMCreateChatroomUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class y0 extends ns4.d {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f12467l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MMCreateChatroomUI f12468m;

    public y0(MMCreateChatroomUI mMCreateChatroomUI, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f12468m = mMCreateChatroomUI;
        this.f12467l = aVar;
    }

    @Override // ns4.b
    public void a(int i16, int i17, String str, ns4.b bVar) {
        String string;
        boolean z16;
        ns4.d dVar = (ns4.d) bVar;
        MMCreateChatroomUI mMCreateChatroomUI = this.f12468m;
        mMCreateChatroomUI.f197578J = false;
        if (ic.a(mMCreateChatroomUI, i16, i17, str, 4)) {
            return;
        }
        String string2 = "";
        if (i16 == 0 && i17 == 0 && !x8.K0(this.f314064i)) {
            com.tencent.mm.roomsdk.model.factory.a aVar = this.f12467l;
            if (aVar.f181768a) {
                nt0.q1.c(this.f314064i, dVar.f314056a, mMCreateChatroomUI.getString(R.string.b06), false, "");
            }
            List list = dVar.f314060e;
            if (list != null && list.size() > 0) {
                LinkedList linkedList = new LinkedList();
                for (int i18 = 0; i18 < list.size(); i18++) {
                    linkedList.add((String) list.get(i18));
                }
                String str2 = "weixin://findfriend/verifycontact/" + this.f314064i + "/";
                if (aVar.f181768a) {
                    nt0.q1.c(this.f314064i, linkedList, mMCreateChatroomUI.getString(R.string.b07), true, str2);
                }
            }
            String str3 = this.f314064i;
            Intent intent = new Intent();
            if (mMCreateChatroomUI.E) {
                intent.putExtra("Chat_User", str3);
                oq4.l.u(mMCreateChatroomUI, ".ui.chatting.ChattingUI", intent, null);
            } else {
                intent.putExtra("Select_Contact", str3);
                intent.putExtra("Select_Conv_User", str3);
                intent.putExtra("Select_Contact", str3);
                intent.putExtra("need_delete_chatroom_when_cancel", true);
                mMCreateChatroomUI.setResult(-1, intent);
            }
            mMCreateChatroomUI.finish();
            return;
        }
        String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b08);
        if (i17 == -23) {
            string = mMCreateChatroomUI.getString(R.string.i5f);
            string2 = mMCreateChatroomUI.getString(R.string.i5e);
        } else {
            string = "";
        }
        List list2 = dVar.f314060e;
        List list3 = dVar.f314058c;
        if (list2 != null && list2.size() > 0 && (list2.size() == dVar.f314063h || (list3 != null && list3.size() > 0 && dVar.f314063h == list2.size() + list3.size()))) {
            LinkedList linkedList2 = new LinkedList();
            for (int i19 = 0; i19 < list2.size(); i19++) {
                linkedList2.add((String) list2.get(i19));
            }
            nh5.a.g(null, linkedList2.size() > 0);
            String string4 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.b08);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(linkedList2);
            arrayList.addAll(list3);
            tw4.e1.B(mMCreateChatroomUI, mMCreateChatroomUI.getString(R.string.fcr, x8.c1(mMCreateChatroomUI.p7(arrayList), string4)), mMCreateChatroomUI.getString(R.string.f48215gb0), mMCreateChatroomUI.getString(R.string.fcq), mMCreateChatroomUI.getString(R.string.fcp), true, new a1(mMCreateChatroomUI, linkedList2), null);
            return;
        }
        List list4 = dVar.f314058c;
        if (list4 != null && list4.size() > 0 && dVar.f314063h == list4.size()) {
            string = mMCreateChatroomUI.getString(R.string.f48215gb0);
            string2 = string2 + mMCreateChatroomUI.getString(R.string.fcg, x8.c1(mMCreateChatroomUI.p7(list4), string3));
        }
        List list5 = dVar.f314057b;
        if (list5 != null && list5.size() > 0) {
            Iterator it = list5.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (com.tencent.mm.storage.d3.d4((String) it.next())) {
                        string = mMCreateChatroomUI.getString(R.string.f48215gb0);
                        string2 = mMCreateChatroomUI.getString(R.string.f48216gb1);
                        z16 = true;
                        break;
                    }
                } else {
                    z16 = false;
                    break;
                }
            }
            if (!z16) {
                string = mMCreateChatroomUI.getString(R.string.f48215gb0);
                string2 = string2 + mMCreateChatroomUI.getString(R.string.fcj, x8.c1(mMCreateChatroomUI.p7(list5), string3));
            }
        }
        if (string == null || string.length() <= 0) {
            co.a.makeText(mMCreateChatroomUI, mMCreateChatroomUI.getString(R.string.f47981fc1, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
        } else {
            tw4.e1.r(mMCreateChatroomUI, string2, string);
        }
    }
}
