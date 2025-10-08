package np3;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f313287d;

    /* renamed from: e */
    public final /* synthetic */ i f313288e;

    public g(i iVar, ArrayList arrayList) {
        this.f313288e = iVar;
        this.f313287d = arrayList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g0.INSTANCE.c(14553, 5, 4, "");
        i iVar = this.f313288e;
        m mVar = iVar.f313290d;
        mVar.f313296c = true;
        mVar.f313297d.cancel();
        ArrayList<String> arrayList = this.f313287d;
        if (arrayList.size() > 1) {
            Intent intent = new Intent();
            intent.putStringArrayListExtra("key_conversation_list", arrayList);
            oq4.l.u(iVar.f313290d.f313294a, ".ui.conversation.SettingCheckUnProcessWalletConvUI", intent, null);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("Chat_User", arrayList.get(0));
            intent2.addFlags(67108864);
            oq4.l.u(iVar.f313290d.f313294a, ".ui.chatting.ChattingUI", intent2, null);
        }
    }
}
