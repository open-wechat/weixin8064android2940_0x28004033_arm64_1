package fe1;

import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.f6;
import com.tencent.mm.feature.emoji.p1;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class a implements i8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f227995a;

    public a(t tVar) {
        this.f227995a = tVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        if (iEmojiInfo == null) {
            return;
        }
        f6 f6Var = (f6) n0.c(f6.class);
        String md52 = iEmojiInfo.getMd5();
        ((p1) f6Var).getClass();
        String desc = ((gz.g) ((qt1.s) n0.c(qt1.s.class))).fa().u(md52);
        String groupId = iEmojiInfo.getGroupId();
        if (groupId == null) {
            groupId = "";
        }
        StringBuilder sb6 = new StringBuilder("onSendCustomEmoji productId:");
        sb6.append(iEmojiInfo.getGroupId());
        sb6.append(", md5:");
        sb6.append(iEmojiInfo.getMd5());
        sb6.append(", desc:");
        sb6.append(desc);
        sb6.append(", designerId:");
        String strJ1 = iEmojiInfo.j1();
        if (strJ1 == null) {
            strJ1 = "";
        }
        sb6.append(strJ1);
        m2.j("MicroMsg.AppBrandInputNewSmileyPanel", sb6.toString(), null);
        t tVar = this.f227995a;
        if (tVar != null) {
            String md53 = iEmojiInfo.getMd5();
            String strJ12 = iEmojiInfo.j1();
            String str = strJ12 != null ? strJ12 : "";
            com.tencent.luggage.game.jsapi.keyboard.q qVar = (com.tencent.luggage.game.jsapi.keyboard.q) tVar;
            com.tencent.luggage.game.jsapi.keyboard.u uVar = qVar.f28780b.f28784m;
            uVar.getClass();
            t8 service = qVar.f28779a;
            kotlin.jvm.internal.o.g(service, "service");
            kotlin.jvm.internal.o.g(md53, "md5");
            kotlin.jvm.internal.o.g(desc, "desc");
            if (service.isRunning()) {
                HashMap map = new HashMap();
                map.put("md5", md53);
                map.put("productId", groupId);
                map.put("desc", desc);
                map.put("designerId", str);
                uVar.t(map);
                uVar.u(service);
                uVar.m();
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
    }
}
