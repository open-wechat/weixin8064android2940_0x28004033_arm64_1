package e0;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import ph5.b1;
import ph5.c1;
import ph5.n0;
import ph5.q0;
import ph5.z;
import u3.j;

/* loaded from: classes10.dex */
public final class c extends b {
    @Override // e0.b
    public Intent a(Context context, Object obj) {
        String[] input = (String[]) obj;
        o.g(context, "context");
        o.g(input, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
        o.f(intentPutExtra, "Intent(ACTION_REQUEST_PE\u2026EXTRA_PERMISSIONS, input)");
        return intentPutExtra;
    }

    @Override // e0.b
    public a b(Context context, Object obj) {
        String[] input = (String[]) obj;
        o.g(context, "context");
        o.g(input, "input");
        boolean z16 = true;
        if (input.length == 0) {
            return new a(q0.f327432d);
        }
        int length = input.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            if (!(j.a(context, input[i16]) == 0)) {
                z16 = false;
                break;
            }
            i16++;
        }
        if (!z16) {
            return null;
        }
        int iC = b1.c(input.length);
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (String str : input) {
            linkedHashMap.put(str, Boolean.TRUE);
        }
        return new a(linkedHashMap);
    }

    @Override // e0.b
    public Object c(int i16, Intent intent) {
        q0 q0Var = q0.f327432d;
        if (i16 != -1 || intent == null) {
            return q0Var;
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return q0Var;
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i17 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i17 == 0));
        }
        return c1.o(n0.X0(z.G(stringArrayExtra), arrayList));
    }
}
