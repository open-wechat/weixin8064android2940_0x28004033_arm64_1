package com.tencent.mm.plugin.nearlife.ui;

import com.tencent.mm.sdk.platformtools.m2;
import tw4.f4;

/* loaded from: classes13.dex */
public class g implements f4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseLifeUI f143495a;

    public g(BaseLifeUI baseLifeUI) {
        this.f143495a = baseLifeUI;
    }

    @Override // tw4.f4
    public void onLoadMore() {
        BaseLifeUI baseLifeUI = this.f143495a;
        if (baseLifeUI.f143415s != -1 || baseLifeUI.f143414r != null) {
            m2.j("MicroMsg.BaseLifeUI", "is loading, please wait", null);
        } else if (baseLifeUI.U6(true)) {
            baseLifeUI.f143404e.c();
        }
    }
}
