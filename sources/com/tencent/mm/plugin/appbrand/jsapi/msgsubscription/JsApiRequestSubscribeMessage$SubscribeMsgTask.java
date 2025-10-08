package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.util.CompatProcessTask;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import rd5.t0;
import rd5.u0;
import wq4.o46;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/msgsubscription/JsApiRequestSubscribeMessage$SubscribeMsgTask", "Lcom/tencent/mm/msgsubscription/util/CompatProcessTask;", "Lnw0/e;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
final class JsApiRequestSubscribeMessage$SubscribeMsgTask extends CompatProcessTask implements nw0.e {
    public static final Parcelable.Creator<JsApiRequestSubscribeMessage$SubscribeMsgTask> CREATOR = new o();

    /* renamed from: e */
    public final String f77445e;

    /* renamed from: f */
    public int f77446f;

    /* renamed from: g */
    public SubscribeMsgRequestResult f77447g;

    /* renamed from: h */
    public final x f77448h;

    /* renamed from: i */
    public final Integer f77449i;

    /* renamed from: m */
    public final s f77450m;

    /* renamed from: n */
    public final GetSubscribeMsgListExecutor f77451n;

    /* renamed from: o */
    public final SubscribeMsgExecutor f77452o;

    /* renamed from: p */
    public boolean f77453p;

    public JsApiRequestSubscribeMessage$SubscribeMsgTask(String username, int i16) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f77445e = username;
        this.f77446f = i16;
        this.f77453p = true;
    }

    public static void e(JsApiRequestSubscribeMessage$SubscribeMsgTask jsApiRequestSubscribeMessage$SubscribeMsgTask, String str, Map map, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            map = null;
        }
        Map map2 = map;
        if ((i17 & 4) != 0) {
            i16 = -1;
        }
        n nVar = s.f77496g;
        x xVar = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77448h;
        kotlin.jvm.internal.o.d(xVar);
        s sVar = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77450m;
        kotlin.jvm.internal.o.d(sVar);
        Integer num = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77449i;
        kotlin.jvm.internal.o.d(num);
        nVar.a(xVar, sVar, num.intValue(), str, map2, i16);
    }

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        m2.j("JsApiRequestSubscribeMessage", "onNetSceneEndCallback errType:" + i16 + " errCode:" + i17 + " errMsg:" + errMsg + " result" + subscribeMsgRequestResult, null);
        this.f77453p = i16 == 0 && i17 == 0;
        this.f77447g = subscribeMsgRequestResult;
        u0 u0Var = t0.f344539d;
        ((t0) u0Var).h(new ww0.f(this), "CompatProcessTask_" + ((String) ((oh5.n) this.f67767d).getValue()));
    }

    @Override // com.tencent.mm.msgsubscription.util.CompatProcessTask
    public void c() {
        SubscribeMsgRequestResult subscribeMsgRequestResult;
        if (!this.f77453p || (subscribeMsgRequestResult = this.f77447g) == null) {
            if (this.f77446f == 0) {
                e(this, "fail:Request list fail", null, 10002, 2, null);
                return;
            } else {
                e(this, "fail:Request subscribe fail", null, CodecError.CONFIG_SURFACE_NULL, 2, null);
                return;
            }
        }
        if (this.f77446f == 0) {
            kotlin.jvm.internal.o.d(subscribeMsgRequestResult);
            if (subscribeMsgRequestResult.f67677w != 0) {
                StringBuilder sb6 = new StringBuilder("fail:");
                SubscribeMsgRequestResult subscribeMsgRequestResult2 = this.f77447g;
                kotlin.jvm.internal.o.d(subscribeMsgRequestResult2);
                sb6.append(subscribeMsgRequestResult2.f67678x);
                String string = sb6.toString();
                SubscribeMsgRequestResult subscribeMsgRequestResult3 = this.f77447g;
                kotlin.jvm.internal.o.d(subscribeMsgRequestResult3);
                e(this, string, null, subscribeMsgRequestResult3.f67677w, 2, null);
                return;
            }
        }
        int i16 = this.f77446f;
        x xVar = this.f77448h;
        if (i16 == 0) {
            GetSubscribeMsgListExecutor getSubscribeMsgListExecutor = this.f77451n;
            if (getSubscribeMsgListExecutor != null) {
                kotlin.jvm.internal.o.d(xVar);
                Context f139119d = xVar.getF139119d();
                kotlin.jvm.internal.o.f(f139119d, "getContext(...)");
                SubscribeMsgRequestResult subscribeMsgRequestResult4 = this.f77447g;
                kotlin.jvm.internal.o.d(subscribeMsgRequestResult4);
                getSubscribeMsgListExecutor.b(f139119d, subscribeMsgRequestResult4);
                return;
            }
            return;
        }
        SubscribeMsgExecutor subscribeMsgExecutor = this.f77452o;
        if (subscribeMsgExecutor != null) {
            kotlin.jvm.internal.o.d(xVar);
            Context f139119d2 = xVar.getF139119d();
            kotlin.jvm.internal.o.f(f139119d2, "getContext(...)");
            SubscribeMsgRequestResult subscribeMsgRequestResult5 = this.f77447g;
            kotlin.jvm.internal.o.d(subscribeMsgRequestResult5);
            subscribeMsgExecutor.b(f139119d2, subscribeMsgRequestResult5);
        }
    }

    @Override // com.tencent.mm.msgsubscription.util.CompatProcessTask
    public void d() {
        if (this.f77446f != 0) {
            SubscribeMsgExecutor subscribeMsgExecutor = this.f77452o;
            if (subscribeMsgExecutor != null) {
                nw0.c cVar = nw0.d.f314847a;
                List templates = subscribeMsgExecutor.f77458h;
                byte[] bArr = subscribeMsgExecutor.f77457g;
                if (bArr == null) {
                    bArr = new byte[0];
                }
                SubscribeMsgRequestDialogUiData subscribeMsgRequestDialogUiData = subscribeMsgExecutor.f77455e;
                String username = subscribeMsgExecutor.f77454d;
                kotlin.jvm.internal.o.g(username, "username");
                kotlin.jvm.internal.o.g(templates, "templates");
                cVar.b(username, "", templates, "", subscribeMsgExecutor, true, bArr, subscribeMsgRequestDialogUiData).a(subscribeMsgExecutor.f77459i);
                return;
            }
            return;
        }
        GetSubscribeMsgListExecutor getSubscribeMsgListExecutor = this.f77451n;
        if (getSubscribeMsgListExecutor != null) {
            String username2 = getSubscribeMsgListExecutor.f77437d;
            kotlin.jvm.internal.o.g(username2, "username");
            List<String> templateIds = getSubscribeMsgListExecutor.f77438e;
            kotlin.jvm.internal.o.g(templateIds, "templateIds");
            nw0.f fVar = new nw0.f(username2, 2);
            fVar.f314853f = getSubscribeMsgListExecutor;
            for (String str : templateIds) {
                List list = fVar.f314851d;
                o46 o46Var = new o46();
                o46Var.f406275d = str;
                ((ArrayList) list).add(o46Var);
            }
            fVar.a(getSubscribeMsgListExecutor.f77441h);
        }
    }

    @Override // com.tencent.mm.msgsubscription.util.CompatProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f77445e);
        parcel.writeInt(this.f77446f);
        parcel.writeParcelable(this.f77447g, i16);
        parcel.writeParcelable(this.f77451n, i16);
        parcel.writeParcelable(this.f77452o, i16);
        parcel.writeInt(this.f77453p ? 1 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JsApiRequestSubscribeMessage$SubscribeMsgTask(String username, String appid, int i16, List tmplIds, int i17, s jsapi, x service, int i18) {
        this(username, i17);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(tmplIds, "tmplIds");
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        kotlin.jvm.internal.o.g(service, "service");
        this.f77450m = jsapi;
        this.f77448h = service;
        this.f77449i = Integer.valueOf(i18);
        c cVar = c.f77465a;
        c.f77466b.put(username, appid);
        q qVar = new q(this);
        GetSubscribeMsgListExecutor getSubscribeMsgListExecutor = new GetSubscribeMsgListExecutor(username, tmplIds, appid, i16);
        getSubscribeMsgListExecutor.f77442i = qVar;
        getSubscribeMsgListExecutor.f77441h = cVar;
        this.f77451n = getSubscribeMsgListExecutor;
        r rVar = new r(this);
        SubscribeMsgExecutor subscribeMsgExecutor = new SubscribeMsgExecutor(username);
        subscribeMsgExecutor.f77456f = rVar;
        subscribeMsgExecutor.f77459i = cVar;
        this.f77452o = subscribeMsgExecutor;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsApiRequestSubscribeMessage$SubscribeMsgTask(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        this(string == null ? "" : string, parcel.readInt());
        this.f77447g = (SubscribeMsgRequestResult) parcel.readParcelable(SubscribeMsgRequestResult.class.getClassLoader());
        GetSubscribeMsgListExecutor getSubscribeMsgListExecutor = (GetSubscribeMsgListExecutor) parcel.readParcelable(GetSubscribeMsgListExecutor.class.getClassLoader());
        this.f77451n = getSubscribeMsgListExecutor;
        SubscribeMsgExecutor subscribeMsgExecutor = (SubscribeMsgExecutor) parcel.readParcelable(SubscribeMsgExecutor.class.getClassLoader());
        this.f77452o = subscribeMsgExecutor;
        kotlin.jvm.internal.o.d(getSubscribeMsgListExecutor);
        kotlin.jvm.internal.o.d(getSubscribeMsgListExecutor);
        getSubscribeMsgListExecutor.f77442i = new q(this);
        kotlin.jvm.internal.o.d(subscribeMsgExecutor);
        subscribeMsgExecutor.f77456f = new r(this);
    }
}
