package ku1;

import android.view.View;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeUI;
import com.tencent.mm.plugin.websearch.r1;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import mh4.b1;

/* loaded from: classes.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV3HomeUI f294062d;

    public d0(EmojiStoreV3HomeUI emojiStoreV3HomeUI) {
        this.f294062d = emojiStoreV3HomeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$initTitleBar$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = EmojiStoreV3HomeUI.f92923w;
        EmojiStoreV3HomeUI emojiStoreV3HomeUI = this.f294062d;
        emojiStoreV3HomeUI.getClass();
        ((r1) ((b1) bv4.n0.c(b1.class))).fa(a3.f181960a, new f0(emojiStoreV3HomeUI));
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3HomeUI$initTitleBar$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
