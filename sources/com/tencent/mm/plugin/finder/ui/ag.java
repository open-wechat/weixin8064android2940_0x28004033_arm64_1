package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes4.dex */
public final class ag extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderSettingMsgUI f121202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(FinderSettingMsgUI finderSettingMsgUI) {
        super(0);
        this.f121202d = finderSettingMsgUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f121202d.getIntent().getBooleanExtra("finder_wx_msg_settings_scene", false));
    }
}
