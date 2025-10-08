package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.udr.api.WxUdrResource;
import java.io.IOException;
import java.util.List;

/* loaded from: classes6.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338651d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338651d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() throws ClassNotFoundException, IOException {
        ((lc0.a0) bv4.n0.c(lc0.a0.class)).getClass();
        StringBuilder sb6 = new StringBuilder("UDR Project Id: ilinkres_c42c04f5");
        List<WxUdrResource> listYa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ya("ilinkres_c42c04f5");
        if (listYa != null) {
            for (WxUdrResource wxUdrResource : listYa) {
                sb6.append("\n\n");
                sb6.append(wxUdrResource.getName());
                sb6.append("\n\u7248\u672c\uff1a");
                sb6.append(wxUdrResource.version);
                sb6.append("\n\u5927\u5c0f\uff1a");
                long j16 = wxUdrResource.size;
                if (j16 > 1000000) {
                    sb6.append(j16 / 1000000.0d);
                    sb6.append("MB");
                } else {
                    sb6.append(j16 / 1000.0d);
                    sb6.append("KB");
                }
                sb6.append("\n\u8def\u5f84\uff1a");
                sb6.append(wxUdrResource.virtualPath);
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f338651d);
        r1Var.g(string);
        r1Var.a(true);
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
