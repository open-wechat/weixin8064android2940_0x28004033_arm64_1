package com.tencent.mm.plugin.emoji.ui.fts;

import java.util.List;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public class n implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f92594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f92595e;

    public n(FTSEmojiDetailPageUI fTSEmojiDetailPageUI, List list, List list2) {
        this.f92594d = list;
        this.f92595e = list2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.setHeaderTitle("");
        int i16 = 0;
        while (true) {
            List list = this.f92594d;
            if (i16 >= list.size()) {
                return;
            }
            g4Var.f(((Integer) list.get(i16)).intValue(), (CharSequence) this.f92595e.get(i16));
            i16++;
        }
    }
}
