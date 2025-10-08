package n22;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.pigeon.finder.FinderFlutterParamKey;
import gf5.f60;
import gf5.g60;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import wq4.kw5;

/* loaded from: classes2.dex */
public final class o implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFlutterPOIActivity f308318d;

    public o(FinderFlutterPOIActivity finderFlutterPOIActivity) {
        this.f308318d = finderFlutterPOIActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() throws Resources.NotFoundException {
        ViewTreeObserver viewTreeObserver;
        String string;
        String string2;
        String string3;
        String string4;
        int i16;
        FinderFlutterPOIActivity finderFlutterPOIActivity = this.f308318d;
        if (!finderFlutterPOIActivity.R) {
            finderFlutterPOIActivity.R = true;
            finderFlutterPOIActivity.setBounceEnabled(false);
            if (finderFlutterPOIActivity.f96087y && !finderFlutterPOIActivity.f96089z) {
                WeakReference weakReference = finderFlutterPOIActivity.f96075r;
                Activity containerActivity = weakReference != null ? (FragmentActivity) weakReference.get() : null;
                if (containerActivity == null) {
                    containerActivity = finderFlutterPOIActivity.getContainerActivity();
                }
                nk.c(containerActivity == null ? a3.f181960a : containerActivity);
                nk.b(a3.f181960a);
                System.nanoTime();
                if (!oj.y() && !oj.Q()) {
                    oj.A();
                }
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                nk.b(containerActivity);
                nk.c(containerActivity);
                nk.g(containerActivity);
                bo2.q qVar = finderFlutterPOIActivity.F;
                if (qVar != null) {
                    qVar.setExpandHeightAndLayoutIfNeeded(finderFlutterPOIActivity.X6(containerActivity));
                }
            }
            double d16 = finderFlutterPOIActivity.f96072p1;
            float fA = d16 <= 0.0d ? s65.x.a(a3.f181960a, 191.0f) : (float) (s65.x.a(a3.f181960a, 86.0f) + d16);
            if (!finderFlutterPOIActivity.f96089z) {
                m2.j("MicroMsg.FinderFlutterPOIActivity", "initViews: updatePeekHeight " + fA, null);
                bo2.q qVar2 = finderFlutterPOIActivity.F;
                if (qVar2 != null) {
                    qVar2.q(fA);
                }
                bo2.q qVar3 = finderFlutterPOIActivity.F;
                if (qVar3 != null) {
                    FinderDraggableLayout.b(qVar3, false, null, false, null, 14, null);
                }
                View view = new View(finderFlutterPOIActivity.getContainerActivity());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, s65.x.a(a3.f181960a, 58.0f));
                layoutParams.gravity = 80;
                view.setLayoutParams(layoutParams);
                view.setBackground(finderFlutterPOIActivity.getResources().getDrawable(R.drawable.cxk, null));
                finderFlutterPOIActivity.G = view;
                bo2.q qVar4 = finderFlutterPOIActivity.F;
                if (qVar4 != null) {
                    qVar4.addView(view);
                }
            }
            if (finderFlutterPOIActivity.H && !finderFlutterPOIActivity.f96089z) {
                Context containerActivity2 = finderFlutterPOIActivity.getContainerActivity();
                if (containerActivity2 == null) {
                    containerActivity2 = a3.f181960a;
                }
                int iC = nk.c(containerActivity2);
                Point pointB = nk.b(a3.f181960a);
                int i17 = pointB.x;
                int i18 = pointB.y;
                System.nanoTime();
                boolean z16 = oj.y() || oj.Q() || oj.A();
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (z16) {
                    i16 = i18 - iC;
                } else {
                    if (i18 >= i17) {
                        i17 = i18;
                    }
                    i16 = i17 - iC;
                }
                float f16 = i16 * 0.25f;
                m2.j("MicroMsg.FinderFlutterPOIActivity", "initViews: setTran " + f16, null);
                bo2.q qVar5 = finderFlutterPOIActivity.F;
                if (qVar5 != null) {
                    qVar5.n(f16, false);
                }
                finderFlutterPOIActivity.d7(true);
            }
            di5.l lVar = finderFlutterPOIActivity.I;
            if (lVar != null) {
            }
            if (finderFlutterPOIActivity.f96077s == null) {
                m2.j("MicroMsg.FinderFlutterPOIActivity", "setupFlutter: isFinderHalfScreen=" + finderFlutterPOIActivity.f96089z + ", showTakeCar=" + finderFlutterPOIActivity.A + ", showETA=" + finderFlutterPOIActivity.B, null);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                byte[] bArrC7 = finderFlutterPOIActivity.c7();
                if (bArrC7 != null) {
                    linkedHashMap.put(String.valueOf(FinderFlutterParamKey.POI_INFO.getRaw()), bArrC7);
                }
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.POI_FAV_SELECTED.getRaw()), Boolean.valueOf(finderFlutterPOIActivity.f96084w));
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.POI_IS_FINDER_HALF_SCREEN.getRaw()), Boolean.valueOf(finderFlutterPOIActivity.f96089z));
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.POI_SHOW_TAKE_CAR_BTN.getRaw()), Boolean.valueOf(finderFlutterPOIActivity.A));
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.POI_DATA_REPORT_JSON.getRaw()), finderFlutterPOIActivity.W6(false));
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.POI_DATA_REPORT_JSON_FOR_PAGE.getRaw()), finderFlutterPOIActivity.W6(true));
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.POI_ENABLE_SHOW_ETA.getRaw()), Boolean.valueOf(finderFlutterPOIActivity.B));
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.POI_AUTH_SCENE.getRaw()), Integer.valueOf(finderFlutterPOIActivity.C));
                String strValueOf = String.valueOf(FinderFlutterParamKey.POI_DETAIL_REPORT_MODEL.getRaw());
                f60 f60Var = new f60();
                kw5 kw5Var = finderFlutterPOIActivity.f96081u;
                String str3 = "";
                if (kw5Var == null || (string = kw5Var.getString(17)) == null) {
                    string = "";
                }
                f60Var.f239846e = string;
                boolean[] zArr = f60Var.f239850i;
                int i19 = 2;
                zArr[2] = true;
                f60Var.f239848g = finderFlutterPOIActivity.f96080t1;
                zArr[4] = true;
                Integer num = finderFlutterPOIActivity.f96082u1;
                f60Var.f239849h = num != null ? num.intValue() : 0;
                zArr[5] = true;
                kw5 kw5Var2 = finderFlutterPOIActivity.f96081u;
                if (kw5Var2 == null || (string2 = kw5Var2.getString(5)) == null) {
                    string2 = "";
                }
                f60Var.f239845d = string2;
                zArr[1] = true;
                f60Var.f239847f = finderFlutterPOIActivity.f96089z ? 2 : 1;
                zArr[3] = true;
                byte[] byteArray = f60Var.toByteArray();
                kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
                linkedHashMap.put(strValueOf, byteArray);
                String strValueOf2 = String.valueOf(FinderFlutterParamKey.POI_ETAREPORT_MODEL.getRaw());
                kw5 kw5Var3 = finderFlutterPOIActivity.f96081u;
                if (kw5Var3 == null || (string3 = kw5Var3.getString(5)) == null) {
                    string3 = "";
                }
                g60 g60Var = new g60();
                Bundle bundleExtra = finderFlutterPOIActivity.getIntent().getBundleExtra("poi_from_chat_report_bundle");
                if (bundleExtra != null && (string4 = bundleExtra.getString("poi_from_chat_name")) != null) {
                    str3 = string4;
                }
                g60Var.f240251d = str3;
                boolean[] zArr2 = g60Var.f240259o;
                zArr2[1] = true;
                g60Var.f240253f = bundleExtra != null ? bundleExtra.getInt("poi_from_chat_type") : 0;
                zArr2[3] = true;
                g60Var.f240252e = bundleExtra != null ? bundleExtra.getInt("poi_from_user_type") : 0;
                zArr2[2] = true;
                boolean z17 = bundleExtra != null ? bundleExtra.getBoolean("poi_from_chat_is_nearby", false) : false;
                finderFlutterPOIActivity.f96071p0 = z17;
                if (z17) {
                    i19 = 1;
                } else if (wk5.i0.w(string3, "UgcPoiEx_", false)) {
                    i19 = 3;
                }
                g60Var.f240255h = i19;
                zArr2[5] = true;
                StringBuilder sb6 = new StringBuilder("poiAttrType:");
                sb6.append(i19);
                sb6.append(", poiId=");
                sb6.append(string3);
                sb6.append(", poiName=");
                kw5 kw5Var4 = finderFlutterPOIActivity.f96081u;
                sb6.append(kw5Var4 != null ? kw5Var4.getString(3) : null);
                m2.j("MicroMsg.FinderFlutterPOIActivity", sb6.toString(), null);
                byte[] byteArray2 = g60Var.toByteArray();
                kotlin.jvm.internal.o.f(byteArray2, "toByteArray(...)");
                linkedHashMap.put(strValueOf2, byteArray2);
                linkedHashMap.put(String.valueOf(FinderFlutterParamKey.POI_DETAIL_SHOW_FINDER_STREAM_CONTENT.getRaw()), Boolean.valueOf(finderFlutterPOIActivity.f96087y));
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(y0.a(kotlinx.coroutines.internal.b0.f293133a), null, null, new a0(finderFlutterPOIActivity, linkedHashMap, null), 3, null);
            }
        }
        ViewGroup viewGroup = (ViewGroup) finderFlutterPOIActivity.findViewById(R.id.rl7);
        if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(finderFlutterPOIActivity.Z);
        }
        finderFlutterPOIActivity.Z = null;
    }
}
