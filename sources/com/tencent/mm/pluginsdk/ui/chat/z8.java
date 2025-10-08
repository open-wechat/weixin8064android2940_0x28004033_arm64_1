package com.tencent.mm.pluginsdk.ui.chat;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconStruct;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class z8 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f180365d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c9 f180366e;

    public z8(c9 c9Var) {
        this.f180366e = c9Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        LinkedList linkedList = this.f180365d;
        if (linkedList == null) {
            return 0;
        }
        return linkedList.size() + this.f180366e.f179948t;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        LinkedList linkedList = this.f180365d;
        return (linkedList == null || i16 != linkedList.size()) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        LinkedList linkedList = this.f180365d;
        eq.p pVar = (linkedList == null || linkedList.size() <= i16) ? null : (eq.p) linkedList.get(i16);
        int itemViewType = getItemViewType(i16);
        c9 c9Var = this.f180366e;
        if (itemViewType == 1) {
            if (!c9Var.f179946r) {
                c9Var.f179946r = true;
                int adapterPosition = h3Var.getAdapterPosition();
                StringBuilder sb6 = new StringBuilder();
                SuggestEmoiconStruct suggestEmoiconStruct = new SuggestEmoiconStruct();
                sb6.append(adapterPosition);
                suggestEmoiconStruct.f58081h = suggestEmoiconStruct.b("md5", "emoticon_search_more", true);
                suggestEmoiconStruct.f58085l = suggestEmoiconStruct.b("IsLocalSearch", "1", true);
                suggestEmoiconStruct.f58083j = suggestEmoiconStruct.b("Index", sb6.toString(), true);
                suggestEmoiconStruct.f58078e = suggestEmoiconStruct.b("Word", c9Var.f179937i.replace(",", ""), true);
                suggestEmoiconStruct.f58080g = adapterPosition;
                suggestEmoiconStruct.f58077d = 3L;
                suggestEmoiconStruct.f58092s = System.currentTimeMillis() - c9Var.f179945q;
                suggestEmoiconStruct.k();
                suggestEmoiconStruct.f58080g = 0L;
            }
            if (!c9Var.f179953y) {
                c9Var.f179953y = true;
                c9Var.e("chat_emo_bubble_search", "view_exp", c9Var.c());
            }
            h3Var.itemView.setOnClickListener(new y8(this, h3Var));
        }
        if (pVar != null && (h3Var instanceof b9)) {
            b9 b9Var = (b9) h3Var;
            b9Var.f179910e = pVar;
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
            EmojiStatusView emojiStatusView = b9Var.f179909d;
            emojiStatusView.setScaleType(scaleType);
            uo4.a aVarAa = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa();
            EmojiInfo emojiInfo = pVar.f223064a;
            String strU = ((cu1.h) aVarAa).u(emojiInfo.getMd5());
            if (com.tencent.mm.sdk.platformtools.x8.K0(strU)) {
                emojiStatusView.setContentDescription(c9Var.f179929a.getString(R.string.bzu));
            } else {
                emojiStatusView.setContentDescription(strU);
            }
            emojiStatusView.setEmojiInfo(emojiInfo);
            c9Var.f179950v.put(Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        c9 c9Var = this.f180366e;
        return i16 == 1 ? new x8(this, LayoutInflater.from(c9Var.f179929a).inflate(R.layout.f44547td, viewGroup, false)) : new b9(c9Var, LayoutInflater.from(c9Var.f179929a).inflate(R.layout.f44549tf, viewGroup, false));
    }
}
