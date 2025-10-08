package com.tencent.mm.plugin.label.ui.searchContact;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes.dex */
public final class e extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final ContactDataItemList f134868e;

    public e(ContactDataItemList contactDataItemList) {
        this.f134868e = contactDataItemList;
    }

    @Override // c75.r
    public s0 d(RecyclerView recyclerView, View convertView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(convertView, "convertView");
        long jC = kc.c();
        a aVar = new a(convertView);
        m2.j("MicroMsg.Mvvm.AddressItemConvert", "createViewHolder " + (kc.c() - jC), null);
        return aVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45451ck4;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x00d8. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x035d  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r23, c75.c r24, int r25, int r26, boolean r27, java.util.List r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1100
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.label.ui.searchContact.e.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
