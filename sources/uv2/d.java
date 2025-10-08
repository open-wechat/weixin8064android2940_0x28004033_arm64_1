package uv2;

import android.content.Context;
import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.r6;
import java.util.HashMap;
import vt2.k1;

/* loaded from: classes9.dex */
public final class d implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f376242a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f376243b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f376244c;

    public d(i iVar, String str, Context context) {
        this.f376242a = iVar;
        this.f376243b = str;
        this.f376244c = context;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, o oVar) throws ClassNotFoundException {
        com.tencent.mm.protobuf.f fVar;
        a aVar;
        i iVar = this.f376242a;
        if (i16 != 0 || i17 != 0 || (fVar = oVar.f66621b.f66604a) == null) {
            m2.e("MiniGameVideoShareProcessor", "gamelog.share , share video , upload, doShareCgi failed errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + "  filePath = " + iVar.f376261a.f386086c, null);
            a aVar2 = iVar.f376263c;
            if (aVar2 != null) {
                aVar2.a("doShareCgi error");
                return;
            }
            return;
        }
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.videougc.AddWxagVideoResponse");
        zt2.b bVar = (zt2.b) fVar;
        String str2 = bVar.f447384g;
        if (str2 == null || str2.length() == 0) {
            m2.e("MiniGameVideoShareProcessor", "gamelog.share , share video , upload, doShareCgi failed share_url is null", null);
            a aVar3 = iVar.f376263c;
            if (aVar3 != null) {
                aVar3.a("share_url is null");
                return;
            }
            return;
        }
        String str3 = bVar.f447384g;
        if (str3 == null) {
            str3 = "";
        }
        k1 videoFile = iVar.f376261a;
        kotlin.jvm.internal.o.g(videoFile, "videoFile");
        String shareThumbUrl = this.f376243b;
        kotlin.jvm.internal.o.g(shareThumbUrl, "shareThumbUrl");
        if (c.f376241a == null) {
            c.f376241a = new HashMap();
        }
        b bVar2 = new b(videoFile, str3, shareThumbUrl);
        HashMap map = c.f376241a;
        if (map != null) {
            r6 r6Var = new r6(videoFile.f386086c);
            char[] cArr = z2.f182641a;
        }
        int i18 = iVar.f376262b;
        Context context = this.f376244c;
        if (i18 == 1) {
            iVar.c(context, str3, shareThumbUrl);
            return;
        }
        if (i18 == 2) {
            iVar.d(context, str3, shareThumbUrl);
        } else if (i18 == 3 && (aVar = iVar.f376263c) != null) {
            aVar.b(str3, shareThumbUrl);
        }
    }
}
