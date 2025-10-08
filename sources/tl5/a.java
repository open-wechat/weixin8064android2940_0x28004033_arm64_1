package tl5;

import bm5.s;
import bm5.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pl5.a1;
import pl5.h0;
import pl5.k0;
import pl5.l0;
import pl5.m0;
import pl5.v0;
import pl5.w;
import pl5.w0;
import pl5.x;
import pl5.y;
import pl5.z0;

/* loaded from: classes14.dex */
public final class a implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final y f365725a;

    public a(y yVar) {
        this.f365725a = yVar;
    }

    @Override // pl5.m0
    public a1 a(l0 l0Var) throws InterruptedException, NumberFormatException {
        boolean z16;
        i iVar = (i) l0Var;
        w0 w0Var = iVar.f365736f;
        w0Var.getClass();
        v0 v0Var = new v0(w0Var);
        w0Var.getClass();
        String strA = w0Var.a("Host");
        k0 k0Var = w0Var.f328656a;
        if (strA == null) {
            v0Var.f328641c.e("Host", ql5.e.k(k0Var, false));
        }
        if (w0Var.a("Connection") == null) {
            v0Var.f328641c.e("Connection", "Keep-Alive");
        }
        if (w0Var.a("Accept-Encoding") == null && w0Var.a("Range") == null) {
            v0Var.f328641c.e("Accept-Encoding", "gzip");
            z16 = true;
        } else {
            z16 = false;
        }
        y yVar = this.f365725a;
        ((x) yVar).getClass();
        List listEmptyList = Collections.emptyList();
        if (!listEmptyList.isEmpty()) {
            StringBuilder sb6 = new StringBuilder();
            int size = listEmptyList.size();
            for (int i16 = 0; i16 < size; i16++) {
                if (i16 > 0) {
                    sb6.append("; ");
                }
                w wVar = (w) listEmptyList.get(i16);
                sb6.append(wVar.f328647a);
                sb6.append('=');
                sb6.append(wVar.f328648b);
            }
            v0Var.f328641c.e("Cookie", sb6.toString());
        }
        if (w0Var.a("User-Agent") == null) {
            v0Var.f328641c.e("User-Agent", "okhttp/3.12.13");
        }
        a1 a1VarA = iVar.a(v0Var.a(), iVar.f365732b, iVar.f365733c, iVar.f365734d);
        g.d(yVar, k0Var, a1VarA.f328435i);
        z0 z0Var = new z0(a1VarA);
        z0Var.f328666a = w0Var;
        if (z16 && "gzip".equalsIgnoreCase(a1VarA.b("Content-Encoding")) && g.b(a1VarA)) {
            s sVar = new s(a1VarA.f328436m.c());
            h0 h0VarE = a1VarA.f328435i.e();
            h0VarE.d("Content-Encoding");
            h0VarE.d("Content-Length");
            ArrayList arrayList = (ArrayList) h0VarE.f328477a;
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            h0 h0Var = new h0();
            Collections.addAll(h0Var.f328477a, strArr);
            z0Var.f328671f = h0Var;
            z0Var.f328672g = new j(a1VarA.b("Content-Type"), -1L, v.b(sVar));
        }
        return z0Var.a();
    }
}
