package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.R;
import com.tencent.mm.emoji.view.AbsEmojiView;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.LinkedList;
import wq4.af0;
import wq4.yd;

/* loaded from: classes10.dex */
public final class n3 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ EmoticonCustomCreateResultView f92653a;

    public n3(EmoticonCustomCreateResultView emoticonCustomCreateResultView) {
        this.f92653a = emoticonCustomCreateResultView;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList linkedList;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        yd ydVar = (yd) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmoticonCustomCreateResultView", "batch download emojiInfo: " + i16 + ", " + i17, null);
        EmoticonCustomCreateResultView emoticonCustomCreateResultView = this.f92653a;
        if (i16 == 0 && i17 == 0) {
            af0 af0Var = (ydVar == null || (linkedList = ydVar.f415114g) == null) ? null : (af0) linkedList.getFirst();
            if (af0Var == null) {
                tw4.e1.r(emoticonCustomCreateResultView.getContext(), "", emoticonCustomCreateResultView.getString(R.string.mfv));
                emoticonCustomCreateResultView.finish();
            } else {
                EmojiInfo emojiInfo = new EmojiInfo();
                emoticonCustomCreateResultView.f92469p = emojiInfo;
                emojiInfo.field_md5 = af0Var.f394713d;
                ru1.m.a(af0Var, emojiInfo);
                AbsEmojiView absEmojiView = emoticonCustomCreateResultView.f92466m;
                if (absEmojiView == null) {
                    kotlin.jvm.internal.o.o("emojiView");
                    throw null;
                }
                absEmojiView.setEmojiInfo(emoticonCustomCreateResultView.f92469p);
            }
        } else {
            tw4.e1.r(emoticonCustomCreateResultView.getContext(), "", emoticonCustomCreateResultView.getString(R.string.mfv));
            emoticonCustomCreateResultView.finish();
        }
        return oh5.f0.f319900a;
    }
}
