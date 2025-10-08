package te2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Collections;
import oe2.z3;
import org.json.JSONObject;
import pp2.l9;
import wq4.a34;
import wq4.xr1;

/* loaded from: classes.dex */
public final class b2 implements l9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f363875a;

    public b2(o2 o2Var) {
        this.f363875a = o2Var;
    }

    @Override // pp2.l9
    public boolean a(long j16, long j17, String str, Object obj, int i16) {
        boolean zB = kotlin.jvm.internal.o.b(str, "GoToGiveBlueGift");
        o2 o2Var = this.f363875a;
        if (zB) {
            tb2.e eVar = tb2.e.f363001m;
            if (eVar == null) {
                return false;
            }
            kotlinx.coroutines.l.d(us4.m.b(o2Var.f363996e), null, null, new a2(this.f363875a, eVar, j16, null), 3, null);
        } else if (kotlin.jvm.internal.o.b(str, "SelectProduct")) {
            try {
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                StringBuilder sb6 = new StringBuilder("get lottery data = ");
                sb6.append(jSONObject != null ? jSONObject.toString() : null);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLotteryCreateViewCallback", sb6.toString(), null);
                if (jSONObject == null) {
                    return true;
                }
                String strOptString = jSONObject.optString("img");
                String strOptString2 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                String strOptString3 = jSONObject.optString("platform");
                String strOptString4 = jSONObject.optString("productId");
                if (strOptString4 == null || strOptString4.length() == 0) {
                    o2Var.p();
                }
                View view = o2Var.V;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$openSelectProductApp$2", "onDispatch", "(JJLjava/lang/String;Ljava/lang/Object;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$openSelectProductApp$2", "onDispatch", "(JJLjava/lang/String;Ljava/lang/Object;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view2 = o2Var.f363994J;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$openSelectProductApp$2", "onDispatch", "(JJLjava/lang/String;Ljava/lang/Object;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$openSelectProductApp$2", "onDispatch", "(JJLjava/lang/String;Ljava/lang/Object;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view3 = o2Var.V;
                if (view3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$openSelectProductApp$2", "onDispatch", "(JJLjava/lang/String;Ljava/lang/Object;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/finder/lottery/create/FinderLiveLotteryCreateViewCallback$openSelectProductApp$2", "onDispatch", "(JJLjava/lang/String;Ljava/lang/Object;I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ViewGroup viewGroup = o2Var.Q;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                TextView textView = o2Var.S;
                if (textView != null) {
                    textView.setText(strOptString2);
                }
                EditText editText = o2Var.F;
                if (editText != null) {
                    editText.setText(strOptString2);
                }
                if (strOptString3 == null || strOptString3.length() == 0) {
                    TextView textView2 = o2Var.T;
                    if (textView2 != null) {
                        textView2.setText(o2Var.f363995d.getContext().getString(R.string.drp));
                    }
                } else {
                    TextView textView3 = o2Var.T;
                    if (textView3 != null) {
                        textView3.setText(strOptString3);
                    }
                }
                f fVar = o2Var.f363997f;
                if (fVar != null) {
                    kotlin.jvm.internal.o.d(strOptString4);
                    kotlin.jvm.internal.o.d(strOptString);
                    x0 x0Var = (x0) fVar;
                    xr1 xr1Var = x0Var.f364124y.f363901b;
                    a34 a34Var = (a34) xr1Var.getCustom(1);
                    if (a34Var != null) {
                        a34Var.set(0, strOptString4);
                    }
                    a34 a34Var2 = (a34) xr1Var.getCustom(1);
                    if (a34Var2 != null) {
                        a34Var2.set(1, strOptString);
                    }
                    x0Var.f364125z = xr1Var;
                }
                ImageView imageView = o2Var.R;
                if (imageView == null) {
                    return true;
                }
                oe2.p1 p1Var = oe2.p1.f319052a;
                p1Var.e().b(new z3(strOptString, f40.f119622f), p1Var.h(oe2.o1.f319037s)).c(imageView);
                return true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("FinderLiveLotteryCreateViewCallback", e16, "get product info failed", new Object[0]);
                ViewGroup viewGroup2 = o2Var.Q;
                if (viewGroup2 == null) {
                    return true;
                }
                viewGroup2.setVisibility(8);
                return true;
            }
        }
        return false;
    }
}
