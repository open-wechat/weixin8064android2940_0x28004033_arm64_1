package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMainUIC f142636d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f142637e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(MusicMvMainUIC musicMvMainUIC, AppCompatActivity appCompatActivity) {
        super(0);
        this.f142636d = musicMvMainUIC;
        this.f142637e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        final AppCompatActivity appCompatActivity = this.f142637e;
        return new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC$adapter$2$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new db3.b0(appCompatActivity);
            }
        }, this.f142636d.f142162g, false);
    }
}
