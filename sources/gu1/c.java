package gu1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.emoji.ui.p0;
import com.tencent.mm.storage.emotion.EmojiInfo;
import dq.g;
import dq.u0;
import gq.j0;
import gq.r0;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import s65.x;
import up.h;

/* loaded from: classes10.dex */
public final class c extends r0 {

    /* renamed from: f */
    public final ImageView f256100f;

    /* renamed from: g */
    public final View f256101g;

    /* renamed from: h */
    public final TextView f256102h;

    /* renamed from: i */
    public final View f256103i;

    /* renamed from: m */
    public final /* synthetic */ e f256104m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, View itemView, j0 j0Var) {
        super(itemView, j0Var);
        o.g(itemView, "itemView");
        this.f256104m = eVar;
        View viewFindViewById = itemView.findViewById(R.id.h88);
        o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        this.f256100f = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.btq);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f256101g = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.mn1);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f256102h = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.mjg);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f256103i = viewFindViewById4;
    }

    @Override // gq.r0
    public void h(u0 item) {
        o.g(item, "item");
        super.h(item);
        g gVar = (g) this.f255256e;
        IEmojiInfo iEmojiInfo = gVar != null ? gVar.f215331b : null;
        o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
        EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfo;
        View view = this.f256103i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/adapter/EmojiCustomAdapter$EmojiCustomViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/adapter/EmojiCustomAdapter$EmojiCustomViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        e eVar = this.f256104m;
        p0 p0Var = eVar.f256105g;
        p0 p0Var2 = p0.EDIT;
        TextView textView = this.f256102h;
        if (p0Var != p0Var2) {
            View view2 = this.f256101g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/adapter/EmojiCustomAdapter$EmojiCustomViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/adapter/EmojiCustomAdapter$EmojiCustomViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(8);
        } else if (eVar.f256106h.contains(emojiInfo.getMd5())) {
            View view3 = this.f256103i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(0.8f));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/adapter/EmojiCustomAdapter$EmojiCustomViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/adapter/EmojiCustomAdapter$EmojiCustomViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view4 = this.f256101g;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/adapter/EmojiCustomAdapter$EmojiCustomViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/emoji/ui/adapter/EmojiCustomAdapter$EmojiCustomViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(0);
            textView.setText(String.valueOf(eVar.f256106h.indexOf(emojiInfo.getMd5()) + 1));
        } else {
            View view5 = this.f256101g;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/emoji/ui/adapter/EmojiCustomAdapter$EmojiCustomViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/emoji/ui/adapter/EmojiCustomAdapter$EmojiCustomViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setVisibility(8);
        }
        int iA = eVar.f256105g == p0.DRAGGING ? x.a(this.itemView.getContext(), 7.0f) : 0;
        this.itemView.setPadding(iA, iA, iA, iA);
        g gVar2 = (g) this.f255256e;
        if (gVar2 != null) {
            ImageView imageView = this.f256100f;
            if (gVar2.f215332c != 3) {
                h.f374649a.d(emojiInfo, imageView, null);
            } else {
                h.f374649a.b(imageView);
                imageView.setImageResource(R.drawable.emoji_download_icon);
            }
        }
    }
}
