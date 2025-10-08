package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class n6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f133227d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.game.model.b f133228e;

    /* renamed from: f, reason: collision with root package name */
    public int f133229f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f133230g = null;

    /* renamed from: h, reason: collision with root package name */
    public int f133231h;

    public n6(Context context) {
        this.f133227d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameTMAssistClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof com.tencent.mm.plugin.game.model.b)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameTMAssistClickListener", "No GameAppInfo", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameTMAssistClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        this.f133228e = (com.tencent.mm.plugin.game.model.b) view.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameTMAssistClickListener", "Clicked appid = " + this.f133228e.field_appId, null);
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = this.f133228e.field_appId;
        ((cs.c) i0Var).getClass();
        Context context = this.f133227d;
        if (com.tencent.mm.pluginsdk.model.app.w.q(context, str)) {
            com.tencent.mm.plugin.game.model.b bVar = this.f133228e;
            String str2 = bVar.field_appId;
            String str3 = bVar.field_packageName;
            String str4 = bVar.field_openId;
            com.tencent.mm.game.report.l.f(this.f133227d, bVar.f131779h2, bVar.f131780i2, bVar.f131781j2, 3, str2, this.f133229f, this.f133230g);
            com.tencent.mm.plugin.game.model.f.j(context, this.f133228e.field_appId);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameTMAssistClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.plugin.game.model.y3 y3VarA = com.tencent.mm.plugin.game.model.y3.a();
        String str5 = this.f133228e.V;
        y3VarA.getClass();
        int i16 = -1;
        if (x8.K0(str5)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQDownloaderSDKWrapper", "queryQQDownloadTaskStatus, params is null or nil", null);
        } else {
            try {
                TMAssistantDownloadTaskInfo downloadTaskState = com.tencent.mm.plugin.game.model.y3.a().b().getDownloadTaskState(new com.tencent.mm.plugin.game.model.x3(null).a(str5));
                if (downloadTaskState != null) {
                    i16 = downloadTaskState.mState;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQDownloaderSDKWrapper", "queryQQDownloadTaskStatus failed : %s", e16.getMessage());
            }
        }
        this.f133231h = i16;
        String strReplace = this.f133228e.V;
        if (!x8.K0(strReplace)) {
            strReplace = strReplace.replace("ANDROIDWX.GAMECENTER", "ANDROIDWX.YYB.GAMECENTER");
        }
        if (this.f133228e.Z1 == 3) {
            com.tencent.mm.plugin.game.model.y3.a().getClass();
            if (x8.K0(strReplace)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQDownloaderSDKWrapper", "queryQQDownloadTaskStatus, params is null or nil", null);
            } else {
                try {
                    com.tencent.mm.plugin.game.model.y3.a().b().startToAuthorized(context, new com.tencent.mm.plugin.game.model.x3(null).a(strReplace), "1");
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQDownloaderSDKWrapper", "startToAuthorized fail, ex = %s", e17.getMessage());
                }
            }
        } else {
            com.tencent.mm.plugin.game.model.y3.a().getClass();
            if (x8.K0(strReplace)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQDownloaderSDKWrapper", "add download task failed, params is null or nil", null);
            } else if (context == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQDownloaderSDKWrapper", "add download task failed, context is null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QQDownloaderSDKWrapper", "add download task to qqdownloader:[%s]", strReplace);
                try {
                    com.tencent.mm.plugin.game.model.y3.a().b().startToDownloadTaskList(context, new com.tencent.mm.plugin.game.model.x3(null).a(strReplace), true, true);
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.QQDownloaderSDKWrapper", e18, "", new Object[0]);
                }
            }
        }
        com.tencent.mm.plugin.game.model.b bVar2 = this.f133228e;
        int i17 = bVar2.Z1 == 3 ? 10 : 5;
        if (this.f133231h == 4) {
            i17 = 8;
        }
        com.tencent.mm.game.report.l.g(this.f133227d, bVar2.f131779h2, bVar2.f131780i2, bVar2.f131781j2, i17, bVar2.field_appId, this.f133229f, bVar2.f131777f2, this.f133230g);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameTMAssistClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
