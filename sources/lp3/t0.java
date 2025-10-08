package lp3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class t0 implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final int f299154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f299155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f299156f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f299157g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x0 f299158h;

    public t0(x0 x0Var, int i16, List list, LinkedList linkedList, long j16) {
        this.f299158h = x0Var;
        this.f299155e = list;
        this.f299156f = linkedList;
        this.f299157g = j16;
        this.f299154d = i16;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        boolean z16;
        List list = uVar.f233130e;
        if (list == null || list.size() <= 0) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(this.f299155e == null);
            m2.e("MicroMsg.UnfamiliarContactEngine", "[getSameChatInfoTask] list is null? %s ", objArr);
        } else {
            fs2.w wVar = (fs2.w) list.get(0);
            Object obj = wVar.f233155o;
            if (obj == null || !(obj instanceof HashMap)) {
                Object[] objArr2 = new Object[2];
                objArr2[0] = Boolean.valueOf(obj == null);
                objArr2[1] = Boolean.valueOf(wVar.f233155o instanceof HashMap);
                m2.e("MicroMsg.UnfamiliarContactEngine", "[getSameChatInfoTask] is null?%s is instanceof List", objArr2);
            } else {
                HashMap map = (HashMap) obj;
                synchronized (this.f299158h.f299179f) {
                    for (String str : this.f299155e) {
                        if (map.containsKey(str)) {
                            Iterator it = ((List) map.get(str)).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((fs2.w) it.next()).f233144d < 100) {
                                        z16 = true;
                                        break;
                                    }
                                } else {
                                    z16 = false;
                                    break;
                                }
                            }
                            if (!z16) {
                                this.f299158h.f299182i.add(str);
                            }
                        } else {
                            this.f299158h.f299182i.add(str);
                        }
                    }
                }
            }
        }
        if (this.f299154d < this.f299156f.size()) {
            this.f299158h.a(this.f299156f, this.f299154d);
        } else {
            m2.j("MicroMsg.UnfamiliarContactEngine", "[getSameChatInfoTask] finish all load! userNames.size:%s cost:%sms", Integer.valueOf(this.f299156f.size()), Long.valueOf(System.currentTimeMillis() - this.f299157g));
            this.f299158h.f299177d.countDown();
        }
    }
}
