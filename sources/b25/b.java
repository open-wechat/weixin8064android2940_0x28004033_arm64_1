package b25;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.presenter.a1;
import com.tencent.mm.ui.chatting.presenter.b1;
import com.tencent.mm.ui.chatting.presenter.u1;
import com.tencent.mm.ui.chatting.presenter.z0;

/* loaded from: classes3.dex */
public final class b implements t43.g {

    /* renamed from: d */
    public final /* synthetic */ String f11355d;

    /* renamed from: e */
    public final /* synthetic */ a f11356e;

    public b(String str, a aVar) {
        this.f11355d = str;
        this.f11356e = aVar;
    }

    @Override // t43.g
    public void d(d53.c videoParam, q43.f imageParam, t43.e state, t43.f extraInfo) {
        kotlin.jvm.internal.o.g(videoParam, "videoParam");
        kotlin.jvm.internal.o.g(imageParam, "imageParam");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(extraInfo, "extraInfo");
        StringBuilder sb6 = new StringBuilder("download state changed: ");
        sb6.append(state.name());
        sb6.append(", info: ");
        sb6.append(extraInfo.f361434d);
        sb6.append(" mediaId: ");
        String str = this.f11355d;
        sb6.append(str);
        sb6.append(' ');
        m2.j("C2CLiveExporter", sb6.toString(), null);
        t43.e eVar = t43.e.f361423h;
        a aVar = this.f11356e;
        if (state == eVar || state == t43.e.f361420e) {
            m2.j("C2CLiveExporter", "download finished, mediaId: " + str + ' ', null);
            b1 b1Var = (b1) aVar;
            i8 i8Var = b1Var.f189866a;
            m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[downloadBeforeExport onFinish] MsgId:%s", Long.valueOf(i8Var.getMsgId()));
            u1 u1Var = b1Var.f189867b;
            u1Var.f190024p--;
            if (!com.tencent.mm.ui.chatting.gallery.n0.j(u1Var.f190017f, i8Var, false)) {
                u1Var.f190026r = true;
            }
            if (u1Var.e()) {
                boolean z16 = u1Var.f190026r;
                q3 q3Var = u1Var.f190025q;
                if (z16) {
                    q3Var.post(new a1(b1Var));
                } else {
                    q3Var.post(new z0(b1Var));
                }
            }
        }
        if (state == t43.e.f361424i) {
            m2.j("C2CLiveExporter", "download failed, mediaId: " + str, null);
            ((b1) aVar).a();
        }
    }
}
