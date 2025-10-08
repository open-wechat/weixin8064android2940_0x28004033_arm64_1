package a75;

import android.view.View;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.view.popview.EmojiPopView;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import vj.c0;

/* loaded from: classes10.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiPopView f1508d;

    public j(EmojiPopView emojiPopView) {
        this.f1508d = emojiPopView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/popview/EmojiPopView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiPopView emojiPopView = this.f1508d;
        int i17 = emojiPopView.f200337x;
        if (i17 == 1) {
            iq.f.f271884a.a(4);
            m2.j("MicroMsg.EmojiPopView", "delete: %s\uff0c %s, %s", emojiPopView.f200333t, Integer.valueOf(emojiPopView.f200332s), Boolean.valueOf(emojiPopView.f200338y));
            if (!emojiPopView.f200338y && ((i16 = emojiPopView.f200332s) == 0 || i16 == 1)) {
                m2.j("MicroMsg.EmojiPopView", "showLoading", null);
                emojiPopView.f200338y = true;
                emojiPopView.postDelayed(emojiPopView.A, 100L);
                emojiPopView.f200336w = new du1.g(emojiPopView.f200332s, 2, Collections.singletonList(emojiPopView.f200333t), null);
                j1.n().f345592b.g(emojiPopView.f200336w);
            }
        } else if (i17 == 2) {
            iq.f.f271884a.a(2);
            EmojiPopView.e(emojiPopView);
        } else {
            iq.f.f271884a.a(5);
            EmojiInfo emojiInfo = emojiPopView.f200334u;
            if (emojiInfo != null) {
                String str = emojiInfo.field_groupId;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                c0 c0Var = new c0(str);
                c0Var.f383223f = 3;
                c0Var.f383170a = 16;
                c0Var.f383230m = true;
                p6 p6Var = (p6) n0.c(p6.class);
                if (p6Var == null) {
                    m2.e("MicroMsg.EmojiPopView", "emoticon liteapp service not found", null);
                } else {
                    ((t3) p6Var).aa(emojiPopView.getContext(), c0Var);
                    emojiPopView.a();
                }
            } else {
                emojiPopView.a();
            }
        }
        ie0.a.h(this, "com/tencent/mm/view/popview/EmojiPopView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
