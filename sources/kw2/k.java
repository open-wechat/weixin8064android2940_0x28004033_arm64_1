package kw2;

import android.graphics.Bitmap;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.pluginsdk.ui.q1;
import com.tencent.mm.pluginsdk.ui.t1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import dw2.y;
import hw2.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import rt.e0;

/* loaded from: classes9.dex */
public class k implements p1, q1 {

    /* renamed from: d */
    public final List f294378d = new ArrayList();

    /* renamed from: e */
    public final p1 f294379e;

    public k(p1 p1Var) {
        this.f294379e = p1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap A6() {
        return this.f294379e.A6();
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public void Q4(t1 t1Var) {
        if (t1Var instanceof e0) {
            Pair pairB = b(t1Var.f180886m);
            boolean zBooleanValue = ((Boolean) pairB.second).booleanValue();
            String str = (String) pairB.first;
            if (!zBooleanValue) {
                t1Var.f180888o = new j(this, str, t1Var);
                this.f294379e.Q4(t1Var);
            } else {
                ((ArrayList) this.f294378d).add(new WeakReference(t1Var));
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.q1
    public boolean a(String str) {
        return !d3.S3(((ow2.h) ((dw2.e0) n0.c(dw2.e0.class))).fa(str));
    }

    public final Pair b(String str) {
        if (d3.S3(str)) {
            return new Pair(str, Boolean.TRUE);
        }
        String strFa = ((ow2.h) ((dw2.e0) n0.c(dw2.e0.class))).fa(str);
        return new Pair(strFa, Boolean.valueOf(d3.S3(strFa)));
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e0(String str) {
        Pair pairB = b(str);
        if (((Boolean) pairB.second).booleanValue()) {
            return e9(str, 0, 0, 0);
        }
        return this.f294379e.e0((String) pairB.first);
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap e9(String str, int i16, int i17, int i18) {
        Pair pairB = b(str);
        String str2 = (String) pairB.first;
        if (!((Boolean) pairB.second).booleanValue()) {
            return this.f294379e.e9(str2, i16, i17, i18);
        }
        hw2.m mVarGa = ((x) ((y) n0.c(y.class))).ga(str2);
        if (mVarGa != null) {
            String str3 = mVarGa.field_avatarURL;
            boolean z16 = x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            fj0.d dVar = o.f294386a;
            Bitmap bitmap = (Bitmap) o.f294386a.a(new e(str3)).e();
            if (bitmap != null && !bitmap.isRecycled()) {
                return bitmap;
            }
        }
        ((x) ((y) n0.c(y.class))).da(str2, new i(this, str2));
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.ui.p1
    public Bitmap loadBitmap(String str) {
        Pair pairB = b(str);
        if (((Boolean) pairB.second).booleanValue()) {
            return e9(str, 0, 0, 0);
        }
        return this.f294379e.loadBitmap((String) pairB.first);
    }
}
