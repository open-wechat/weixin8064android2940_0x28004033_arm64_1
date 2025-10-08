package c81;

import com.tencent.mm.pluginsdk.ui.tools.b9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class f implements b9 {

    /* renamed from: a */
    public final /* synthetic */ g f20687a;

    public f(g gVar) {
        this.f20687a = gVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.b9
    public void a(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.AppBrand.HTMLViewScanHelper", "share image to friend fail, imgPath is null", null);
            return;
        }
        m mVar = this.f20687a.f20693d;
        mVar.getClass();
        try {
            mVar.f20652f.V8(str, mVar.f20650d.getController().getBinderID(), null);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.HTMLViewScanHelper", "sendImgToFriend(path:%s) ipc forMsgRetransmit get exception:%s", str, e16);
        }
    }
}
