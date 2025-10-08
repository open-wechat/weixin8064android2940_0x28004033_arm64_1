package a54;

import android.graphics.Bitmap;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.pluginsdk.ui.q1;
import com.tencent.mm.pluginsdk.ui.t1;
import com.tencent.mm.storage.d3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import oe2.o1;
import pp2.f5;

/* loaded from: classes9.dex */
public class s implements p1, q1 {

    /* renamed from: d */
    public final List f1287d = new ArrayList();

    /* renamed from: e */
    public final p1 f1288e;

    public s(p1 p1Var) {
        this.f1288e = p1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap A6() {
        return this.f1288e.A6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.pluginsdk.ui.p1
    public void Q4(t1 t1Var) {
        if (t1Var instanceof rt.e0) {
            Pair pairB = b(t1Var.f180886m);
            boolean zBooleanValue = ((Boolean) pairB.second).booleanValue();
            String str = (String) pairB.first;
            if (!zBooleanValue) {
                t1Var.f180888o = new r(this, str, t1Var);
                this.f1288e.Q4(t1Var);
            } else {
                ((ArrayList) this.f1287d).add(new WeakReference((rt.e0) t1Var));
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.q1
    public boolean a(String str) {
        return !d3.x4(str);
    }

    public final Pair b(String str) {
        return d3.x4(str) ? new Pair(str, Boolean.TRUE) : new Pair(str, Boolean.FALSE);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e0(String str) {
        Pair pairB = b(str);
        if (((Boolean) pairB.second).booleanValue()) {
            return e9(str, 0, 0, 0);
        }
        return this.f1288e.e0((String) pairB.first);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e9(String str, int i16, int i17, int i18) {
        Pair pairB = b(str);
        String str2 = (String) pairB.first;
        if (!((Boolean) pairB.second).booleanValue()) {
            return this.f1288e.e9(str2, i16, i17, i18);
        }
        b64.r rVarDa = ((b54.x) n0.c(b54.x.class)).da(str);
        if (rVarDa == null) {
            return null;
        }
        String str3 = rVarDa.field_smallHeadImgUrl;
        oe2.p1 p1Var = oe2.p1.f319052a;
        ij0.i iVarH = p1Var.h(o1.f319033o);
        fj0.d dVarL = p1Var.l();
        ((f5) n0.c(f5.class)).getClass();
        gj0.c cVarA = dVarL.a(new oe2.w(str3, f40.W));
        cVarA.h(iVarH);
        Bitmap bitmap = (Bitmap) cVarA.e();
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        cVarA.f247285d = new q(this, str);
        cVarA.a();
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap loadBitmap(String str) {
        Pair pairB = b(str);
        if (((Boolean) pairB.second).booleanValue()) {
            return e9(str, 0, 0, 0);
        }
        return this.f1288e.loadBitmap((String) pairB.first);
    }
}
