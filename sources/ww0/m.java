package ww0;

import android.text.TextUtils;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f417756a = new m();

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String userName, SubscribeMsgSettingData data, c65.b bVar, di5.l receiver) {
        Object next;
        o.g(userName, "userName");
        o.g(data, "data");
        o.g(receiver, "receiver");
        nw0.c cVar = nw0.d.f314847a;
        ArrayList arrayList = new ArrayList();
        Iterator it = data.f67716f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) it.next();
            Iterator it5 = data.f67718h.f67665h.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it5.next();
                    if (TextUtils.equals(((SubscribeMsgTmpItem) next).f67683f, subscribeMsgTmpItem.f67683f)) {
                        break;
                    }
                }
            }
            SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) next;
            if (subscribeMsgTmpItem2 != null) {
                if ((subscribeMsgTmpItem2.f67687m == subscribeMsgTmpItem.f67687m && subscribeMsgTmpItem2.f67695u == subscribeMsgTmpItem.f67695u && subscribeMsgTmpItem2.f67698x == subscribeMsgTmpItem.f67698x) ? false : true) {
                    arrayList.add(subscribeMsgTmpItem);
                }
            }
        }
        l lVar = new l(receiver, userName);
        if (bVar != null) {
            j jVar = new j();
            jVar.f417751d = lVar;
            bVar.keep(jVar);
            lVar = jVar;
        }
        cVar.c(userName, "", data.f67715e, lVar, arrayList, 1, new byte[0], (384 & 128) != 0 ? null : null, (384 & 256) != 0 ? "" : null).a(nw0.b.f314845a);
    }

    public final void b(String userName, SubscribeMsgSettingData data, di5.l receiver) {
        o.g(userName, "userName");
        o.g(data, "data");
        o.g(receiver, "receiver");
        a(userName, data, null, receiver);
    }
}
