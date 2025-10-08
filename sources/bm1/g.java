package bm1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.InputFilter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.reflect.Array;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;
import oh5.f0;
import ph5.z;
import rd5.t0;
import tw4.u7;
import zl1.i;
import zl1.k;

/* loaded from: classes8.dex */
public abstract class g {
    public static final void a(TextView textView, InputFilter filter) {
        Object objNewInstance;
        o.g(textView, "<this>");
        o.g(filter, "filter");
        InputFilter[] filters = textView.getFilters();
        InputFilter[] filters2 = textView.getFilters();
        int length = filters2 != null ? filters2.length : 0;
        Class<?> componentType = filters != null ? filters.getClass().getComponentType() : filter.getClass();
        if (filters != null) {
            int length2 = Array.getLength(filters);
            if (length > length2 || length < 0) {
                StringBuffer stringBuffer = new StringBuffer("Index: ");
                stringBuffer.append(length);
                stringBuffer.append(", Length: ");
                stringBuffer.append(length2);
                throw new IndexOutOfBoundsException(stringBuffer.toString());
            }
            Object objNewInstance2 = Array.newInstance(componentType, length2 + 1);
            System.arraycopy(filters, 0, objNewInstance2, 0, length);
            Array.set(objNewInstance2, length, filter);
            if (length < length2) {
                System.arraycopy(filters, length, objNewInstance2, length + 1, length2 - length);
            }
            objNewInstance = objNewInstance2;
        } else {
            if (length != 0) {
                StringBuffer stringBuffer2 = new StringBuffer("Index: ");
                stringBuffer2.append(length);
                stringBuffer2.append(", Length: 0");
                throw new IndexOutOfBoundsException(stringBuffer2.toString());
            }
            objNewInstance = Array.newInstance(componentType, 1);
            Array.set(objNewInstance, 0, filter);
        }
        Object[] objArr = (Object[]) objNewInstance;
        o.e(objArr, "null cannot be cast to non-null type kotlin.Array<out android.text.InputFilter>");
        textView.setFilters((InputFilter[]) objArr);
    }

    public static final void b(zl1.f fVar) {
        o.g(fVar, "<this>");
        int i16 = fVar.f446021e;
        if (-17502 == i16) {
            u7.g(a3.f181960a, a3.j(R.string.ar3));
            return;
        }
        zl1.c cVar = fVar.f446023g;
        boolean z16 = cVar instanceof zl1.e;
        String str = fVar.f446022f;
        int i17 = fVar.f446020d;
        if (z16) {
            Context context = a3.f181960a;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(a3.j(R.string.aqr));
            String[] strArr = new String[3];
            strArr[0] = String.valueOf(i17);
            strArr[1] = String.valueOf(i16);
            strArr[2] = str != null ? str : "";
            sb6.append(z.Y(strArr, " ", "\n", null, 0, null, null, 60, null));
            u7.g(context, sb6.toString());
            return;
        }
        if (cVar instanceof k) {
            Context context2 = a3.f181960a;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(a3.j(R.string.aqt));
            String[] strArr2 = new String[3];
            strArr2[0] = String.valueOf(i17);
            strArr2[1] = String.valueOf(i16);
            strArr2[2] = str != null ? str : "";
            sb7.append(z.Y(strArr2, " ", "\n", null, 0, null, null, 60, null));
            u7.g(context2, sb7.toString());
            return;
        }
        if (cVar instanceof zl1.d) {
            Context context3 = a3.f181960a;
            StringBuilder sb8 = new StringBuilder();
            sb8.append(a3.j(R.string.aqq));
            String[] strArr3 = new String[3];
            strArr3[0] = String.valueOf(i17);
            strArr3[1] = String.valueOf(i16);
            strArr3[2] = str != null ? str : "";
            sb8.append(z.Y(strArr3, " ", "\n", null, 0, null, null, 60, null));
            u7.g(context3, sb8.toString());
            return;
        }
        if (cVar instanceof i) {
            Context context4 = a3.f181960a;
            StringBuilder sb9 = new StringBuilder();
            sb9.append(a3.j(R.string.aqs));
            String[] strArr4 = new String[3];
            strArr4[0] = String.valueOf(i17);
            strArr4[1] = String.valueOf(i16);
            strArr4[2] = str != null ? str : "";
            sb9.append(z.Y(strArr4, " ", "\n", null, 0, null, null, 60, null));
            u7.g(context4, sb9.toString());
        }
    }

    public static final Object c(Activity activity, Intent intent, Continuation continuation) {
        int iA = je.a.a(activity);
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        ((t0) t0.f344539d).B(new e(activity, intent, iA, rVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public static final Object d(di5.a aVar, Continuation continuation) {
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        ((t0) t0.f344539d).B(new f(aVar, rVar));
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : f0.f319900a;
    }
}
