package rz1;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.autogen.events.RequestFaceVerifyForPayEvent;
import com.tencent.mm.plugin.facedetectaction.ui.FaceAgreementUI;
import com.tencent.mm.plugin.flash.permission.FaceFlashPermissionUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.kr;
import dl.lr;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

/* loaded from: classes.dex */
public class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        boolean z16;
        Intent intent;
        RequestFaceVerifyForPayEvent requestFaceVerifyForPayEvent;
        RequestFaceVerifyForPayEvent requestFaceVerifyForPayEvent2 = (RequestFaceVerifyForPayEvent) iEvent;
        kr krVar = requestFaceVerifyForPayEvent2.f52041g;
        int i16 = krVar.f213434a;
        String str = krVar.f213435b;
        String str2 = krVar.f213436c;
        String str3 = krVar.f213437d;
        String str4 = krVar.f213438e;
        String str5 = krVar.f213439f;
        String str6 = krVar.f213440g;
        boolean z17 = krVar.f213442i;
        Activity activity = krVar.f213443j;
        int i17 = krVar.f213441h;
        m2.j("MicroMsg.FaceCheckActionEventListener", "receive face check action event, scene: %s, package: %s, sign: %s, title: %s, otherVerifyTitleFront\uff1a%s, faceVerifyTitle:%s, useHttp:%s", Integer.valueOf(i16), str, str2, str3, str4, str6, Boolean.valueOf(z17));
        u uVar = u.B;
        uVar.getClass();
        m2.j("MicroMsg.FaceCheckActionMgr", "startFaceCheckAction, scene: %s, packageName: %s, packageSign: %s, otherVerifyTitle: %s, otherVerifyTitleFront:%s, needFrontPage : %s, faceVerifyTitle\uff1a%s, requestCode: %s, useHttp: %s", Integer.valueOf(i16), str, str2, str3, str4, str5, str6, Integer.valueOf(i17), Boolean.valueOf(z17));
        if (activity == null) {
            requestFaceVerifyForPayEvent = requestFaceVerifyForPayEvent2;
            z16 = false;
        } else {
            uVar.f351111d = new n();
            uVar.f351113f = i16;
            uVar.f351114g = str;
            uVar.f351115h = str2;
            uVar.f351116i = str3;
            uVar.f351117m = str5;
            uVar.f351130z = false;
            z16 = true;
            if (x8.K0(str5) || uVar.f351117m.equals("true")) {
                lq2.c.k("agreementUI", 0);
                intent = new Intent(activity, (Class<?>) FaceAgreementUI.class);
            } else {
                lq2.c.k("agreementUI", 1);
                intent = new Intent(activity, (Class<?>) FaceFlashPermissionUI.class);
            }
            if (mq2.a.f()) {
                lq2.c.k("kindaCross", 1);
            } else {
                lq2.c.k("kindaCross", 0);
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            bundle.putString("package", str);
            bundle.putString("packageSign", str2);
            bundle.putString("otherVerifyTitle", str3);
            bundle.putString("otherVerifyTitleFront", str4);
            bundle.putString("faceVerifyTitle", str6);
            bundle.putBoolean("useHttp", z17);
            intent.putExtras(bundle);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/facedetectaction/model/FaceCheckActionMgr", "startFaceCheckAction", "(Landroid/app/Activity;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            uVar.f351124t = new q3("FaceCheckActionMgr_worker");
            if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_paysec_spam_report, false)) {
                v vVar = new v();
                uVar.A = vVar;
                vVar.a();
            }
            kotlinx.coroutines.l.d(y0.a(p1.f293216c), null, null, new a(((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_paysec_client_secscan, 0), null), 3, null);
            requestFaceVerifyForPayEvent = requestFaceVerifyForPayEvent2;
        }
        lr lrVar = requestFaceVerifyForPayEvent.f52042h;
        lrVar.f213535a = z16;
        if (!z16) {
            Bundle bundle2 = new Bundle();
            lrVar.f213536b = bundle2;
            bundle2.putInt("err_code", CodecError.FLUSH_CODECEXCEPTION);
            lrVar.f213536b.putString("err_msg", "face detect not support");
        }
        return false;
    }
}
