package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class ff extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f104264d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(MMSwitchBtn mMSwitchBtn) {
        super(1);
        this.f104264d = mMSwitchBtn;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_HISTORY_SETTING_BOOLEAN_SYNC, Boolean.FALSE);
        } else {
            this.f104264d.setCheck(true);
        }
        return oh5.f0.f319900a;
    }
}
