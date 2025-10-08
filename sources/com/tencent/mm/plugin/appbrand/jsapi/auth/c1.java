package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMUserPrivacyProtectInfo;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Locale;
import wq4.ds3;
import wq4.fr3;
import wq4.o6;
import wq4.oj6;
import wq4.vi5;

/* loaded from: classes8.dex */
public class c1 implements c40.f {

    /* renamed from: a */
    public final /* synthetic */ d1 f74957a;

    public c1(JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask, d1 d1Var) {
        this.f74957a = d1Var;
    }

    @Override // c40.f
    public void a(int i16, int i17, String str, c40.g gVar) {
        d1 d1Var = this.f74957a;
        if (i16 != 0 || i17 != 0) {
            ((v0) d1Var).a(-1, String.format(Locale.ENGLISH, "cgi fail(%d,%d)", Integer.valueOf(i16), Integer.valueOf(i17)));
            return;
        }
        if (gVar != null) {
            ds3 ds3Var = (ds3) ((kf0.a) gVar).f288990d.f66621b.f66604a;
            fr3 fr3Var = ds3Var.f397597d;
            int i18 = fr3Var.f399330d;
            String str2 = fr3Var.f399331e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "stev NetSceneJSAuthorize jsErrcode %d", Integer.valueOf(i18));
            if (i18 != -12000) {
                if (i18 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "onSceneEnd NetSceneJSAuthorize ERROR %s", str2);
                    ((v0) d1Var).a(i18, str2);
                    return;
                } else {
                    JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask = ((v0) d1Var).f75293a;
                    jsApiAuthorize$AuthorizeTask.f74876r = "ok";
                    jsApiAuthorize$AuthorizeTask.c();
                    return;
                }
            }
            v0 v0Var = (v0) d1Var;
            v0Var.getClass();
            LinkedList linkedList = ds3Var.f397598e;
            int size = linkedList.size();
            JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask2 = v0Var.f75293a;
            jsApiAuthorize$AuthorizeTask2.E = size;
            int i19 = 0;
            while (true) {
                if (i19 >= jsApiAuthorize$AuthorizeTask2.E) {
                    break;
                }
                vi5 vi5Var = (vi5) linkedList.get(i19);
                try {
                    jsApiAuthorize$AuthorizeTask2.F.putByteArray(i19 + "", vi5Var.toByteArray());
                    i19++;
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "IOException %s", e16.getMessage());
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiAuthorize", e16, "", new Object[0]);
                    jsApiAuthorize$AuthorizeTask2.f74876r = "fail";
                    jsApiAuthorize$AuthorizeTask2.c();
                    return;
                }
            }
            jsApiAuthorize$AuthorizeTask2.f74880v = ds3Var.f397599f;
            jsApiAuthorize$AuthorizeTask2.f74881w = ds3Var.f397600g;
            jsApiAuthorize$AuthorizeTask2.f74882x = ds3Var.f397603m;
            jsApiAuthorize$AuthorizeTask2.f74884z = ds3Var.f397602i;
            jsApiAuthorize$AuthorizeTask2.f74883y = ds3Var.f397601h;
            o6 o6Var = ds3Var.f397604n;
            if (o6Var != null) {
                jsApiAuthorize$AuthorizeTask2.A = o6Var.f406321d;
                jsApiAuthorize$AuthorizeTask2.B = o6Var.f406322e;
            }
            oj6 oj6Var = ds3Var.f397607q;
            if (oj6Var != null) {
                jsApiAuthorize$AuthorizeTask2.P = new MMUserPrivacyProtectInfo(oj6Var);
            }
            jsApiAuthorize$AuthorizeTask2.f74876r = "needConfirm";
            if (linkedList.size() <= 0) {
                jsApiAuthorize$AuthorizeTask2.c();
                return;
            }
            vi5 vi5Var2 = (vi5) linkedList.get(0);
            String str3 = vi5Var2.f412562i;
            jsApiAuthorize$AuthorizeTask2.G = str3 != null ? str3 : "";
            if (!"scope.userInfo".equals(vi5Var2.f412557d)) {
                jsApiAuthorize$AuthorizeTask2.c();
                return;
            }
            String strM = nt0.w1.m();
            jsApiAuthorize$AuthorizeTask2.D = strM;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "userNickName=".concat(strM), null);
            c0.f74955a.a(nt0.w1.s(), new u0(v0Var));
        }
    }
}
