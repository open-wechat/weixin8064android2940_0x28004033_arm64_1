package mw4;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Pair;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f307410a;

    /* renamed from: b, reason: collision with root package name */
    public final j f307411b;

    public h(AppCompatActivity activity, j uic) {
        o.g(activity, "activity");
        o.g(uic, "uic");
        this.f307410a = activity;
        this.f307411b = uic;
    }

    public static Bundle a(h hVar, View view, a aVar, Intent intent, int i16, Object obj) {
        Pair[] pairArr;
        ResultReceiver resultReceiver;
        String str;
        f0 f0Var;
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        if ((i16 & 4) != 0) {
            intent = null;
        }
        if (hVar.f307411b.f307416f) {
            return null;
        }
        d dVar = d.f307406a;
        List<Pair> listA = view != null ? e.a(view) : null;
        AppCompatActivity appCompatActivity = hVar.f307410a;
        Objects.toString(appCompatActivity);
        Objects.toString(listA);
        if (!(appCompatActivity instanceof Activity)) {
            return null;
        }
        dVar.b(appCompatActivity, false, aVar);
        dVar.c(appCompatActivity);
        ArrayList arrayList = new ArrayList();
        if (listA != null) {
            for (Pair pair : listA) {
                arrayList.add(new f4.d(pair.first, pair.second));
            }
        }
        f4.d[] dVarArr = (f4.d[]) arrayList.toArray(new f4.d[0]);
        f4.d[] dVarArr2 = (f4.d[]) Arrays.copyOf(dVarArr, dVarArr.length);
        if (dVarArr2 != null) {
            pairArr = new Pair[dVarArr2.length];
            for (int i17 = 0; i17 < dVarArr2.length; i17++) {
                f4.d dVar2 = dVarArr2[i17];
                pairArr[i17] = Pair.create((View) dVar2.f225778a, (String) dVar2.f225779b);
            }
        } else {
            pairArr = null;
        }
        Bundle bundle = s3.k.b(appCompatActivity, pairArr).toBundle();
        if (bundle != null) {
            try {
                resultReceiver = (ResultReceiver) bundle.getParcelable("android:activity.transitionCompleteListener");
            } catch (Throwable th6) {
                m2.n("MM.Transition", th6, "getEnter err", new Object[0]);
                str = "err";
            }
        } else {
            resultReceiver = null;
        }
        if (!(resultReceiver instanceof ResultReceiver)) {
            resultReceiver = null;
        }
        if (resultReceiver != null) {
            d.f307406a.a(appCompatActivity).f307402c.add(new WeakReference(resultReceiver));
            str = "isNotNull:" + resultReceiver;
            f0Var = f0.f319900a;
        } else {
            str = "default";
            f0Var = null;
        }
        if (f0Var == null) {
            str = "isNull";
        }
        m2.j("MM.Transition", "initOptionBundle act:" + appCompatActivity + ", coordinator:" + str, null);
        dVar.a(appCompatActivity).f307403d = new WeakReference(aVar);
        if (intent != null) {
            intent.putExtra("KEY_EXIT_ACTIVITY", appCompatActivity.hashCode());
        }
        return bundle;
    }
}
