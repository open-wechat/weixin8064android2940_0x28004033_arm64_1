package sw0;

import android.os.Parcel;
import android.util.Base64;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.api.ISubscribeMsgService$Companion$SubscribeMsgListWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ph5.n0;
import rd5.t0;
import rg0.j1;

/* loaded from: classes13.dex */
public final class h implements a {

    /* renamed from: a */
    public static final h f359397a = new h();

    /* renamed from: b */
    public static final HashMap f359398b = new HashMap();

    /* renamed from: c */
    public static final HashMap f359399c = new HashMap();

    public void a() {
        m2.j("MicroMsg.BrandSubscribeStorageManager", "SubscribeMsg clearStorage", null);
        r4.H(c()).clear();
    }

    public final void b(String str, List list, boolean z16, boolean z17, boolean z18, boolean z19) {
        boolean z26;
        r4 r4VarH = r4.H(c());
        ISubscribeMsgService$Companion$SubscribeMsgListWrapper iSubscribeMsgService$Companion$SubscribeMsgListWrapperD = d(str);
        List<SubscribeMsgTmpItem> list2 = iSubscribeMsgService$Companion$SubscribeMsgListWrapperD != null ? iSubscribeMsgService$Companion$SubscribeMsgListWrapperD.f67712d : null;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it.next();
                if (list2 != null) {
                    z26 = false;
                    for (SubscribeMsgTmpItem subscribeMsgTmpItem2 : list2) {
                        if (subscribeMsgTmpItem2.f67683f.equals(subscribeMsgTmpItem.f67683f)) {
                            if (z17) {
                                subscribeMsgTmpItem2.f67687m = subscribeMsgTmpItem.f67687m;
                                subscribeMsgTmpItem2.f67695u = subscribeMsgTmpItem.f67695u;
                                subscribeMsgTmpItem2.f67694t = subscribeMsgTmpItem.f67694t;
                                subscribeMsgTmpItem2.f67698x = subscribeMsgTmpItem.f67698x;
                                subscribeMsgTmpItem2.f67697w = subscribeMsgTmpItem.f67697w;
                            }
                            if (z19) {
                                m2.j("MicroMsg.BrandSubscribeStorageManager", "doSaveSubscribeStatus timestamp: %s", Long.valueOf(subscribeMsgTmpItem.f67689o));
                                subscribeMsgTmpItem2.f67689o = subscribeMsgTmpItem.f67689o;
                            }
                            z26 = true;
                        }
                    }
                } else {
                    z26 = false;
                }
                if (!z26) {
                    arrayList.add(subscribeMsgTmpItem);
                }
            }
        }
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        m2.j("MicroMsg.BrandSubscribeStorageManager", "saveSubscribeMsgUiStatus finalList: %d, switchOpen: %b, needUpateSwitchOpen: %b", Integer.valueOf(arrayList.size()), Boolean.valueOf(z16), Boolean.valueOf(z18));
        ISubscribeMsgService$Companion$SubscribeMsgListWrapper iSubscribeMsgService$Companion$SubscribeMsgListWrapper = new ISubscribeMsgService$Companion$SubscribeMsgListWrapper(arrayList, z18 ? z16 : iSubscribeMsgService$Companion$SubscribeMsgListWrapperD != null ? iSubscribeMsgService$Companion$SubscribeMsgListWrapperD.f67713e : false);
        Parcel parcelObtain = Parcel.obtain();
        kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
        iSubscribeMsgService$Companion$SubscribeMsgListWrapper.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        String strEncodeToString = Base64.encodeToString(bArrMarshall, 0);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        r4VarH.putString(str, strEncodeToString);
        d dVar = new d(list, z18, str, z16, z17, z19);
        if (x3.e()) {
            dVar.invoke();
        } else {
            ((t0) t0.f344539d).B(new e(dVar));
        }
    }

    public final String c() {
        return j1.b().j() + "_subscribe_msg_storage";
    }

    public ISubscribeMsgService$Companion$SubscribeMsgListWrapper d(String bizUsername) {
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        r4 r4VarH = r4.H(c());
        try {
            String string = r4VarH.getString(bizUsername, null);
            if (string == null) {
                return null;
            }
            mw0.f creator = ISubscribeMsgService$Companion$SubscribeMsgListWrapper.CREATOR;
            kotlin.jvm.internal.o.g(creator, "creator");
            byte[] bArrDecode = Base64.decode(string, 0);
            Parcel parcelObtain = Parcel.obtain();
            kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
            parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
            parcelObtain.setDataPosition(0);
            Object objCreateFromParcel = creator.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            ISubscribeMsgService$Companion$SubscribeMsgListWrapper iSubscribeMsgService$Companion$SubscribeMsgListWrapper = (ISubscribeMsgService$Companion$SubscribeMsgListWrapper) objCreateFromParcel;
            List listT0 = n0.T0(n0.T(iSubscribeMsgService$Companion$SubscribeMsgListWrapper.f67712d));
            iSubscribeMsgService$Companion$SubscribeMsgListWrapper.f67712d = listT0;
            if (x3.e()) {
                e(bizUsername, listT0);
            } else {
                x3.h(new g(bizUsername, listT0));
            }
            g(bizUsername, iSubscribeMsgService$Companion$SubscribeMsgListWrapper.f67713e);
            return iSubscribeMsgService$Companion$SubscribeMsgListWrapper;
        } catch (Exception unused) {
            r4VarH.putString(bizUsername, null);
            return null;
        }
    }

    public final void e(String str, List list) {
        Iterator it = ((ArrayList) n0.T(list)).iterator();
        while (it.hasNext()) {
            SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it.next();
            f359398b.put(str + subscribeMsgTmpItem.f67683f, subscribeMsgTmpItem);
        }
    }

    public void f(String bizUsername, List list, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        Object[] objArr = new Object[5];
        objArr[0] = bizUsername;
        objArr[1] = list != null ? Integer.valueOf(list.size()) : null;
        objArr[2] = Boolean.valueOf(z16);
        objArr[3] = Boolean.valueOf(z17);
        objArr[4] = Boolean.valueOf(z18);
        m2.j("MicroMsg.BrandSubscribeStorageManager", "saveSubscribeMsgSubscribeStatus bizUsername: %s, size: %s, switchOpened: %b, needUpdateSwitchOpen: %b, needUpdateTimestamp: %b", objArr);
        b(bizUsername, list, z16, true, z17, z18);
    }

    public final void g(String str, boolean z16) {
        m2.j("MicroMsg.BrandSubscribeStorageManager", "updateSwitchOpen: %b", Boolean.valueOf(z16));
        f359399c.put(str, Boolean.valueOf(z16));
    }
}
