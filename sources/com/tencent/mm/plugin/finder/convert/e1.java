package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f97673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f97674e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiView f97675f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97676g;

    public e1(l1 l1Var, sf2.y0 y0Var, FinderEmojiView finderEmojiView, c75.s0 s0Var) {
        this.f97673d = l1Var;
        this.f97674e = y0Var;
        this.f97675f = finderEmojiView;
        this.f97676g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1.n(this.f97673d);
        Object[] objArr = new Object[2];
        sf2.y0 y0Var = this.f97674e;
        IEmojiInfo iEmojiInfo = y0Var.f355670r;
        String md52 = iEmojiInfo != null ? iEmojiInfo.getMd5() : null;
        if (md52 == null) {
            md52 = "";
        }
        objArr[0] = md52;
        FinderEmojiView finderEmojiView = this.f97675f;
        objArr[1] = Integer.valueOf(finderEmojiView.getStatus());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", "emoji onClick: %s emojiStatus:%d", objArr);
        if (finderEmojiView.getStatus() == -1) {
            finderEmojiView.getDelegate().reload();
        } else {
            IEmojiInfo iEmojiInfo2 = y0Var.f355670r;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(iEmojiInfo2 != null ? iEmojiInfo2.getMd5() : null)) {
                com.tencent.mm.feature.emoji.api.v5 v5Var = (com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class);
                IEmojiInfo iEmojiInfo3 = y0Var.f355670r;
                String md53 = iEmojiInfo3 != null ? iEmojiInfo3.getMd5() : null;
                if (md53 == null) {
                    md53 = "";
                }
                if (((com.tencent.mm.feature.emoji.k0) v5Var).fa(md53) == null) {
                    com.tencent.mm.feature.emoji.api.n6 n6Var = (com.tencent.mm.feature.emoji.api.n6) bv4.n0.c(com.tencent.mm.feature.emoji.api.n6.class);
                    IEmojiInfo iEmojiInfo4 = y0Var.f355670r;
                    String md54 = iEmojiInfo4 != null ? iEmojiInfo4.getMd5() : null;
                    if (md54 == null) {
                        md54 = "";
                    }
                    ((com.tencent.mm.feature.emoji.l2) n6Var).aa(md54, y0Var.f355670r);
                    ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ya(y0Var.f355670r);
                }
                IEmojiInfo iEmojiInfo5 = y0Var.f355670r;
                String md55 = iEmojiInfo5 != null ? iEmojiInfo5.getMd5() : null;
                vj.u uVar = new vj.u(md55 != null ? md55 : "", y0Var.f355670r);
                uVar.f383170a = 41;
                com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
                if (p6Var != null) {
                    ((com.tencent.mm.feature.emoji.t3) p6Var).aa(this.f97676g.f20431e, uVar);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderCommentConvert$setCommentEmoji$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
