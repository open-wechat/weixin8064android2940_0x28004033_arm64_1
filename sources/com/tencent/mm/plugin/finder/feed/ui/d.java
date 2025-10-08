package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAccountManagent f104166d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(FinderAccountManagent finderAccountManagent) {
        super(0);
        this.f104166d = finderAccountManagent;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f104166d.getIntent();
        int i16 = FinderAccountManagent.f103333h;
        return intent.getStringExtra("ACCOUNT_USERNAME");
    }
}
