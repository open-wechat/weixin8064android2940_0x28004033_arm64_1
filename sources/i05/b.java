package i05;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.privacy.CommonSelectChatRoomUI;
import com.tencent.mm.ui.contact.privacy.SelectPrivacyContactsFromRangeUI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import nt0.s1;
import nt0.w1;

/* loaded from: classes.dex */
public class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CommonSelectChatRoomUI f266013d;

    public b(CommonSelectChatRoomUI commonSelectChatRoomUI) {
        this.f266013d = commonSelectChatRoomUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws ClassNotFoundException {
        int i16 = CommonSelectChatRoomUI.F;
        CommonSelectChatRoomUI commonSelectChatRoomUI = this.f266013d;
        ArrayList arrayListO7 = commonSelectChatRoomUI.o7(false);
        commonSelectChatRoomUI.getClass();
        m2.j("MicroMsg.CommonSelectChatRoomUI", "sns post who can see scene,users=%s", arrayListO7.toString());
        ArrayList arrayListO72 = commonSelectChatRoomUI.o7(false);
        HashSet hashSet = new HashSet();
        if (!x8.L0(arrayListO72)) {
            for (int i17 = 0; i17 < arrayListO72.size(); i17++) {
                if (!x8.K0((String) arrayListO72.get(i17))) {
                    iw.i iVar = (iw.i) bv4.n0.c(iw.i.class);
                    String str = (String) arrayListO72.get(i17);
                    ((hw.a) iVar).getClass();
                    List listM = s1.m(str);
                    if (listM != null) {
                        hashSet.addAll(listM);
                    }
                }
            }
        }
        m2.j("MicroMsg.CommonSelectChatRoomUI", "handleSelect, tagList=%s.", hashSet.toString());
        String strS = w1.s();
        if (hashSet.contains(strS)) {
            hashSet.remove(strS);
        }
        Intent intent = new Intent(commonSelectChatRoomUI, (Class<?>) SelectPrivacyContactsFromRangeUI.class);
        intent.putExtra("list_type", 1);
        intent.putExtra("privacy_source_type", commonSelectChatRoomUI.E);
        intent.putExtra("privacy_menu_enter_type", 2);
        intent.putExtra("privacy_select_chatroom_or_lebal_count", arrayListO72.size());
        intent.putExtra("without_openim", true);
        intent.putExtra("need_show_all_selected", true);
        intent.putExtra("filter_type", "@all.contact.without.chatroom.without.openim");
        intent.putExtra("titile", commonSelectChatRoomUI.getResources().getString(R.string.hl7));
        intent.putExtra("list_type", 1);
        intent.putExtra("already_select_contact", (String[]) hashSet.toArray(new String[0]));
        commonSelectChatRoomUI.startActivityForResult(intent, 0);
        return true;
    }
}
