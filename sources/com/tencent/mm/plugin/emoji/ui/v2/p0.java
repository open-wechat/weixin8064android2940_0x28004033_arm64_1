package com.tencent.mm.plugin.emoji.ui.v2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import wq4.af0;

/* loaded from: classes10.dex */
public class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f92878d;

    /* renamed from: e */
    public final /* synthetic */ s0 f92879e;

    public p0(s0 s0Var, PaddingImageView paddingImageView, int i16) {
        this.f92879e = s0Var;
        this.f92878d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        s0 s0Var;
        af0 item;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v2/PreViewListGridAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q0 q0Var = this.f92879e.f92891n;
        if (q0Var != null) {
            EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = ((a0) q0Var).f92838a;
            if (emojiStoreV2SingleProductUI.f92784v != null && (s0Var = emojiStoreV2SingleProductUI.f92786x) != null && (item = s0Var.getItem(this.f92878d)) != null) {
                try {
                    EmojiInfo emojiInfoI = ru1.m.i(item);
                    ru1.e eVar = ru1.e.f349658a;
                    AppCompatActivity context = emojiStoreV2SingleProductUI.getContext();
                    int i16 = emojiStoreV2SingleProductUI.f92782t;
                    long j16 = emojiStoreV2SingleProductUI.f92783u;
                    kotlin.jvm.internal.o.g(context, "context");
                    ru1.e.d(eVar, context, emojiInfoI, false, null, null, "", i16, j16, 29, 5, 0L, null, null, null, 12288, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12787, Integer.valueOf(emojiStoreV2SingleProductUI.f92782t), 0, item.f394713d, Long.valueOf(emojiStoreV2SingleProductUI.f92783u), item.f394716g, item.f394719m, 29);
                } catch (Exception e16) {
                    m2.n("MicroMsg.emoji.EmojiStoreV2SingleProductUI", e16, "single product click error", new Object[0]);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v2/PreViewListGridAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
