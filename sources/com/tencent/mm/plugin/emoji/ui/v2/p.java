package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.ui.SquareImageView;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.LinkedList;
import wq4.yf0;

/* loaded from: classes4.dex */
public class p extends BaseAdapter {

    /* renamed from: d */
    public LinkedList f92870d;

    /* renamed from: e */
    public boolean f92871e = false;

    /* renamed from: f */
    public final int f92872f;

    /* renamed from: g */
    public final Context f92873g;

    /* renamed from: h */
    public final int f92874h;

    /* renamed from: i */
    public final int f92875i;

    /* renamed from: m */
    public final Bitmap f92876m;

    /* renamed from: n */
    public final /* synthetic */ EmojiStoreV2RewardDetailUI f92877n;

    public p(EmojiStoreV2RewardDetailUI emojiStoreV2RewardDetailUI, Context context) {
        this.f92877n = emojiStoreV2RewardDetailUI;
        this.f92872f = 1;
        this.f92876m = null;
        this.f92873g = context;
        int iH = is4.a.h(emojiStoreV2RewardDetailUI.getContext(), R.dimen.vk);
        this.f92875i = iH;
        int iB = is4.a.B(emojiStoreV2RewardDetailUI.getContext()) - (is4.a.h(emojiStoreV2RewardDetailUI.getContext(), R.dimen.hf) * 2);
        int iH2 = is4.a.h(emojiStoreV2RewardDetailUI.getContext(), R.dimen.hq);
        int i16 = iB / (iH + iH2);
        i16 = (iB - (i16 * iH)) - ((i16 + (-1)) * iH2) > iH ? i16 + 1 : i16;
        this.f92872f = i16;
        this.f92874h = (int) ((is4.a.B(context) - (iH * i16)) / (i16 + 1.0f));
        try {
            this.f92876m = com.tencent.mm.sdk.platformtools.j.c(context.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null));
        } catch (IOException unused) {
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.emoji.EmojiStoreV2RewardDetailUI", "decode stream default avatar failed. %s", new c4());
        }
    }

    public void a(LinkedList linkedList) {
        if (this.f92870d == null) {
            this.f92870d = new LinkedList();
        }
        if (this.f92871e) {
            this.f92870d.clear();
            this.f92871e = false;
        }
        this.f92870d.addAll(linkedList);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        LinkedList linkedList = this.f92870d;
        int size = linkedList == null ? 0 : linkedList.size();
        return size > 0 ? (int) Math.ceil(size / this.f92872f) : size;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        LinkedList linkedList = this.f92870d;
        if (linkedList == null || i16 >= linkedList.size()) {
            return null;
        }
        return (yf0) this.f92870d.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        q qVar;
        View view2;
        wu0.g gVarA;
        int i17 = this.f92875i;
        int i18 = this.f92872f;
        EmojiStoreV2RewardDetailUI emojiStoreV2RewardDetailUI = this.f92877n;
        if (view == null || view.getTag() == null) {
            Context context = this.f92873g;
            LinearLayout linearLayout = new LinearLayout(context);
            AbsListView.LayoutParams layoutParams = new AbsListView.LayoutParams(-1, -2);
            linearLayout.setBackgroundResource(R.drawable.b84);
            linearLayout.setOrientation(0);
            linearLayout.setLayoutParams(layoutParams);
            int i19 = this.f92874h;
            linearLayout.setPadding(0, 0, 0, i19);
            q qVar2 = new q(emojiStoreV2RewardDetailUI);
            qVar2.f92880a = linearLayout;
            linearLayout.setTag(qVar2);
            for (int i26 = 0; i26 < i18; i26++) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i17, i17);
                layoutParams2.leftMargin = i19;
                qVar2.f92880a.addView(new SquareImageView(context, null), i26, layoutParams2);
            }
            qVar = qVar2;
            view2 = linearLayout;
        } else {
            qVar = (q) view.getTag();
            view2 = view;
        }
        for (int i27 = 0; i27 < i18; i27++) {
            int i28 = (i16 * i18) + i27;
            SquareImageView squareImageView = (SquareImageView) qVar.f92880a.getChildAt(i27);
            LinkedList linkedList = this.f92870d;
            yf0 yf0Var = (linkedList == null || i28 >= linkedList.size()) ? null : (yf0) this.f92870d.get(i28);
            if (yf0Var != null) {
                squareImageView.setVisibility(0);
                if (x8.K0(yf0Var.f415140d)) {
                    squareImageView.setImageBitmap(this.f92876m);
                } else {
                    vu0.a aVarB = vu0.a.b();
                    String str = yf0Var.f415140d;
                    String str2 = emojiStoreV2RewardDetailUI.f92750e;
                    int i29 = cu1.f.f206118a;
                    String strO = EmojiLogic.o(ru1.m.g(), str2, str);
                    if (x8.K0(strO)) {
                        m2.s("MicroMsg.emoji.EmojiImageLoaderManager", "get emoji loader options failed. path is null.", null);
                        gVarA = null;
                    } else {
                        wu0.f fVar = new wu0.f();
                        fVar.f417280a = true;
                        fVar.f417281b = true;
                        fVar.f417285f = strO;
                        fVar.f417290k = i17;
                        fVar.f417289j = i17;
                        gVarA = fVar.a();
                    }
                    aVarB.h(str, squareImageView, gVarA);
                }
            } else {
                squareImageView.setVisibility(8);
            }
        }
        return view2;
    }
}
