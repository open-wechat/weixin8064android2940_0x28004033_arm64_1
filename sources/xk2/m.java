package xk2;

import ah0.b0;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.n0;
import rb2.b2;
import rb2.c2;
import vk2.l1;
import wq4.c66;
import wq4.cu2;
import wq4.eq2;
import wq4.f42;
import wq4.g42;

/* loaded from: classes3.dex */
public final class m implements b2 {

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f424448d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final long f424449a;

    /* renamed from: b, reason: collision with root package name */
    public final cu2 f424450b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f424451c;

    public m(long j16, cu2 product, WeakReference rAdapter) {
        o.g(product, "product");
        o.g(rAdapter, "rAdapter");
        this.f424449a = j16;
        this.f424450b = product;
        this.f424451c = rAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rb2.b2
    public void a(c2 cgi, int i16, int i17, String str, g42 resp) {
        LinkedList list;
        o.g(cgi, "cgi");
        o.g(resp, "resp");
        cu2 cu2Var = this.f424450b;
        l lVar = (l) f424448d.get(Long.valueOf(cu2Var.getLong(0)));
        if (lVar != null) {
            lVar.f424447d = false;
        }
        f42 f42Var = cgi.f343945w;
        long j16 = f42Var.getLong(6);
        long j17 = this.f424449a;
        if (j16 != j17) {
            m2.s("ProductRefreshPresenter", "liveId not match: " + f42Var.getLong(6) + " request liveId: " + j17, null);
            return;
        }
        if (i16 != 0 || i17 != 0 || resp.getList(1) == null || (list = resp.getList(1)) == null) {
            return;
        }
        for (c66 c66Var : n0.T(list)) {
            if (c66Var.getInteger(1) == 0 && c66Var.getInteger(0) == 2 && c66Var.getByteString(2) != null) {
                eq2 eq2Var = new eq2();
                com.tencent.mm.protobuf.g byteString = c66Var.getByteString(2);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                if (bArrG != null) {
                    try {
                        eq2Var.parseFrom(bArrG);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
                cu2 cu2Var2 = (cu2) eq2Var.getCustom(0);
                if (cu2Var2 != 0 && cu2Var2.getLong(0) == cu2Var.getLong(0)) {
                    l1 l1Var = (l1) this.f424451c.get();
                    if (l1Var == null) {
                        m2.j("ProductRefreshPresenter", "refreshProduct suc,but adapter is null!", null);
                        return;
                    }
                    l1Var.Q(1, cu2Var2, 5);
                }
                StringBuilder sb6 = new StringBuilder("refreshProduct:");
                sb6.append(b0.b(cu2Var2 != 0 ? cu2Var2 : ""));
                m2.j("ProductRefreshPresenter", sb6.toString(), null);
            }
        }
    }
}
