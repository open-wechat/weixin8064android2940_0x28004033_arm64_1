package tj2;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import kotlin.jvm.internal.h0;
import ph5.n0;

/* loaded from: classes3.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f365044d;

    public r(a0 a0Var) {
        this.f365044d = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String str;
        a0 a0Var = this.f365044d;
        Bundle bundle = a0Var.A;
        ArrayList<String> stringArrayList = bundle != null ? bundle.getStringArrayList("image_thumb_list") : null;
        a0Var.f364980s.clear();
        ArrayList arrayList = a0Var.f364979r;
        if (arrayList != null) {
            int i16 = 0;
            for (Object obj : arrayList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                String strE = (stringArrayList == null || stringArrayList.size() <= i16 || x8.K0(stringArrayList.get(i16))) ? im2.q.f271016a.e((String) obj, null) : stringArrayList.get(i16);
                h0 h0Var = new h0();
                ArrayList arrayList2 = a0Var.f364981t;
                if (arrayList2 != null && (str = (String) n0.Y(arrayList2, i16)) != null) {
                    h0Var.f292782d = im2.q.f271016a.e(str, null);
                }
                if (!x8.K0(strE)) {
                    Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(strE, null);
                    Bitmap bitmapF2 = com.tencent.mm.sdk.platformtools.x.F((String) h0Var.f292782d, null);
                    if (bitmapF != null) {
                        x3.h(new q(a0Var, strE, h0Var, bitmapF2, i16, bitmapF));
                    }
                }
                i16 = i17;
            }
        }
    }
}
