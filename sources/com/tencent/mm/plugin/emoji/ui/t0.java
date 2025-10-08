package com.tencent.mm.plugin.emoji.ui;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f92696d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiDesignerPackInfoUI f92697e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f92698f;

    public t0(boolean z16, EmojiDesignerPackInfoUI emojiDesignerPackInfoUI, List list) {
        this.f92696d = z16;
        this.f92697e = emojiDesignerPackInfoUI;
        this.f92698f = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f92696d;
        EmojiDesignerPackInfoUI emojiDesignerPackInfoUI = this.f92697e;
        if (z16) {
            ot1.e eVar = emojiDesignerPackInfoUI.f92373r;
            if (eVar == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            eVar.f322270n.clear();
            eVar.notifyDataSetChanged();
        }
        List list = this.f92698f;
        if (list != null) {
            ot1.e eVar2 = emojiDesignerPackInfoUI.f92373r;
            if (eVar2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            kotlin.jvm.internal.o.g(list, "list");
            LinkedList linkedList = eVar2.f322270n;
            int size = linkedList.size();
            linkedList.addAll(list);
            eVar2.notifyItemRangeInserted(size, list.size());
        }
    }
}
