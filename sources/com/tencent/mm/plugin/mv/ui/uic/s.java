package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f142596d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity appCompatActivity) {
        super(0);
        this.f142596d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return new WxLinearLayoutManager(this.f142596d, 0, false);
    }
}
