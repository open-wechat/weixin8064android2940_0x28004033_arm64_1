package u32;

import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.n6;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sf2.y0 f369340d;

    /* renamed from: e */
    public final /* synthetic */ FinderEmojiView f369341e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f369342f;

    public g2(sf2.y0 y0Var, FinderEmojiView finderEmojiView, c75.s0 s0Var) {
        this.f369340d = y0Var;
        this.f369341e = finderEmojiView;
        this.f369342f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshCommentEmoji$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object[] objArr = new Object[2];
        sf2.y0 y0Var = this.f369340d;
        IEmojiInfo iEmojiInfo = y0Var.f355670r;
        String md52 = iEmojiInfo != null ? iEmojiInfo.getMd5() : null;
        if (md52 == null) {
            md52 = "";
        }
        objArr[0] = md52;
        FinderEmojiView finderEmojiView = this.f369341e;
        objArr[1] = Integer.valueOf(finderEmojiView.getStatus());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "emoji onClick: %s emojiStatus:%d", objArr);
        if (finderEmojiView.getStatus() == -1) {
            finderEmojiView.getDelegate().reload();
        } else {
            IEmojiInfo iEmojiInfo2 = y0Var.f355670r;
            if (!x8.K0(iEmojiInfo2 != null ? iEmojiInfo2.getMd5() : null)) {
                v5 v5Var = (v5) bv4.n0.c(v5.class);
                IEmojiInfo iEmojiInfo3 = y0Var.f355670r;
                String md53 = iEmojiInfo3 != null ? iEmojiInfo3.getMd5() : null;
                if (md53 == null) {
                    md53 = "";
                }
                if (((com.tencent.mm.feature.emoji.k0) v5Var).fa(md53) == null) {
                    n6 n6Var = (n6) bv4.n0.c(n6.class);
                    IEmojiInfo iEmojiInfo4 = y0Var.f355670r;
                    String md54 = iEmojiInfo4 != null ? iEmojiInfo4.getMd5() : null;
                    if (md54 == null) {
                        md54 = "";
                    }
                    ((com.tencent.mm.feature.emoji.l2) n6Var).aa(md54, y0Var.f355670r);
                    ((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).ya(y0Var.f355670r);
                }
                IEmojiInfo iEmojiInfo5 = y0Var.f355670r;
                String md55 = iEmojiInfo5 != null ? iEmojiInfo5.getMd5() : null;
                vj.u uVar = new vj.u(md55 != null ? md55 : "", y0Var.f355670r);
                uVar.f383170a = 41;
                p6 p6Var = (p6) bv4.n0.c(p6.class);
                if (p6Var != null) {
                    ((t3) p6Var).aa(this.f369342f.f20431e, uVar);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshCommentEmoji$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
