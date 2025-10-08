package com.tencent.mm.plugin.game.ui.message;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class o implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameMsgCenterUI f133146d;

    public o(GameMsgCenterUI gameMsgCenterUI) {
        this.f133146d = gameMsgCenterUI;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) throws Resources.NotFoundException {
        m2.j("MicroMsg.GameMsgCenterUI", "onPageSelected:%d", Integer.valueOf(i16));
        this.f133146d.K6(i16);
    }
}
