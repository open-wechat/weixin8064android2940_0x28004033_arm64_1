package hp2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.view.View;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.ui.nk;
import d80.f2;
import e80.x0;
import e80.y0;
import java.util.ArrayList;
import java.util.List;
import wq4.h24;
import wq4.o04;
import wq4.rm6;
import wq4.xt2;

/* loaded from: classes2.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f264188d;

    public j0(p0 p0Var) {
        this.f264188d = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList;
        String str;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/widget/post/PostVideoWidget$postToShowThumb$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p0 p0Var = this.f264188d;
        p0Var.getClass();
        o04 o04Var = new o04();
        h24 h24Var = p0Var.R;
        Context context = p0Var.f264162d;
        if (h24Var == null && (arrayList = p0Var.f264238y) != null && (str = (String) ph5.n0.V(arrayList)) != null) {
            h24 h24Var2 = new h24();
            x0 x0VarAa = ((f2) ((y0) bv4.n0.c(y0.class))).aa(str);
            if (x0VarAa != null) {
                int mp4RotateVFS = ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).getMp4RotateVFS(str);
                int i16 = x0VarAa.f219711b;
                int i17 = x0VarAa.f219710a;
                if (mp4RotateVFS != 90 && mp4RotateVFS != 270) {
                    i17 = i16;
                    i16 = i17;
                }
                nk.b(context);
                float f16 = i16;
                float f17 = i17;
                float f18 = f16 / f17;
                if (0.5625f <= f18 && f18 <= 1.7777778f) {
                    rm6 rm6Var = new rm6();
                    rm6Var.set(0, 0);
                    rm6Var.set(1, Integer.valueOf(i17));
                    rm6Var.set(2, Integer.valueOf(i16));
                    rm6Var.set(3, 0);
                    h24Var2.set(0, rm6Var);
                    h24Var2.set(6, rm6Var);
                    List listI = ph5.c0.i(Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f));
                    xt2 xt2Var = new xt2();
                    xt2Var.getList(0).addAll(ph5.n0.Q0(listI));
                    h24Var2.set(1, xt2Var);
                } else if (f18 > 1.7777778f) {
                    int i18 = (int) ((f17 * 16.0f) / 9.0f);
                    rm6 rm6Var2 = new rm6();
                    rm6Var2.set(0, Integer.valueOf((i16 - i18) / 2));
                    rm6Var2.set(1, Integer.valueOf(i17));
                    rm6Var2.set(2, Integer.valueOf(i16 - rm6Var2.getInteger(0)));
                    rm6Var2.set(3, 0);
                    h24Var2.set(0, rm6Var2);
                    h24Var2.set(6, rm6Var2);
                    Matrix matrix = new Matrix();
                    matrix.postTranslate(-rm6Var2.getInteger(0), 0.0f);
                    xt2 xt2Var2 = new xt2();
                    float[] fArr = new float[9];
                    matrix.getValues(fArr);
                    xt2Var2.getList(0).addAll(ph5.z.r0(fArr));
                    h24Var2.set(1, xt2Var2);
                    i16 = i18;
                } else {
                    int i19 = (int) ((f16 * 16.0f) / 9.0f);
                    rm6 rm6Var3 = new rm6();
                    rm6Var3.set(0, 0);
                    rm6Var3.set(3, Integer.valueOf((i17 - i19) / 2));
                    rm6Var3.set(2, Integer.valueOf(i16));
                    rm6Var3.set(1, Integer.valueOf(i17 - rm6Var3.getInteger(3)));
                    h24Var2.set(0, rm6Var3);
                    h24Var2.set(6, rm6Var3);
                    Matrix matrix2 = new Matrix();
                    matrix2.postTranslate(0.0f, -rm6Var3.getInteger(3));
                    xt2 xt2Var3 = new xt2();
                    float[] fArr2 = new float[9];
                    matrix2.getValues(fArr2);
                    xt2Var3.getList(0).addAll(ph5.z.r0(fArr2));
                    h24Var2.set(1, xt2Var3);
                    i17 = i19;
                }
                h24Var2.set(2, 0);
                h24Var2.set(3, Integer.valueOf((int) x0VarAa.f219713d));
                h24Var2.set(4, Integer.valueOf(i16));
                h24Var2.set(5, Integer.valueOf(i17));
                h24Var2.set(7, 0);
                p0Var.R = h24Var2;
            }
        }
        ArrayList arrayList3 = p0Var.f264238y;
        kotlin.jvm.internal.o.d(arrayList3);
        int i26 = 0;
        for (Object obj : arrayList3) {
            int i27 = i26 + 1;
            if (i26 < 0) {
                ph5.c0.p();
                throw null;
            }
            o04Var.getList(0).add(im2.e0.f270956a.f((String) obj, "", (56 & 4) != 0 ? null : p0Var.R, (56 & 8) != 0 ? "" : null, (56 & 16) != 0 ? "" : null, (56 & 32) != 0 ? null : null));
            i26 = i27;
        }
        Intent intent = new Intent();
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        com.tencent.mm.plugin.finder.assist.j0.rd((com.tencent.mm.plugin.finder.assist.j0) mVarC, (Activity) context, intent, o04Var, null, true, true, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget$postToShowThumb$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
