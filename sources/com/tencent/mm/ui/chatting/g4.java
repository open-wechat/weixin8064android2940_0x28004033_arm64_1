package com.tencent.mm.ui.chatting;

import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Map;

/* loaded from: classes7.dex */
public class g4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f188558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f188559e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f188560f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f188561g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f188562h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f188563i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d4 f188564m;

    public g4(d4 d4Var, String str, String str2, String str3, Map map, boolean z16, int i16) {
        this.f188564m = d4Var;
        this.f188558d = str;
        this.f188559e = str2;
        this.f188560f = str3;
        this.f188561g = map;
        this.f188562h = z16;
        this.f188563i = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strJ = com.tencent.mm.pluginsdk.model.app.t0.j();
        String str = this.f188559e;
        String name = this.f188560f;
        String strE = com.tencent.mm.pluginsdk.model.app.t0.e(strJ, this.f188558d, up4.a.e(str, name));
        com.tencent.mm.vfs.w6.c(str, strE);
        WXFileObject wXFileObject = new WXFileObject();
        wXFileObject.setFilePath(strE);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXFileObject;
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(strE);
        if (com.tencent.mm.sdk.platformtools.x8.K0(name)) {
            name = r6Var.getName();
        }
        wXMediaMessage.title = name;
        wXMediaMessage.description = com.tencent.mm.sdk.platformtools.x8.e0(r6Var.z());
        com.tencent.mm.pluginsdk.model.app.t0.F(wXMediaMessage, "", "", this.f188564m.f188439c, 4, null, null, 0, null, this.f188561g, null, null, null, null);
        int iLastIndexOf = r6Var.getName().lastIndexOf(".");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14986, Long.valueOf(r6Var.z()), 0, Integer.valueOf(this.f188562h ? 1 : 0), Integer.valueOf(this.f188563i), (iLastIndexOf < 0 || iLastIndexOf >= r6Var.getName().length() - 1) ? "" : r6Var.getName().substring(iLastIndexOf + 1));
    }
}
