package com.tencent.mm.chatroom.ui;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ GroupAdminManagerUI f61110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(GroupAdminManagerUI groupAdminManagerUI) {
        super(0);
        this.f61110d = groupAdminManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f61110d.findViewById(R.id.dbd);
    }
}
