package a72;

import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import di5.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import ph5.c0;
import ph5.d0;
import ph5.n0;

/* loaded from: classes2.dex */
public final class a extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public static final a f1472d = new a();

    public a() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        List listI = c0.i("#161619", "#313136", "#1D1D1F", "#111112", "#18181A");
        ArrayList arrayList = new ArrayList(d0.q(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
        }
        return new LinearGradient(0.0f, 0.0f, iIntValue2, iIntValue / 1.0381f, n0.P0(arrayList), new float[]{-0.072f, 0.229f, 0.473f, 0.59f, 1.018f}, Shader.TileMode.CLAMP);
    }
}
