package com.tencent.mm.ui.chatting.gallery;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class d0 implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f188853a;

    /* renamed from: b, reason: collision with root package name */
    public final int f188854b;

    /* renamed from: c, reason: collision with root package name */
    public final int f188855c;

    public d0(View view, int i16, int i17) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f188853a = view;
        this.f188854b = i16;
        this.f188855c = i17;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int a() {
        View view = this.f188853a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/FlexibleHideViewItem", "compress", "()I", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/gallery/FlexibleHideViewItem", "compress", "()I", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return 0;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int getMinWidth() {
        return 0;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int getPriority() {
        return this.f188855c;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int getWidth() {
        if (this.f188853a.getVisibility() == 0) {
            return this.f188854b;
        }
        return 0;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int reset() {
        return getWidth();
    }
}
