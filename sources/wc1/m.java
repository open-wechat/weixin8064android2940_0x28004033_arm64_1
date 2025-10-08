package wc1;

import com.tencent.mm.pluginsdk.ui.CommonVideoView;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;

/* loaded from: classes4.dex */
public final class m implements h1 {

    /* renamed from: d */
    public final /* synthetic */ CommonVideoView f390439d;

    public m(CommonVideoView commonVideoView) {
        this.f390439d = commonVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        this.f390439d.start();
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
        this.f390439d.stop();
        m2.e("MicroMsg.WAGameRecordShareUI", "playView error\uff1a" + str3 + ",what:" + i16 + ",extra:" + i17 + ", sessionId:" + str + ",mediaId:" + str2, null);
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
        this.f390439d.start();
        m2.j("MicroMsg.WAGameRecordShareUI", "video prepared, sessionId:" + str + ",mediaId:" + str2, null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
