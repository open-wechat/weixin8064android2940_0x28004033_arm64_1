package com.tencent.mm.plugin.mv.ui.uic;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f142732e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(MusicMvMainUIC musicMvMainUIC, AppCompatActivity appCompatActivity) {
        super(0);
        this.f142731d = musicMvMainUIC;
        this.f142732e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        MusicMvMainUIC musicMvMainUIC = this.f142731d;
        musicMvMainUIC.G3().notifyItemChanged(0, MusicMvMainUIC.f142158J);
        tw4.u7.i(this.f142732e, musicMvMainUIC.getString(R.string.f46493xh), R.raw.icons_filled_done);
        return oh5.f0.f319900a;
    }
}
