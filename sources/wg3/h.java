package wg3;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import xg3.g1;
import xg3.m1;
import xg3.w0;
import xg3.y0;

/* loaded from: classes4.dex */
public class h implements com.tencent.mm.ipcinvoker.j, u0 {

    /* renamed from: d */
    public String f391899d;

    /* renamed from: e */
    public r f391900e;

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        IPCString iPCString = (IPCString) obj;
        m2.j("MicroMsg.ReadMailTask", "read mail  %s", iPCString.f64406d);
        this.f391900e = rVar;
        String str = iPCString.f64406d;
        this.f391899d = str;
        j1.d().g(new zg3.c(str));
        j1.d().a(11312, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.ReadMailTask", "read mail, errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        zg3.c cVar = (zg3.c) n1Var;
        if (!cVar.f444706f.equals(this.f391899d)) {
            m2.s("MicroMsg.ReadMailTask", "not my scene, ignore", null);
            return;
        }
        j1.d().s(11312, this);
        if (this.f391900e != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("err_type", i16);
            bundle.putInt("err_code", i17);
            bundle.putString("err_msg", str);
            bundle.putString("mail_id", this.f391899d);
            if (i16 == 0 && i17 == 0) {
                y0 y0Var = ((g1) cVar.f444704d.f66621b.f66604a).f423446d;
                if (y0Var != null) {
                    bundle.putString("mail_content", y0Var.f423551q);
                    LinkedList linkedList = y0Var.f423552r;
                    if (!linkedList.isEmpty()) {
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            w0 w0Var = (w0) it.next();
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("attach_fileId", w0Var.f423530d);
                            bundle2.putString("attach_key", w0Var.f423535i);
                            bundle2.putString("attach_name", w0Var.f423531e);
                            bundle2.putString("attach_type", w0Var.f423533g);
                            bundle2.putInt("attach_size", w0Var.f423532f);
                            bundle2.putString("attach_download_url", w0Var.f423534h);
                            arrayList.add(bundle2);
                        }
                        bundle.putParcelableArrayList("mail_normal_attach", arrayList);
                    }
                    LinkedList linkedList2 = y0Var.f423553s;
                    if (!linkedList2.isEmpty()) {
                        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                        Iterator it5 = linkedList2.iterator();
                        while (it5.hasNext()) {
                            w0 w0Var2 = (w0) it5.next();
                            Bundle bundle3 = new Bundle();
                            bundle3.putString("attach_fileId", w0Var2.f423530d);
                            bundle3.putString("attach_key", w0Var2.f423535i);
                            bundle3.putString("attach_name", w0Var2.f423531e);
                            bundle3.putString("attach_type", w0Var2.f423533g);
                            bundle3.putInt("attach_size", w0Var2.f423532f);
                            bundle3.putString("attach_download_url", w0Var2.f423534h);
                            arrayList2.add(bundle3);
                        }
                        bundle.putParcelableArrayList("mail_big_attach", arrayList2);
                    }
                }
                m1 m1Var = ((g1) cVar.f444704d.f66621b.f66604a).f423447e;
                if (m1Var != null) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putLong("cookie_xmail_uin", m1Var.f423487d);
                    bundle4.putString("cookie_xmail_skey", m1Var.f423489f);
                    bundle4.putString("cookie_xmail_sid", m1Var.f423488e);
                    bundle.putParcelable("mail_cookie", bundle4);
                }
            }
            this.f391900e.a(bundle);
        }
    }
}
