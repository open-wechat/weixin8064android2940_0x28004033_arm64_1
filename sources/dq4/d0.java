package dq4;

import com.tencent.mm.autogen.events.RecentlySnsMediaObjEvent;
import com.tencent.mm.pluginsdk.ui.preference.SnsPreference;
import dl.cq;
import java.util.LinkedList;
import wq4.q84;

/* loaded from: classes4.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f215572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsPreference f215573e;

    public d0(SnsPreference snsPreference, String str) {
        this.f215573e = snsPreference;
        this.f215572d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecentlySnsMediaObjEvent recentlySnsMediaObjEvent = new RecentlySnsMediaObjEvent();
        recentlySnsMediaObjEvent.f52006g.f212435a = this.f215572d;
        recentlySnsMediaObjEvent.e();
        LinkedList linkedList = new LinkedList();
        cq cqVar = recentlySnsMediaObjEvent.f52007h;
        q84 q84Var = cqVar.f212508a;
        if (q84Var != null) {
            linkedList.add(q84Var);
        }
        q84 q84Var2 = cqVar.f212509b;
        if (q84Var2 != null) {
            linkedList.add(q84Var2);
        }
        q84 q84Var3 = cqVar.f212510c;
        if (q84Var3 != null) {
            linkedList.add(q84Var3);
        }
        q84 q84Var4 = cqVar.f212511d;
        if (q84Var4 != null) {
            linkedList.add(q84Var4);
        }
        this.f215573e.X.runOnUiThread(new c0(this, linkedList));
    }
}
