package tw4;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.ui.EmojiStoreVpHeader;
import com.tencent.mm.pluginsdk.ui.emoji.StoreBannerEmojiView;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.of0;
import wq4.rf0;

/* loaded from: classes10.dex */
public abstract class a9 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final z8 f367570d;

    public a9() {
        z8 z8Var = new z8();
        this.f367570d = z8Var;
        SparseArray sparseArray = new SparseArray();
        z8Var.f367893d = 1;
        z8Var.f367894e = sparseArray;
        z8Var.f367892c = new SparseArray[]{sparseArray};
    }

    @Override // androidx.viewpager.widget.a
    public final void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        View view = (View) obj;
        viewGroup.removeView(view);
        z8 z8Var = this.f367570d;
        if (z8Var.f367893d == 1) {
            z8Var.f367894e.put(i16, view);
        } else {
            z8Var.f367892c[0].put(i16, view);
        }
        view.setAccessibilityDelegate(null);
    }

    @Override // androidx.viewpager.widget.a
    public final Object instantiateItem(ViewGroup viewGroup, int i16) {
        View viewA;
        ot1.b0 b0Var;
        String str;
        String str2;
        z8 z8Var = this.f367570d;
        View view = null;
        if (z8Var.f367893d == 1) {
            viewA = z8.a(z8Var.f367894e, i16);
        } else {
            SparseArray[] sparseArrayArr = z8Var.f367892c;
            viewA = sparseArrayArr.length > 0 ? z8.a(sparseArrayArr[0], i16) : null;
        }
        ot1.c0 c0Var = (ot1.c0) this;
        LinkedList linkedList = c0Var.f322251e;
        if (linkedList != null) {
            int size = i16 % linkedList.size();
            Context context = c0Var.f322252f;
            if (viewA == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiStoreVpHeaderAdapter", "getView inflate", null);
                viewA = View.inflate(context, R.layout.a8b, null);
                b0Var = new ot1.b0(c0Var, viewA);
                viewA.setTag(b0Var);
            } else {
                b0Var = (ot1.b0) viewA.getTag();
                int i17 = EmojiStoreVpHeader.a(context)[0];
                b0Var.f322224a.setLayoutParams(new LinearLayout.LayoutParams(i17, ((i17 * 3) / 8) + 1));
            }
            viewA.setTag(R.id.dbf, Integer.valueOf(size));
            viewA.setOnClickListener(c0Var);
            com.tencent.mm.plugin.emoji.model.b bVar = (com.tencent.mm.plugin.emoji.model.b) linkedList.get(size);
            if (bVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiStoreVpHeaderAdapter", "BaseEmotionBanner is null.", null);
            } else {
                if (bVar.f92148c) {
                    rf0 rf0Var = bVar.f92146a;
                    str = rf0Var.f409003d.f407335g;
                    str2 = com.tencent.mm.sdk.platformtools.x8.K0(rf0Var.f409005f) ? "H5" : "Toptic";
                } else {
                    of0 of0Var = bVar.f92147b;
                    str = of0Var.f406528e.f407335g;
                    str2 = of0Var.f406527d.f399871d;
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    EmojiInfo emojiInfoE = EmojiLogic.e(str2, 8, str, is4.a.g(context), true);
                    StoreBannerEmojiView storeBannerEmojiView = b0Var.f322224a;
                    if (emojiInfoE == null) {
                        ArrayList arrayList = c0Var.f322255i;
                        if (arrayList.contains(str)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiStoreVpHeaderAdapter", "url has add to list. no need to try load image.", null);
                            storeBannerEmojiView.setImageFilePath("-");
                        } else {
                            vu0.a.b().j(str, null, cu1.f.c(str2, str, false, str2, "BANNER"), c0Var.f322256m);
                            arrayList.add(str);
                        }
                    } else {
                        storeBannerEmojiView.setImageFilePath(emojiInfoE.X0());
                    }
                }
                view = viewA;
            }
        }
        viewGroup.addView(view);
        return view;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.a
    public void notifyDataSetChanged() {
        z8 z8Var = this.f367570d;
        boolean z16 = z8Var.f367893d > 1;
        SparseArray sparseArray = z8Var.f367894e;
        View[] viewArr = z8Var.f367890a;
        for (int length = viewArr.length - 1; length >= 0; length--) {
            View view = viewArr[length];
            if (view != null) {
                int[] iArr = z8Var.f367891b;
                int i16 = iArr[length];
                viewArr[length] = null;
                iArr[length] = -1;
                if (i16 >= 0) {
                    if (z16) {
                        sparseArray = z8Var.f367892c[i16];
                    }
                    sparseArray.put(length, view);
                    view.setAccessibilityDelegate(null);
                }
            }
        }
        int length2 = viewArr.length;
        int i17 = z8Var.f367893d;
        SparseArray[] sparseArrayArr = z8Var.f367892c;
        for (int i18 = 0; i18 < i17; i18++) {
            SparseArray sparseArray2 = sparseArrayArr[i18];
            int size = sparseArray2.size();
            int i19 = size - length2;
            int i26 = size - 1;
            int i27 = 0;
            while (i27 < i19) {
                sparseArray2.remove(sparseArray2.keyAt(i26));
                i27++;
                i26--;
            }
        }
        super.notifyDataSetChanged();
    }
}
