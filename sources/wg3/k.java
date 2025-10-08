package wg3;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.LinkedList;
import rg0.j1;
import xg3.o1;
import xg3.x0;

/* loaded from: classes4.dex */
public class k implements com.tencent.mm.ipcinvoker.j, u0 {

    /* renamed from: d */
    public r f391903d;

    /* renamed from: e */
    public long f391904e;

    /* renamed from: f */
    public final ArrayList f391905f = new ArrayList();

    /* renamed from: g */
    public final ArrayList f391906g = new ArrayList();

    /* renamed from: h */
    public final ArrayList f391907h = new ArrayList();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        this.f391903d = rVar;
        long jT = j1.u().d().t(y2.USERINFO_XMAIL_SYNC_CONTACT_KEY_LONG_SYNC, 0L);
        this.f391904e = jT;
        j1.d().g(new zg3.f(jT));
        j1.d().a(14418, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.SyncMailAddrTask", "search mail, errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        zg3.f fVar = (zg3.f) n1Var;
        if (fVar.f444715f != this.f391904e) {
            m2.s("MicroMsg.SyncMailAddrTask", "not my scene, ignore", null);
            return;
        }
        ArrayList<? extends Parcelable> arrayList = this.f391907h;
        ArrayList<? extends Parcelable> arrayList2 = this.f391906g;
        ArrayList<? extends Parcelable> arrayList3 = this.f391905f;
        if (i16 == 0 && i17 == 0) {
            LinkedList<x0> linkedList = ((o1) fVar.f444713d.f66621b.f66604a).f423496d;
            if (!linkedList.isEmpty()) {
                for (x0 x0Var : linkedList) {
                    Bundle bundle = new Bundle();
                    bundle.putString(oa.b.ITEM_NAME, x0Var.f423538d);
                    bundle.putString("item_addr", x0Var.f423539e);
                    arrayList3.add(bundle);
                }
            }
            LinkedList<x0> linkedList2 = ((o1) fVar.f444713d.f66621b.f66604a).f423497e;
            if (!linkedList2.isEmpty()) {
                for (x0 x0Var2 : linkedList2) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(oa.b.ITEM_NAME, x0Var2.f423538d);
                    bundle2.putString("item_addr", x0Var2.f423539e);
                    arrayList2.add(bundle2);
                }
            }
            LinkedList<x0> linkedList3 = ((o1) fVar.f444713d.f66621b.f66604a).f423498f;
            if (!linkedList3.isEmpty()) {
                for (x0 x0Var3 : linkedList3) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(oa.b.ITEM_NAME, x0Var3.f423538d);
                    bundle3.putString("item_addr", x0Var3.f423539e);
                    arrayList.add(bundle3);
                }
            }
            com.tencent.mm.protobuf.f fVar2 = fVar.f444713d.f66621b.f66604a;
            if (((o1) fVar2).f423500h) {
                long j16 = ((o1) fVar2).f423499g;
                this.f391904e = j16;
                j1.d().g(new zg3.f(j16));
                return;
            }
        }
        Bundle bundle4 = new Bundle();
        bundle4.putInt("err_type", i16);
        bundle4.putInt("err_code", i17);
        bundle4.putString("err_msg", str);
        bundle4.putParcelableArrayList("sync_add_list", arrayList3);
        bundle4.putParcelableArrayList("sync_update_list", arrayList2);
        bundle4.putParcelableArrayList("sync_delete_list", arrayList);
        bundle4.putLong("last_sync_key", this.f391904e);
        r rVar = this.f391903d;
        if (rVar != null) {
            rVar.a(bundle4);
        }
    }
}
