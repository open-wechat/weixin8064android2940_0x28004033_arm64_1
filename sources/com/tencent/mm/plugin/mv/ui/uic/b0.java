package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f142224d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f142224d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (WxRecyclerView) this.f142224d.findViewById(R.id.mkm);
    }
}
