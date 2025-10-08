package bc3;

import bv4.n0;
import com.tencent.wechat.aff.newlife.AffNewLifeSyncManager;
import com.tencent.wechat.aff.newlife.FinderCmdItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import ph5.d0;
import wb3.v;
import wq4.mo3;
import wq4.ms0;
import wq4.o61;

/* loaded from: classes9.dex */
public final class j implements p12.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f14167a;

    public j(m mVar) {
        this.f14167a = mVar;
    }

    @Override // p12.a
    public int a() {
        return 3930;
    }

    @Override // p12.a
    public void b(int i16, int i17, String str, mo3 mo3Var, JSONObject reportExt) {
        o61 resp = (o61) mo3Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(reportExt, "reportExt");
        this.f14167a.I3(4, 1006, 3, false, null);
        if (((v) ((f60.v) n0.c(f60.v.class))).aa()) {
            AffNewLifeSyncManager affNewLifeSyncManager = AffNewLifeSyncManager.getInstance();
            LinkedList list = resp.getList(3);
            kotlin.jvm.internal.o.f(list, "getCmdList(...)");
            ArrayList arrayList = new ArrayList(d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new FinderCmdItem().parseFrom(((ms0) it.next()).toByteArray()));
            }
            affNewLifeSyncManager.dispatchHandleCmdItem(new ArrayList<>(arrayList), 1006);
        }
    }

    @Override // p12.a
    public void c(int i16, int i17, String str, mo3 mo3Var, JSONObject reportExt) {
        o61 resp = (o61) mo3Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(reportExt, "reportExt");
    }
}
