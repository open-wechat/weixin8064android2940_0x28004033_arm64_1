package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import com.tencent.mm.ui.tools.m5;

/* loaded from: classes7.dex */
public class z2 implements com.tencent.mm.ui.chatting.adapter.i0 {

    /* renamed from: a */
    public final /* synthetic */ e3 f190055a;

    public z2(e3 e3Var) {
        this.f190055a = e3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:333:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0837  */
    @Override // com.tencent.mm.ui.chatting.adapter.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.View r30, int r31, com.tencent.mm.ui.chatting.adapter.f0 r32) throws android.content.pm.PackageManager.NameNotFoundException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 2273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.presenter.z2.a(android.view.View, int, com.tencent.mm.ui.chatting.adapter.f0):void");
    }

    @Override // com.tencent.mm.ui.chatting.adapter.i0
    public void b(View view, int i16, com.tencent.mm.ui.chatting.adapter.f0 f0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlHistoryListPresenter", "[onItemLongClick] position:%s", Integer.valueOf(i16));
        bz4.a.f18829a.h(14, 2);
        new m5(view.getContext()).a(view, new x2(this), new y2(this, f0Var, i16), null);
    }
}
