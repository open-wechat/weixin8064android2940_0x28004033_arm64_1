package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class eh implements pp2.ma {

    /* renamed from: d */
    public final WeakReference f97706d;

    public eh(WeakReference weakConvert) {
        kotlin.jvm.internal.o.g(weakConvert, "weakConvert");
        this.f97706d = weakConvert;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public /* bridge */ /* synthetic */ void H5(String str, String str2, Boolean bool) {
        bool.booleanValue();
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
        xm2.o9 o9Var;
        xm2.ha f118002p;
        FeedData feedData;
        ji jiVar = (ji) this.f97706d.get();
        if (jiVar == null || (o9Var = jiVar.C) == null || (f118002p = o9Var.getF118002p()) == null || (feedData = f118002p.f424940f) == null) {
            return;
        }
        long feedId = feedData.getFeedId();
        long currentPlayMs = o9Var.getCurrentPlayMs();
        long videoDurationMs = o9Var.getVideoDurationMs();
        int i18 = (int) ((currentPlayMs / videoDurationMs) * 500);
        if (currentPlayMs < 0 || videoDurationMs <= 0) {
            return;
        }
        to2.i2 i2Var = (to2.i2) ((oh5.n) jiVar.D).getValue();
        kotlin.jvm.internal.o.f(i2Var, "<get-videoStateVM>(...)");
        i2Var.L3(feedId, 4, i18, currentPlayMs, 1.0f, (96 & 32) != 0 ? 1 : 0, (96 & 64) != 0 ? false : false);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
