package com.tencent.mm.plugin.webview.luggage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.autogen.events.CancelRecogImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.webview.stub.WebviewScanImageActivity;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import dl.dq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
class LuggageWebViewLongClickHelper$QBarLogicTask implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ipcinvoker.r f172097d;

    /* renamed from: e, reason: collision with root package name */
    public Map f172098e;

    /* renamed from: f, reason: collision with root package name */
    public final IListener f172099f;

    /* renamed from: g, reason: collision with root package name */
    public final IListener f172100g;

    private LuggageWebViewLongClickHelper$QBarLogicTask() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f172099f = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.luggage.LuggageWebViewLongClickHelper$QBarLogicTask.1
            {
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = (RecogQBarOfImageFileResultEvent) iEvent;
                if (!(recogQBarOfImageFileResultEvent instanceof RecogQBarOfImageFileResultEvent)) {
                    return false;
                }
                LuggageWebViewLongClickHelper$QBarLogicTask luggageWebViewLongClickHelper$QBarLogicTask = LuggageWebViewLongClickHelper$QBarLogicTask.this;
                Map map = luggageWebViewLongClickHelper$QBarLogicTask.f172098e;
                if (map != null) {
                    if (!((HashMap) map).containsKey(recogQBarOfImageFileResultEvent.f52010g.f212846a)) {
                        return false;
                    }
                }
                Map map2 = luggageWebViewLongClickHelper$QBarLogicTask.f172098e;
                if (map2 != null) {
                    ((HashMap) map2).remove(recogQBarOfImageFileResultEvent.f52010g.f212846a);
                }
                w6.h(recogQBarOfImageFileResultEvent.f52010g.f212846a);
                i6 i6Var = i6.f181266a;
                String strD = i6Var.d(recogQBarOfImageFileResultEvent);
                int iB = i6Var.b(recogQBarOfImageFileResultEvent);
                int iC = i6Var.c(recogQBarOfImageFileResultEvent);
                Bundle bundle = new Bundle();
                bundle.putString("file_path", recogQBarOfImageFileResultEvent.f52010g.f212846a);
                bundle.putString("result", strD);
                bundle.putInt("code_type", iB);
                bundle.putInt("code_version", iC);
                luggageWebViewLongClickHelper$QBarLogicTask.f172097d.a(bundle);
                return false;
            }
        };
        this.f172100g = new IListener<RecogQBarOfImageFileFailedEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.luggage.LuggageWebViewLongClickHelper$QBarLogicTask.2
            {
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileFailedEvent recogQBarOfImageFileFailedEvent = (RecogQBarOfImageFileFailedEvent) iEvent;
                LuggageWebViewLongClickHelper$QBarLogicTask luggageWebViewLongClickHelper$QBarLogicTask = LuggageWebViewLongClickHelper$QBarLogicTask.this;
                Map map = luggageWebViewLongClickHelper$QBarLogicTask.f172098e;
                if (map != null) {
                    if (!((HashMap) map).containsKey(recogQBarOfImageFileFailedEvent.f52009g.f212733a)) {
                        return false;
                    }
                }
                Map map2 = luggageWebViewLongClickHelper$QBarLogicTask.f172098e;
                if (map2 != null) {
                    ((HashMap) map2).remove(recogQBarOfImageFileFailedEvent.f52009g.f212733a);
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.QBarLogicTask", "delete qb recog fail: %s", recogQBarOfImageFileFailedEvent.f52009g.f212733a);
                w6.h(recogQBarOfImageFileFailedEvent.f52009g.f212733a);
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        this.f172097d = rVar;
        int i16 = bundle.getInt("type");
        String string = bundle.getString("img_path");
        int i17 = bundle.getInt("x_down");
        int i18 = bundle.getInt("y_down");
        if (i16 == 1) {
            if (this.f172098e == null) {
                this.f172098e = new HashMap();
                this.f172099f.alive();
                this.f172100g.alive();
            }
            nt0.i2 i2VarC = nt0.k2.d().c("basescanui@datacenter", true);
            i2VarC.i("key_basescanui_screen_position", Boolean.TRUE);
            i2VarC.i("key_basescanui_screen_x", Float.valueOf(i17));
            i2VarC.i("key_basescanui_screen_y", Float.valueOf(i18));
            RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
            dq dqVar = recogQBarOfImageFileEvent.f52008g;
            dqVar.f212628b = string;
            dqVar.f212627a = System.currentTimeMillis();
            recogQBarOfImageFileEvent.e();
            ((HashMap) this.f172098e).put(string, 1);
            return;
        }
        if (i16 == 2) {
            Map map = this.f172098e;
            if (map == null || !((HashMap) map).containsKey(string)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QBarLogicTask", "%s is not recognizing", string);
                return;
            }
            CancelRecogImageFileEvent cancelRecogImageFileEvent = new CancelRecogImageFileEvent();
            cancelRecogImageFileEvent.f51373g.getClass();
            cancelRecogImageFileEvent.e();
            ((HashMap) this.f172098e).remove(string);
            w6.h(string);
            return;
        }
        if (i16 != 3) {
            if (i16 != 4) {
                return;
            }
            String string2 = bundle.getString("wxa_result");
            int i19 = bundle.getInt("wxa_code_type", 0);
            if (x8.K0(string2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QBarLogicTask", "resultStr is null", null);
                return;
            } else {
                ((v80.q2) ((w80.n2) bv4.n0.c(w80.n2.class))).getClass();
                new com.tencent.mm.plugin.scanner.x().a(i19, new w80.x1(string2)).b(new s3(this));
                return;
            }
        }
        String string3 = bundle.getString("result");
        String string4 = bundle.getString("url");
        String string5 = bundle.getString("imageUrl");
        int i26 = bundle.getInt("codeType");
        int i27 = bundle.getInt("codeVersion");
        String string6 = bundle.getString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        Intent intent = new Intent();
        intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, WebviewScanImageActivity.class);
        intent.setFlags(872415232);
        intent.putExtra("key_string_for_scan", string3);
        intent.putExtra("key_string_for_url", string4);
        intent.putExtra("key_string_for_image_url", string5);
        intent.putExtra("key_codetype_for_scan", i26);
        intent.putExtra("key_codeversion_for_scan", i27);
        intent.putExtra("key_file_path_for_scan", string6);
        intent.putExtra("key_delete_file_after_deal", true);
        String string7 = bundle.getString("preUsername");
        String string8 = bundle.getString("preChatName");
        String string9 = bundle.getString("rawUrl");
        String strA = nt0.k2.a("WebviewQrCode");
        nt0.i2 i2VarC2 = nt0.k2.d().c(strA, true);
        i2VarC2.i("preUsername", string7);
        i2VarC2.i("preChatName", string8);
        i2VarC2.i("url", string4);
        i2VarC2.i("Contact_Sub_Scene", Integer.valueOf(((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).o(string4) ? 1 : 6));
        i2VarC2.i("Contact_Scene_Note", string4);
        i2VarC2.i("rawUrl", string9);
        intent.putExtra("img_gallery_session_id", strA);
        String string10 = bundle.getString("pre_username");
        if (string10 != null && nt0.b2.E(string10)) {
            intent.putExtra("key_string_for_from_username", string10);
        }
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/luggage/LuggageWebViewLongClickHelper$QBarLogicTask", "reqDealQBarResult", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/luggage/LuggageWebViewLongClickHelper$QBarLogicTask", "reqDealQBarResult", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
