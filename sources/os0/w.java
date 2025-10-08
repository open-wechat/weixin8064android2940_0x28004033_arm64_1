package os0;

import com.tencent.maas.model.MJMusicInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f322069d;

    /* renamed from: e */
    public final /* synthetic */ MJMusicInfo f322070e;

    public w(x xVar, MJMusicInfo mJMusicInfo) {
        this.f322069d = xVar;
        this.f322070e = mJMusicInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MJMusicInfo mJMusicInfo;
        Object next;
        x xVar = this.f322069d;
        List list = (List) xVar.f322077c.getValue();
        MJMusicInfo mJMusicInfo2 = this.f322070e;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((MJMusicInfo) next).getMusicID(), mJMusicInfo2.getMusicID())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            mJMusicInfo = (MJMusicInfo) next;
        } else {
            mJMusicInfo = null;
        }
        if (mJMusicInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "updateMusicInfo: insert other music", null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(mJMusicInfo2);
            List list2 = (List) xVar.f322077c.getValue();
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            androidx.lifecycle.j0 j0Var = xVar.f322075a;
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (hashSet.add(((MJMusicInfo) obj).getMusicID())) {
                    arrayList2.add(obj);
                }
            }
            j0Var.postValue(arrayList2);
        }
        xVar.f322076b.setValue(mJMusicInfo2);
    }
}
