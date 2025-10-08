package com.tencent.mm.plugin.finder.view;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class hg implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ List f124318a;

    /* renamed from: b */
    public final /* synthetic */ FinderPostTextModifyView f124319b;

    public hg(List list, FinderPostTextModifyView finderPostTextModifyView) {
        this.f124318a = list;
        this.f124319b = finderPostTextModifyView;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        Iterator it = this.f124318a.iterator();
        while (it.hasNext()) {
            this.f124319b.i((sf2.n6) it.next());
        }
    }
}
