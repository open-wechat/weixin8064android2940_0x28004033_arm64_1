package ot1;

import android.view.View;
import com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f322288d;

    /* renamed from: e */
    public final /* synthetic */ int f322289e;

    /* renamed from: f */
    public final /* synthetic */ s f322290f;

    public p(s sVar, d dVar, int i16) {
        this.f322290f = sVar;
        this.f322288d = dVar;
        this.f322289e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/adapter/EmojiStoreV2PersonAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f322290f.f322298r;
        if (qVar != null) {
            View view2 = this.f322288d.f322259c;
            EmojiStoreV2BaseFragment emojiStoreV2BaseFragment = (EmojiStoreV2BaseFragment) qVar;
            int i16 = this.f322289e;
            if (i16 < 0) {
                emojiStoreV2BaseFragment.getClass();
            } else if (i16 < ((s) emojiStoreV2BaseFragment.f92735u).t()) {
                emojiStoreV2BaseFragment.T(emojiStoreV2BaseFragment.f92735u.getItem(i16), i16);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/adapter/EmojiStoreV2PersonAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
