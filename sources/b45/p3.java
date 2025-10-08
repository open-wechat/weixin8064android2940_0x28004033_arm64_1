package b45;

import android.content.Intent;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class p3 implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12262a;

    public p3(SelectConversationUI selectConversationUI) {
        this.f12262a = selectConversationUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "[ImageGalleryUI] showImgGallery", null);
        SelectConversationUI selectConversationUI = this.f12262a;
        Intent intent = new Intent(selectConversationUI.getContext(), (Class<?>) ImageGalleryUI.class);
        intent.putExtra("img_gallery_msg_id", selectConversationUI.G1);
        intent.putExtra("img_gallery_msg_svr_id", selectConversationUI.M1.P0());
        intent.putExtra("img_gallery_talker", selectConversationUI.M1.V0());
        intent.putExtra("img_gallery_chatroom_name", selectConversationUI.M1.V0());
        intent.putExtra("img_preview_only", true);
        SelectConversationUI selectConversationUI2 = this.f12262a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(selectConversationUI2, arrayList.toArray(), "com/tencent/mm/ui/transmit/SelectConversationUI$31", "onContentClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        selectConversationUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(selectConversationUI2, "com/tencent/mm/ui/transmit/SelectConversationUI$31", "onContentClick", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        tw4.f.h(selectConversationUI.getContext());
    }
}
