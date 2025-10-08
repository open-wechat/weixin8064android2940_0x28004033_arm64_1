package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import b45.u5;
import com.tencent.mm.autogen.events.AppBrandSendAppMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.chattool.ChatToolParams;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes6.dex */
public final class s1 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f78369a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f78370b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f78371c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatToolParams f78372d;

    public s1(di5.l lVar, String str, String str2, ChatToolParams chatToolParams) {
        this.f78369a = lVar;
        this.f78370b = str;
        this.f78371c = str2;
        this.f78372d = chatToolParams;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        StringBuilder sb6 = new StringBuilder("doShare, requestCode: ");
        sb6.append(i16);
        sb6.append(", resultCode: ");
        sb6.append(i17);
        sb6.append(", data exists: ");
        boolean z16 = false;
        sb6.append(intent != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareFileMessage", sb6.toString(), null);
        if (x1.f78430a != i16) {
            return false;
        }
        di5.l lVar = this.f78369a;
        if (i17 != -1) {
            if (intent != null && true == intent.getBooleanExtra("finish_by_forward_to_wework", false)) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareFileMessage", "doShare, share to wework", null);
                lVar.invoke(p2.f78313f);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareFileMessage", "doShare, cancel", null);
            lVar.invoke(p2.f78314g);
            return true;
        }
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareFileMessage", "doShare, fail since data is null", null);
            lVar.invoke(p2.f78315h);
            return true;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        if (stringExtra == null || stringExtra.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareFileMessage", "doShare, fail since selectedUsers is empty 1", null);
            lVar.invoke(p2.f78315h);
            return true;
        }
        List<String> listO1 = x8.O1(stringExtra, ",");
        if (listO1 == null || listO1.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareFileMessage", "doShare, fail since selectedUsers is empty 2", null);
            lVar.invoke(p2.f78315h);
            return true;
        }
        String stringExtra2 = intent.getStringExtra("custom_send_text");
        int i18 = x1.f78430a;
        kotlin.jvm.internal.o.d(listO1);
        String filePath = this.f78370b;
        kotlin.jvm.internal.o.g(filePath, "filePath");
        String fileName = this.f78371c;
        kotlin.jvm.internal.o.g(fileName, "fileName");
        ChatToolParams params = this.f78372d;
        kotlin.jvm.internal.o.g(params, "params");
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        WXFileObject wXFileObject = new WXFileObject();
        wXFileObject.setFilePath(filePath);
        wXMediaMessage.mediaObject = wXFileObject;
        wXMediaMessage.title = fileName;
        wXMediaMessage.description = fileName;
        boolean z17 = !(stringExtra2 == null || stringExtra2.length() == 0);
        for (String str : listO1) {
            AppBrandSendAppMsgEvent appBrandSendAppMsgEvent = new AppBrandSendAppMsgEvent();
            dl.x xVar = appBrandSendAppMsgEvent.f51330g;
            xVar.f214514a = wXMediaMessage;
            xVar.f214515b = str;
            boolean z18 = params.f75752d;
            if (z18 || params.f75758m) {
                rn0.a aVar = new rn0.a();
                xVar.f214516c = aVar;
                if (z18) {
                    un4.v vVar = new un4.v();
                    vVar.r(params.f75753e);
                    vVar.s(params.f75754f);
                    vVar.x(params.f75755g);
                    vVar.u(params.f75756h);
                    vVar.w(params.f75757i);
                    vVar.y(params.f75761p);
                    aVar.N = vVar;
                }
                xVar.f214516c.P = params.f75760o;
            }
            appBrandSendAppMsgEvent.e();
            if (z17) {
                ((u5) p53.s1.a()).Fa(str, stringExtra2, nt0.b2.A(str), 0);
            }
        }
        lVar.invoke(p2.f78313f);
        return true;
    }
}
