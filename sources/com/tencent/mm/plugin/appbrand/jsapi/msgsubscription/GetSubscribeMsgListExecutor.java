package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import uw0.a1;
import uw0.p1;
import uw0.q0;
import uw0.z0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/msgsubscription/GetSubscribeMsgListExecutor;", "Lcom/tencent/mm/plugin/appbrand/jsapi/msgsubscription/ISubscribeMsgCGIExecutor;", "com/tencent/mm/plugin/appbrand/jsapi/msgsubscription/e", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class GetSubscribeMsgListExecutor implements ISubscribeMsgCGIExecutor {
    public static final Parcelable.Creator<GetSubscribeMsgListExecutor> CREATOR = new d();

    /* renamed from: d, reason: collision with root package name */
    public final String f77437d;

    /* renamed from: e, reason: collision with root package name */
    public final List f77438e;

    /* renamed from: f, reason: collision with root package name */
    public final String f77439f;

    /* renamed from: g, reason: collision with root package name */
    public final int f77440g;

    /* renamed from: h, reason: collision with root package name */
    public ww0.a f77441h = c.f77465a;

    /* renamed from: i, reason: collision with root package name */
    public e f77442i;

    /* renamed from: m, reason: collision with root package name */
    public p1 f77443m;

    /* renamed from: n, reason: collision with root package name */
    public le1.j f77444n;

    public GetSubscribeMsgListExecutor(String str, List list, String str2, int i16) {
        this.f77437d = str;
        this.f77438e = list;
        this.f77439f = str2;
        this.f77440g = i16;
    }

    @Override // nw0.e
    public void a(int i16, int i17, String errMsg, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        e eVar = this.f77442i;
        if (eVar != null) {
            ((q) eVar).f77494a.a(i16, i17, errMsg, subscribeMsgRequestResult);
        }
    }

    public void b(Context context, SubscribeMsgRequestResult result) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(result, "result");
        ArrayList arrayList = result.f67665h;
        if (arrayList.size() == 0) {
            e eVar = this.f77442i;
            if (eVar != null) {
                ((q) eVar).a(this.f77437d, arrayList, null);
                return;
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it.next();
            if (subscribeMsgTmpItem.f67694t) {
                arrayList2.add(new a1(subscribeMsgTmpItem.f67685h == 1, subscribeMsgTmpItem.f67682e, subscribeMsgTmpItem.f67686i, subscribeMsgTmpItem.f67683f, subscribeMsgTmpItem.f67696v, subscribeMsgTmpItem.f67684g));
            } else if (subscribeMsgTmpItem.f67697w) {
                arrayList2.add(new z0(subscribeMsgTmpItem.f67685h == 1, subscribeMsgTmpItem.f67682e, subscribeMsgTmpItem.f67686i, subscribeMsgTmpItem.f67683f, subscribeMsgTmpItem.f67698x, subscribeMsgTmpItem.f67684g));
            } else {
                arrayList2.add(new q0(subscribeMsgTmpItem.f67685h == 1, subscribeMsgTmpItem.f67682e, subscribeMsgTmpItem.f67686i, subscribeMsgTmpItem.f67683f, subscribeMsgTmpItem.f67684g));
            }
        }
        boolean z16 = result.f67673s == 1;
        if (z16) {
            ((q0) arrayList2.get(0)).f376372a = true;
        }
        x3.h(new i(context, arrayList2, this, z16, arrayList2.size() == 1 && (arrayList2.get(0) instanceof a1), result, ((SubscribeMsgTmpItem) arrayList.get(0)).f67684g, new LinkedHashMap()));
    }

    public final p1 c() {
        p1 p1Var = this.f77443m;
        if (p1Var != null) {
            return p1Var;
        }
        kotlin.jvm.internal.o.o("subscribeMsgRequestDialog");
        throw null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.f77437d);
        dest.writeStringList(this.f77438e);
        dest.writeString(this.f77439f);
        dest.writeInt(this.f77440g);
    }
}
