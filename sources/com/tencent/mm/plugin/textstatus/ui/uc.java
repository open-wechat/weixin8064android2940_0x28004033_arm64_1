package com.tencent.mm.plugin.textstatus.ui;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class uc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusNewLabelUI f164383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(TextStatusNewLabelUI textStatusNewLabelUI) {
        super(0);
        this.f164383d = textStatusNewLabelUI;
    }

    @Override // di5.a
    public Object invoke() {
        TextStatusNewLabelUI textStatusNewLabelUI = this.f164383d;
        int intExtra = textStatusNewLabelUI.getIntent().getIntExtra("k_last_range_visible_state", -1);
        ArrayList<String> stringArrayListExtra = textStatusNewLabelUI.getIntent().getStringArrayListExtra("k_last_range_label_list");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        ArrayList<String> stringArrayListExtra2 = textStatusNewLabelUI.getIntent().getStringArrayListExtra("k_last_range_user_list");
        if (stringArrayListExtra2 == null) {
            stringArrayListExtra2 = new ArrayList<>();
        }
        return new q(intExtra, stringArrayListExtra, stringArrayListExtra2);
    }
}
