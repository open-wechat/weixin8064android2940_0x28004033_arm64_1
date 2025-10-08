package sw0;

import android.os.Parcel;
import android.util.Base64;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.api.ISubscribeMsgService$Companion$SubscribeMsgListWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f359391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f359392e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f359393f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f359394g;

    public f(int i16, String str, List list, boolean z16) {
        this.f359391d = i16;
        this.f359392e = str;
        this.f359393f = list;
        this.f359394g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        h hVar = h.f359397a;
        int i16 = this.f359391d;
        Integer numValueOf = Integer.valueOf(i16);
        List list = this.f359393f;
        Integer numValueOf2 = Integer.valueOf(list.size());
        boolean z16 = this.f359394g;
        Boolean boolValueOf = Boolean.valueOf(z16);
        String str2 = this.f359392e;
        m2.j("MicroMsg.BrandSubscribeStorageManager", "saveSubscribeMsgList bizUsername: %s, scene: %d, size: %d, isOpened: %b", str2, numValueOf, numValueOf2, boolValueOf);
        if (i16 == 1) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((SubscribeMsgTmpItem) it.next()).f67690p = true;
            }
        }
        r4 r4VarH = r4.H(hVar.c());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        ISubscribeMsgService$Companion$SubscribeMsgListWrapper iSubscribeMsgService$Companion$SubscribeMsgListWrapperD = hVar.d(str2);
        List<SubscribeMsgTmpItem> list2 = iSubscribeMsgService$Companion$SubscribeMsgListWrapperD != null ? iSubscribeMsgService$Companion$SubscribeMsgListWrapperD.f67712d : null;
        ArrayList arrayList2 = new ArrayList();
        if (list2 != null) {
            for (SubscribeMsgTmpItem subscribeMsgTmpItem : list2) {
                Iterator it5 = arrayList.iterator();
                boolean z17 = false;
                while (it5.hasNext()) {
                    SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) it5.next();
                    subscribeMsgTmpItem2.f67690p = i16 == 1;
                    if (subscribeMsgTmpItem == null || (str = subscribeMsgTmpItem.f67683f) == null) {
                        str = "";
                    }
                    if (kotlin.jvm.internal.o.b(str, subscribeMsgTmpItem2.f67683f)) {
                        z17 = true;
                    }
                }
                if (!z17 && subscribeMsgTmpItem != null && !subscribeMsgTmpItem.f67690p) {
                    arrayList2.add(subscribeMsgTmpItem);
                }
            }
        }
        arrayList2.addAll(arrayList);
        ISubscribeMsgService$Companion$SubscribeMsgListWrapper iSubscribeMsgService$Companion$SubscribeMsgListWrapper = new ISubscribeMsgService$Companion$SubscribeMsgListWrapper(arrayList2, z16);
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
        iSubscribeMsgService$Companion$SubscribeMsgListWrapper.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        String strEncodeToString = Base64.encodeToString(bArrMarshall, 0);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        r4VarH.putString(str2, strEncodeToString);
        if (x3.e()) {
            hVar.e(str2, arrayList2);
        } else {
            x3.h(new g(str2, arrayList2));
        }
        hVar.g(str2, z16);
    }
}
