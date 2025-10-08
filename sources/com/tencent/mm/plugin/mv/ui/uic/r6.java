package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mv.ui.view.SpeedyLinearLayoutManager;

/* loaded from: classes9.dex */
public final class r6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f142593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(AppCompatActivity appCompatActivity) {
        super(0);
        this.f142593d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        SpeedyLinearLayoutManager speedyLinearLayoutManager = new SpeedyLinearLayoutManager(this.f142593d, 0, false);
        speedyLinearLayoutManager.f142943v = 100.0f;
        return speedyLinearLayoutManager;
    }
}
