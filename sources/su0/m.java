package su0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.y7;

/* loaded from: classes7.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f359003d;

    /* renamed from: e */
    public final /* synthetic */ String f359004e;

    /* renamed from: f */
    public final /* synthetic */ boolean f359005f;

    /* renamed from: g */
    public final /* synthetic */ n f359006g;

    public m(n nVar, String str, String str2, boolean z16) {
        this.f359006g = nVar;
        this.f359003d = str;
        this.f359004e = str2;
        this.f359005f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        LinkedList linkedList2;
        Object[] objArr = new Object[2];
        String str = this.f359003d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        String str2 = this.f359004e;
        if (str2 == null) {
            str2 = "";
        }
        objArr[1] = str2;
        m2.j("MicroMsg.GetContactService", "callback user:%s alias:%s", objArr);
        synchronized (this) {
            linkedList = (LinkedList) ((HashMap) this.f359006g.f359007d.f358983c).remove(this.f359003d);
            if (x8.K0(this.f359004e)) {
                linkedList2 = null;
            } else {
                linkedList2 = (LinkedList) ((HashMap) this.f359006g.f359007d.f358983c).remove(this.f359004e);
            }
        }
        if (linkedList != null) {
            Object[] objArr2 = new Object[2];
            String str3 = this.f359003d;
            if (str3 == null) {
                str3 = "";
            }
            objArr2[0] = str3;
            objArr2[1] = Integer.valueOf(linkedList.size());
            m2.j("MicroMsg.GetContactService", "callback userCallbackContainer user:%s size:%s", objArr2);
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((y7) it.next()).a(this.f359003d, this.f359005f);
            }
        }
        if (linkedList2 != null) {
            Object[] objArr3 = new Object[2];
            String str4 = this.f359003d;
            if (str4 == null) {
                str4 = "";
            }
            objArr3[0] = str4;
            objArr3[1] = Integer.valueOf(linkedList2.size());
            m2.j("MicroMsg.GetContactService", "callback aliasCallbackContainer user:%s size:%s", objArr3);
            Iterator it5 = linkedList2.iterator();
            while (it5.hasNext()) {
                ((y7) it5.next()).a(this.f359003d, this.f359005f);
            }
        }
    }
}
