package en0;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import oy1.e;
import s63.d;
import vn.w0;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    public final int f222178a;

    /* renamed from: b */
    public final boolean f222179b;

    /* renamed from: c */
    public final int f222180c;

    /* renamed from: d */
    public final String f222181d;

    /* renamed from: e */
    public final List f222182e;

    public a(Context context) {
        o.g(context, "context");
        this.f222178a = d.o(context) / 1024;
        this.f222179b = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_multi_record, true);
        this.f222180c = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multi_record_ram_enable, 5000);
        String blackModelList = ((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_multi_record_model_black, "", true);
        this.f222181d = blackModelList;
        o.f(blackModelList, "blackModelList");
        this.f222182e = wk5.n0.a0(blackModelList, new char[]{';'}, false, 0, 6, null);
    }

    public final boolean a() {
        Iterator it = this.f222182e.iterator();
        while (it.hasNext()) {
            if (o.b((String) it.next(), w0.m())) {
                m2.j("MicroMsg.DaemonChecker", "disable by blackModelList Build.MODEL:".concat(w0.m()), null);
                return false;
            }
        }
        int i16 = this.f222180c;
        int i17 = this.f222178a;
        if (i17 >= i16) {
            return true;
        }
        m2.j("MicroMsg.DaemonChecker", "disable by lower ram:" + i17 + "  config:" + i16, null);
        return false;
    }
}
