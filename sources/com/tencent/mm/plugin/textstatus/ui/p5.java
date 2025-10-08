package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164239d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(TextStatusDoWhatActivityV2$buildItemConverts$1 textStatusDoWhatActivityV2$buildItemConverts$1, TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(0);
        this.f164239d = textStatusDoWhatActivityV2;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 adapter;
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164239d;
        Iterator it = textStatusDoWhatActivityV2.Z.iterator();
        int i16 = 0;
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((c75.c) next) instanceof a64.f) {
                i16 = i17;
                break;
            }
            i17 = i18;
        }
        textStatusDoWhatActivityV2.Z.remove(i16);
        WxRecyclerView wxRecyclerView = textStatusDoWhatActivityV2.f163598f;
        if (wxRecyclerView != null && (adapter = wxRecyclerView.getAdapter()) != null) {
            adapter.notifyItemRemoved(i16);
        }
        return oh5.f0.f319900a;
    }
}
