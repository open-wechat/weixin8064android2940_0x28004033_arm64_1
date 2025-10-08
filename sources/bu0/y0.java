package bu0;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.a10;
import wq4.yo5;

/* loaded from: classes7.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yo5 f17994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f17995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f17996f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f17997g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a1 f17998h;

    public y0(a1 a1Var, yo5 yo5Var, String str, i8 i8Var, int i16) {
        this.f17998h = a1Var;
        this.f17994d = yo5Var;
        this.f17995e = str;
        this.f17996f = i8Var;
        this.f17997g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17998h.e(this.f17994d, this.f17995e);
        i8 i8Var = this.f17996f;
        if (i8Var == null || !i8Var.w2()) {
            this.f17998h.b(this.f17995e, 10, 0, 0.0f, 0.0f, 0, null, this.f17997g, this.f17994d, null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var.getMsgId(), i8Var.j()).f347349i;
        if (x8.L0(linkedList2)) {
            this.f17998h.b(this.f17995e, 10, 0, 0.0f, 0.0f, 0, null, this.f17997g, this.f17994d, null);
            return;
        }
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            rn0.q0 q0Var = (rn0.q0) it.next();
            String str = q0Var.f347509e;
            if (!x8.K0(str)) {
                Uri uri = Uri.parse(str);
                try {
                    String queryParameter = uri.getQueryParameter("mid");
                    String queryParameter2 = uri.getQueryParameter("idx");
                    a10 a10Var = new a10();
                    a10Var.f394355d = x8.U(queryParameter, 0L);
                    a10Var.f394356e = x8.O(queryParameter2, 0);
                    a10Var.f394357f = q0Var.f347524v;
                    a10Var.f394358g = q0Var.f347521s;
                    linkedList.add(a10Var);
                } catch (UnsupportedOperationException e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ReportLocation", "UnsupportedOperationException %s", e16.getMessage());
                }
            }
        }
        this.f17998h.b(this.f17995e, 10, 0, 0.0f, 0.0f, 0, linkedList, this.f17997g, this.f17994d, null);
    }
}
