package ow0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.ui.SubscribeMsgRequestProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import mw0.m;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c0;
import tw0.t;

/* loaded from: classes13.dex */
public abstract class g implements mw0.i {

    /* renamed from: d */
    public static final a f322721d = new a(null);

    /* renamed from: e */
    public static final HashMap f322722e = new HashMap();

    /* renamed from: a */
    public final sw0.a f322723a;

    /* renamed from: b */
    public final sw0.b f322724b;

    /* renamed from: c */
    public final k f322725c = new k(this);

    public g(sw0.a aVar) {
        this.f322723a = aVar;
        this.f322724b = new sw0.b(aVar);
    }

    public static final void i(g gVar, String str, mw0.h hVar) {
        gVar.getClass();
        m2.j("MicroMsg.BaseSubscribeMsgService", "onUpdatedWrapper templateId: %s, isSubscribed: %b, switchOpen: %b", str, Boolean.valueOf(hVar.f307367a), Boolean.valueOf(hVar.f307368b));
        gVar.j(str, new e(str, hVar));
    }

    @Override // mw0.i
    public void a(String bizUsername, SubscribeMsgTmpItem tmpItem, mw0.g gVar) {
        o.g(bizUsername, "bizUsername");
        o.g(tmpItem, "tmpItem");
        f fVar = new f(this, tmpItem, gVar);
        k kVar = this.f322725c;
        kVar.getClass();
        m2.j("MicroMsg.SubscribeStatusUpdateManager", "switchSubscribeStatus templateId: %s, settingStatus: %d, switchOpened: %b", tmpItem.f67683f, Integer.valueOf(tmpItem.f67687m), Boolean.valueOf(tmpItem.f67688n));
        ArrayList arrayListD = c0.d(tmpItem);
        mw0.i iVar = kVar.f322738b;
        if (iVar != null) {
            mw0.i.h(iVar, bizUsername, arrayListD, false, false, false, 4, null);
        }
        m mVar = new m();
        mVar.f307376a = bizUsername;
        ((ArrayList) mVar.f307378c).addAll(arrayListD);
        mVar.f307379d = tmpItem.f67688n;
        mVar.f307384i = new j(tmpItem, fVar, kVar, bizUsername);
        if (iVar != null) {
            ((g) iVar).m(mVar);
        }
    }

    @Override // mw0.i
    public void b(String bizUsername, List subscribeMsgList, boolean z16, boolean z17, boolean z18) {
        o.g(bizUsername, "bizUsername");
        o.g(subscribeMsgList, "subscribeMsgList");
        this.f322724b.a(bizUsername, subscribeMsgList, z16, z17, z18);
    }

    @Override // mw0.i
    public void d(Context context, String str, String str2, Bundle extra) throws JSONException {
        o.g(context, "context");
        o.g(extra, "extra");
        m2.j("MicroMsg.BaseSubscribeMsgService", "clickSubscribeMsgSpan bizUsername: %s, url: %s", str, str2);
        if (str == null || str2 == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) SubscribeMsgRequestProxyUI.class);
        intent.putExtra("key_biz_username", str);
        intent.putExtra("key_scene", 1);
        intent.putExtra("key_subscribe_url", str2);
        intent.putExtra("key_action", 3);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
        intent.putExtra("key_extra_info", jSONObject.toString());
        intent.putExtras(extra);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/msgsubscription/model/SubscribeMsgService", "clickSubscribeMsgSpan", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/msgsubscription/model/SubscribeMsgService", "clickSubscribeMsgSpan", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // mw0.i
    public void e(String bizUsername, String templateId) {
        o.g(bizUsername, "bizUsername");
        o.g(templateId, "templateId");
        l(bizUsername, templateId, 0);
    }

    @Override // mw0.i
    public void f(String bizUsername, boolean z16) {
        o.g(bizUsername, "bizUsername");
        m2.j("MicroMsg.BaseSubscribeMsgService", "updateLocalSwitchOpened bizUsername: %s, switchOpened: %b", bizUsername, Boolean.valueOf(z16));
        sw0.b bVar = this.f322724b;
        bVar.getClass();
        bVar.a(bizUsername, new ArrayList(), z16, true, false);
    }

    @Override // mw0.i
    public void g(Context context, int i16, int i17, String bizAppId, Bundle bundle) {
        o.g(context, "context");
        o.g(bizAppId, "bizAppId");
        m2.j("MicroMsg.BaseSubscribeMsgService", "requestSubscribeMsgForResult scene: %d, bizAppId: %s, requestCode: %s", Integer.valueOf(i16), bizAppId, Integer.valueOf(i17));
        Intent intent = new Intent(context, (Class<?>) SubscribeMsgRequestProxyUI.class);
        intent.putExtra("key_need_result", true);
        intent.putExtra("key_biz_app_id", bizAppId);
        intent.putExtra("key_scene", i16);
        intent.putExtra("key_action", 3);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        if (!(context instanceof Activity)) {
            m2.e("MicroMsg.BaseSubscribeMsgService", "requestSubscribeMsgForResult context is not activity", null);
            return;
        }
        Activity activity = (Activity) context;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/msgsubscription/model/SubscribeMsgService", "requestSubscribeMsgForResult", "(Landroid/content/Context;IILjava/lang/String;Landroid/os/Bundle;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void j(String str, l lVar) {
        HashMap map = (HashMap) f322722e.get(str);
        Set setKeySet = map != null ? map.keySet() : null;
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = setKeySet != null ? Integer.valueOf(setKeySet.size()) : null;
        m2.j("MicroMsg.BaseSubscribeMsgService", "callbackWrapper templateId: %s, callback size: %s", objArr);
        if (setKeySet != null) {
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                lVar.invoke(map.get((String) it.next()));
            }
        }
    }

    public void k(String username, mw0.j jVar) {
        o.g(username, "username");
        sw0.b bVar = this.f322724b;
        bVar.getClass();
        m2.j("MicroMsg.SubscribeMsgDataLoader", "getSubscribeMsgListByUsername %s", username);
        sw0.a aVar = bVar.f359380a;
        if (aVar == null) {
            return;
        }
        sw0.o.f359407a.b(aVar, new tw0.e(username, aVar, jVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(java.lang.String r10, java.lang.String r11, int r12) {
        /*
            r9 = this;
            java.lang.String r0 = "bizUsername"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "templateId"
            kotlin.jvm.internal.o.g(r11, r0)
            ow0.c r6 = new ow0.c
            r6.<init>(r9, r11)
            ow0.k r2 = r9.f322725c
            r2.getClass()
            r0 = 0
            mw0.i r7 = r2.f322738b
            if (r7 == 0) goto L33
            r1 = r7
            ow0.g r1 = (ow0.g) r1
            sw0.b r1 = r1.f322724b
            r1.getClass()
            sw0.a r1 = r1.f359380a
            if (r1 == 0) goto L33
            java.util.HashMap r1 = sw0.h.f359398b
            java.lang.String r3 = r10.concat(r11)
            java.lang.Object r1 = r1.get(r3)
            com.tencent.mm.msgsubscription.SubscribeMsgTmpItem r1 = (com.tencent.mm.msgsubscription.SubscribeMsgTmpItem) r1
            goto L34
        L33:
            r1 = r0
        L34:
            kotlin.jvm.internal.h0 r3 = new kotlin.jvm.internal.h0
            r3.<init>()
            r3.f292782d = r1
            r4 = 0
            if (r7 == 0) goto L5a
            r5 = r7
            ow0.g r5 = (ow0.g) r5
            sw0.b r5 = r5.f322724b
            r5.getClass()
            sw0.a r5 = r5.f359380a
            if (r5 == 0) goto L5a
            java.util.HashMap r5 = sw0.h.f359399c
            java.lang.Object r5 = r5.get(r10)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            if (r5 != 0) goto L55
            goto L5a
        L55:
            boolean r5 = r5.booleanValue()
            goto L5b
        L5a:
            r5 = r4
        L5b:
            if (r1 == 0) goto L90
            mw0.h r0 = new mw0.h
            int r7 = r1.f67687m
            r8 = 1
            if (r7 != r8) goto L65
            r4 = r8
        L65:
            r0.<init>(r4, r5)
            boolean r4 = r1.f67694t
            r0.f307369c = r4
            boolean r4 = r1.f67695u
            r0.f307370d = r4
            boolean r4 = r1.f67697w
            r0.f307371e = r4
            boolean r1 = r1.f67698x
            r0.f307372f = r1
            r6.b(r11, r0)
            java.lang.Object r0 = r3.f292782d
            com.tencent.mm.msgsubscription.SubscribeMsgTmpItem r0 = (com.tencent.mm.msgsubscription.SubscribeMsgTmpItem) r0
            ow0.b r1 = new ow0.b
            if (r0 == 0) goto L86
            int r3 = r0.f67687m
            goto L87
        L86:
            r3 = -1
        L87:
            r1.<init>(r10, r11, r3, r12)
            r1.f322712e = r6
            r2.a(r0, r1)
            goto Lc2
        L90:
            java.lang.String r1 = "MicroMsg.SubscribeStatusUpdateManager"
            java.lang.String r4 = "isTemplateMsgSubscribed read from local"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r0)
            if (r7 == 0) goto Lc2
            ow0.i r0 = new ow0.i
            r1 = r0
            r4 = r11
            r5 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            ow0.g r7 = (ow0.g) r7
            sw0.b r11 = r7.f322724b
            r11.getClass()
            java.lang.Object[] r12 = new java.lang.Object[]{r10}
            java.lang.String r1 = "MicroMsg.SubscribeMsgDataLoader"
            java.lang.String r2 = "getLocalSubscribeList username: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r12)
            sw0.a r11 = r11.f359380a
            if (r11 != 0) goto Lb8
            goto Lc2
        Lb8:
            sw0.o r12 = sw0.o.f359407a
            tw0.f r1 = new tw0.f
            r1.<init>(r10, r11, r0)
            r12.b(r11, r1)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ow0.g.l(java.lang.String, java.lang.String, int):void");
    }

    public long m(m updateRequest) {
        o.g(updateRequest, "updateRequest");
        sw0.b bVar = this.f322724b;
        bVar.getClass();
        sw0.a aVar = bVar.f359380a;
        if (aVar == null) {
            return -1L;
        }
        m2.j("MicroMsg.SubscribeMsgDataLoader", "updateSubscribeList username: " + updateRequest.f307376a + ", appId: " + updateRequest.f307377b + ", size: " + ((ArrayList) updateRequest.f307378c).size(), null);
        t tVar = new t(updateRequest, aVar);
        tVar.f367407b = updateRequest.f307385j;
        tVar.f367408c = updateRequest.f307386k;
        sw0.o.f359407a.b(aVar, tVar);
        return tVar.hashCode();
    }
}
