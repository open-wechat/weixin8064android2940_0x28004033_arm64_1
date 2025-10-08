package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public class e implements com.tencent.mm.ui.chatting.adapter.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f189887a;

    public e(i iVar) {
        this.f189887a = iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.ui.chatting.adapter.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.View r22, int r23, com.tencent.mm.ui.chatting.adapter.f0 r24) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.presenter.e.a(android.view.View, int, com.tencent.mm.ui.chatting.adapter.f0):void");
    }

    @Override // com.tencent.mm.ui.chatting.adapter.i0
    public void b(View view, int i16, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryListPresenter", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        bz4.a.f18829a.h(14, 5);
        new m5(view.getContext()).a(view, new c(this), new d(this, f0Var), null);
    }
}
