package ko1;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f292261d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanAllMessagesUI f292262e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f292263f;

    public n(ArrayList arrayList, CleanAllMessagesUI cleanAllMessagesUI, di5.a aVar) {
        this.f292261d = arrayList;
        this.f292262e = cleanAllMessagesUI;
        this.f292263f = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 0) {
            this.f292263f.invoke();
            return;
        }
        ArrayList<String> arrayList = this.f292261d;
        int size = arrayList.size();
        CleanAllMessagesUI cleanAllMessagesUI = this.f292262e;
        if (size > 1) {
            Intent intent = new Intent();
            intent.putStringArrayListExtra("key_conversation_list", arrayList);
            oq4.l.u(cleanAllMessagesUI, ".ui.conversation.SettingCheckUnProcessWalletConvUI", intent, null);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("Chat_User", arrayList.get(0));
            intent2.addFlags(67108864);
            oq4.l.u(cleanAllMessagesUI, ".ui.chatting.ChattingUI", intent2, null);
        }
    }
}
