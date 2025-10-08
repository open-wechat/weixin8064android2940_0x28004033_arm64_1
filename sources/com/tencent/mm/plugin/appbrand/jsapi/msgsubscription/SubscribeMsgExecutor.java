package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/msgsubscription/SubscribeMsgExecutor;", "Lcom/tencent/mm/plugin/appbrand/jsapi/msgsubscription/ISubscribeMsgCGIExecutor;", "com/tencent/mm/plugin/appbrand/jsapi/msgsubscription/u", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class SubscribeMsgExecutor implements ISubscribeMsgCGIExecutor {
    public static final Parcelable.Creator<SubscribeMsgExecutor> CREATOR = new t();

    /* renamed from: d, reason: collision with root package name */
    public final String f77454d;

    /* renamed from: e, reason: collision with root package name */
    public SubscribeMsgRequestDialogUiData f77455e;

    /* renamed from: f, reason: collision with root package name */
    public u f77456f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f77457g;

    /* renamed from: h, reason: collision with root package name */
    public final List f77458h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public ww0.a f77459i = c.f77465a;

    public SubscribeMsgExecutor(String str) {
        this.f77454d = str;
    }

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        u uVar = this.f77456f;
        if (uVar != null) {
            ((r) uVar).f77495a.a(i16, i17, errMsg, subscribeMsgRequestResult);
        }
    }

    public void b(Context context, SubscribeMsgRequestResult result) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(result, "result");
        u uVar = this.f77456f;
        if (uVar != null) {
            r rVar = (r) uVar;
            if (result.f67679y) {
                JsApiRequestSubscribeMessage$SubscribeMsgTask.e(rVar.f77495a, "cancel", null, 0, 6, null);
                return;
            }
            HashMap map = new HashMap();
            for (SubscribeMsgTmpItem subscribeMsgTmpItem : result.f67665h) {
                map.put(subscribeMsgTmpItem.f67683f, subscribeMsgTmpItem.f67691q);
            }
            n nVar = s.f77496g;
            JsApiRequestSubscribeMessage$SubscribeMsgTask jsApiRequestSubscribeMessage$SubscribeMsgTask = rVar.f77495a;
            x xVar = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77448h;
            kotlin.jvm.internal.o.d(xVar);
            s sVar = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77450m;
            kotlin.jvm.internal.o.d(sVar);
            Integer num = jsApiRequestSubscribeMessage$SubscribeMsgTask.f77449i;
            kotlin.jvm.internal.o.d(num);
            nVar.a(xVar, sVar, num.intValue(), "ok", map, 0);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.f77454d);
        dest.writeTypedList(this.f77458h);
        byte[] bArr = this.f77457g;
        dest.writeInt(bArr != null ? bArr.length : 0);
        byte[] bArr2 = this.f77457g;
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        dest.writeByteArray(bArr2);
        dest.writeParcelable(this.f77455e, i16);
    }
}
