package rs1;

import android.content.Context;
import com.tencent.mm.ipcinvoker.wx_extension.h0;
import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class r implements v {

    /* renamed from: a */
    public final /* synthetic */ String f348962a;

    /* renamed from: b */
    public final /* synthetic */ int f348963b;

    public r(String str, int i16) {
        this.f348962a = str;
        this.f348963b = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        js1.h hVar;
        js1.h hVar2;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.downloader.game.dl.protobuf.GetCloudGameRetainConfResponse");
        js1.o oVar2 = (js1.o) fVar;
        if (i16 != 0 || i17 != 0) {
            m2.e("GameDetainManager", "gamelog cgiGetCloudGameRetainConf CGI return, errType = " + i16 + ", errCode = " + str, null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("response.detain_config_switch  = ");
        js1.c cVar = oVar2.f283869d;
        sb6.append(cVar != null ? Boolean.valueOf(cVar.f283844d) : null);
        sb6.append("   response.user_record  = ");
        LinkedList linkedList = oVar2.f283870e;
        sb6.append(linkedList);
        sb6.append("  downloaderMaxDetainTime = ");
        js1.c cVar2 = oVar2.f283869d;
        sb6.append((cVar2 == null || (hVar2 = cVar2.f283846f) == null) ? null : Integer.valueOf(hVar2.f283855d));
        m2.j("GameDetainManager", sb6.toString(), null);
        js1.c cVar3 = oVar2.f283869d;
        if (cVar3 == null || !cVar3.f283844d || (hVar = cVar3.f283846f) == null) {
            return;
        }
        if (hVar.f283855d > (linkedList != null ? linkedList.size() : 0)) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            int i18 = this.f348963b == 0 ? 2 : 3;
            String appId = this.f348962a;
            kotlin.jvm.internal.o.g(appId, "appId");
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            js1.l lVar2 = new js1.l();
            lVar2.f283861d = appId;
            lVar.f66574a = lVar2;
            lVar.f66575b = new js1.m();
            lVar.f66576c = "/cgi-bin/mmgame-bin/getcloudgamedownloadinfo";
            lVar.f66577d = 4786;
            h0.a(lVar.a(), new q(null, context, null, appId, i18));
        }
    }
}
