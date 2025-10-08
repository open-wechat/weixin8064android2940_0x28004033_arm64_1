package com.tencent.mm.plugin.setting.ui.setting;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class p5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SettingMessageRingtoneUI f151897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(SettingMessageRingtoneUI settingMessageRingtoneUI) {
        super(0);
        this.f151897d = settingMessageRingtoneUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f151897d.findViewById(R.id.m5r);
    }
}
