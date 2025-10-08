package uf2;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import pp2.ma;

/* loaded from: classes2.dex */
public final class e implements ma {
    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        m2.j("FinderMusicTPPlayer", "[onPlayerError] " + hashCode() + ' ' + i16 + ' ' + i17, null);
        g0.INSTANCE.B(1530L, 4L, 1L);
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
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
