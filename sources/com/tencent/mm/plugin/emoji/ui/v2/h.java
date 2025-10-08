package com.tencent.mm.plugin.emoji.ui.v2;

import com.tencent.mm.storage.r4;
import wq4.nh5;
import wq4.v53;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v53 f92850d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2BaseFragment f92851e;

    public h(EmojiStoreV2BaseFragment emojiStoreV2BaseFragment, v53 v53Var) {
        this.f92851e = emojiStoreV2BaseFragment;
        this.f92850d = v53Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        nh5 nh5Var;
        v53 v53Var = this.f92850d;
        if (v53Var != null) {
            if (v53Var != null) {
                int i16 = v53Var.f412251e;
            }
            if (v53Var != null && (nh5Var = v53Var.f412250d) != null) {
                nh5Var.computeSize();
            }
            EmojiStoreV2BaseFragment emojiStoreV2BaseFragment = this.f92851e;
            emojiStoreV2BaseFragment.S();
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().e().O0(emojiStoreV2BaseFragment.S(), v53Var);
        }
    }
}
