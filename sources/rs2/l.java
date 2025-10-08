package rs2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f349081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f349082e;

    public l(m mVar, Context context) {
        this.f349082e = mVar;
        this.f349081d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/item/FTSConvMessageHeaderDataItem$FTSSTalkerMessageHeaderViewItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f349082e;
        boolean zEquals = mVar.f349087b.f349111v.equals("opencustomerservicemsg");
        Context context = this.f349081d;
        if (zEquals) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", "opencustomerservicemsg");
            intent.putExtra("open_im_kefu_conversation_list_ui_from_scene", 3);
            intent.addFlags(67108864);
            oq4.l.u(context, ".ui.conversation.OpenImKefuServiceConversationUI", intent, null);
        } else if (d3.B3(mVar.f349087b.f349111v)) {
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", mVar.f349087b.f349111v);
            intent2.putExtra("app_brand_conversation_from_scene", 1);
            intent2.addFlags(67108864);
            oq4.l.u(context, ".ui.conversation.AppBrandServiceConversationUI", intent2, null);
        } else {
            Intent intent3 = new Intent();
            intent3.putExtra("Chat_User", mVar.f349087b.f349111v);
            intent3.putExtra("finish_direct", true);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intent3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/item/FTSConvMessageHeaderDataItem$FTSSTalkerMessageHeaderViewItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
