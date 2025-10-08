package oz2;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import com.tencent.mm.ui.contact.privacy.SelectPrivacyContactsFromRangeUI;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes.dex */
public class s1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelManagerUI f323433d;

    public s1(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323433d = contactLabelManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws ClassNotFoundException {
        int i16 = ContactLabelManagerUI.Y;
        ContactLabelManagerUI contactLabelManagerUI = this.f323433d;
        contactLabelManagerUI.getClass();
        HashSet hashSet = new HashSet();
        for (int i17 = 0; i17 < contactLabelManagerUI.B.f368291f.size(); i17++) {
            ArrayList arrayListO2 = kz2.r.aa().o2((String) contactLabelManagerUI.B.f368291f.get(i17));
            if (arrayListO2 != null && arrayListO2.size() > 0) {
                hashSet.addAll(arrayListO2);
            }
        }
        String strS = nt0.w1.s();
        if (hashSet.contains(strS)) {
            hashSet.remove(strS);
        }
        Intent intent = new Intent(contactLabelManagerUI, (Class<?>) SelectPrivacyContactsFromRangeUI.class);
        intent.putExtra("privacy_source_type", contactLabelManagerUI.f134781z);
        intent.putExtra("privacy_menu_enter_type", 3);
        intent.putExtra("privacy_select_chatroom_or_lebal_count", contactLabelManagerUI.B.f368291f.size());
        intent.putExtra("filter_type", "@all.contact.without.chatroom.without.openim");
        intent.putExtra("need_show_all_selected", true);
        intent.putExtra("titile", contactLabelManagerUI.getResources().getString(R.string.hl7));
        intent.putExtra("list_type", 1);
        intent.putExtra("already_select_contact", (String[]) hashSet.toArray(new String[0]));
        intent.putExtra("key_label_click_source", contactLabelManagerUI.getIntent().getIntExtra("key_label_click_source", 0));
        contactLabelManagerUI.startActivityForResult(intent, TXLiteAVCode.WARNING_AUDIO_RECORDING_WRITE_FAIL);
        return true;
    }
}
