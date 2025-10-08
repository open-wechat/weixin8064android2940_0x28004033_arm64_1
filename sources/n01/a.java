package n01;

import com.tencent.mm.sdk.platformtools.m2;
import ry2.b;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: a */
    public ry2.a f307910a = new ry2.a();

    public void a(b bVar) {
        String str = bVar.f350664e;
        if (str == null || !str.equals("0")) {
            String str2 = bVar.f350664e;
            if (str2 != null && str2.equals("1")) {
                bVar.f350666g = bVar.f350665f;
                bVar.f350665f = "";
                bVar.f350671o = "";
                bVar.f350667h = "";
                bVar.f350668i = "";
                bVar.f350669m = "";
                bVar.f350674r = "";
                this.f307910a.f350662d.add(bVar);
            }
        } else {
            bVar.f350666g = "";
            bVar.f350672p = "";
            bVar.f350673q = "";
            this.f307910a.f350662d.add(bVar);
        }
        m2.j("MicroMsg.InvoiceMgr", "type is error..", null);
    }
}
