package ku1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.emoji.ui.EmojiMineUI;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV3HomeUI f294060d;

    public c0(EmojiStoreV3HomeUI emojiStoreV3HomeUI) {
        this.f294060d = emojiStoreV3HomeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$initTitleBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = EmojiStoreV3HomeUI.f92923w;
        EmojiStoreV3HomeUI emojiStoreV3HomeUI = this.f294060d;
        emojiStoreV3HomeUI.getClass();
        Intent intent = new Intent();
        intent.setClass(emojiStoreV3HomeUI, EmojiMineUI.class);
        intent.putExtra("from_store", true);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(emojiStoreV3HomeUI, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI", "enterMine", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        emojiStoreV3HomeUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(emojiStoreV3HomeUI, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI", "enterMine", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        com.tencent.mm.plugin.newtips.model.p pVarGa = jc3.i.ga();
        pVarGa.a(44);
        pVarGa.q("stickernavright");
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$initTitleBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
