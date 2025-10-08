package oe2;

import android.graphics.Bitmap;
import android.util.Pair;
import com.tencent.mm.plugin.finder.storage.f40;
import dz0.w6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import pp2.f5;
import pp2.i5;
import pp2.ua;

/* loaded from: classes9.dex */
public class z implements com.tencent.mm.pluginsdk.ui.p1, com.tencent.mm.pluginsdk.ui.q1 {

    /* renamed from: d */
    public final List f319165d = new ArrayList();

    /* renamed from: e */
    public final com.tencent.mm.pluginsdk.ui.p1 f319166e;

    public z(com.tencent.mm.pluginsdk.ui.p1 p1Var) {
        this.f319166e = p1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap A6() {
        return this.f319166e.A6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.pluginsdk.ui.p1
    public void Q4(com.tencent.mm.pluginsdk.ui.t1 t1Var) {
        if (t1Var instanceof rt.e0) {
            String str = t1Var.f180886m;
            boolean z16 = true;
            if (str == null || str.length() == 0) {
                z16 = false;
            } else {
                String[] strArr = b0.f318893f;
                for (int i16 = 0; i16 < 4; i16++) {
                    if (wk5.i0.l(str, strArr[i16], false)) {
                        break;
                    }
                }
                z16 = false;
            }
            if (z16) {
                ((ArrayList) this.f319165d).add(new WeakReference((rt.e0) t1Var));
            } else {
                t1Var.f180888o = new y(this, str, t1Var);
                this.f319166e.Q4(t1Var);
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.q1
    public boolean a(String str) {
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        return !com.tencent.mm.storage.d3.L3(com.tencent.mm.plugin.finder.service.m4.f118706a.h(str));
    }

    public final Pair b(String str) {
        if (!com.tencent.mm.storage.d3.L3(str) && !com.tencent.mm.storage.d3.N3(str) && !com.tencent.mm.storage.d3.M3(str)) {
            ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
            String strH = com.tencent.mm.plugin.finder.service.m4.f118706a.h(str);
            return new Pair(strH, Boolean.valueOf(com.tencent.mm.storage.d3.L3(strH) || com.tencent.mm.storage.d3.N3(strH)));
        }
        return new Pair(str, Boolean.TRUE);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e0(String str) {
        Pair pairB = b(str);
        if (((Boolean) pairB.second).booleanValue()) {
            return e9(str, 0, 0, 0);
        }
        return this.f319166e.e0((String) pairB.first);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e9(String str, int i16, int i17, int i18) {
        String strH;
        boolean z16 = false;
        if ((str == null || str.length() == 0) || !(com.tencent.mm.storage.d3.L3(str) || com.tencent.mm.storage.d3.N3(str) || com.tencent.mm.storage.d3.M3(str))) {
            ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
            strH = com.tencent.mm.plugin.finder.service.m4.f118706a.h(str);
        } else {
            strH = str;
        }
        if (!(str == null || str.length() == 0)) {
            String[] strArr = b0.f318893f;
            int i19 = 0;
            while (true) {
                if (i19 >= 4) {
                    break;
                }
                if (wk5.i0.l(str, strArr[i19], false)) {
                    z16 = true;
                    break;
                }
                i19++;
            }
        }
        if (!z16) {
            return this.f319166e.e9(strH, i16, i17, i18);
        }
        ua uaVarMa = com.tencent.mm.storage.d3.L3(strH) ? ((com.tencent.mm.plugin.finder.service.t1) ((i5) bv4.n0.c(i5.class))).Ma(strH) : com.tencent.mm.storage.d3.M3(strH) ? ((com.tencent.mm.plugin.finder.service.t1) ((i5) bv4.n0.c(i5.class))).Na(strH) : ((com.tencent.mm.plugin.finder.service.t1) ((i5) bv4.n0.c(i5.class))).Pa(strH);
        if (uaVarMa == null) {
            return null;
        }
        String strI0 = ((b32.s1) uaVarMa).I0();
        boolean zL3 = com.tencent.mm.storage.d3.L3(strH);
        p1 p1Var = p1.f319052a;
        ij0.i iVarH = p1Var.h(zL3 ? o1.f319029h : o1.f319033o);
        gj0.c cVarA = (zL3 ? p1Var.a() : p1Var.l()).a(new w(strI0, f40.W));
        cVarA.h(iVarH);
        Bitmap bitmap = (Bitmap) cVarA.e();
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        cVarA.f247285d = new x(this, str);
        cVarA.a();
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap loadBitmap(String str) {
        Pair pairB = b(str);
        if (((Boolean) pairB.second).booleanValue()) {
            return e9(str, 0, 0, 0);
        }
        return this.f319166e.loadBitmap((String) pairB.first);
    }
}
