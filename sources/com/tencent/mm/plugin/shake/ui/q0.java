package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import tw4.f6;

/* loaded from: classes4.dex */
public class q0 implements f6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShakeSayHiListUI f152573a;

    public q0(ShakeSayHiListUI shakeSayHiListUI) {
        this.f152573a = shakeSayHiListUI;
    }

    @Override // tw4.f6
    public void a(View view, int i16, int i17) {
        this.f152573a.f152462g.performItemClick(view, i16, i17);
    }
}
