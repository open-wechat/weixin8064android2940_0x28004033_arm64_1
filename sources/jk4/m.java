package jk4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import mh4.z0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sb0.g2;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f280741d;

    /* renamed from: e */
    public final /* synthetic */ boolean f280742e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, boolean z16) {
        super(0);
        this.f280741d = nVar;
        this.f280742e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        int iMin;
        int i16;
        LinearLayout linearLayout;
        int i17;
        int i18;
        int i19;
        List list;
        n nVar = this.f280741d;
        ViewGroup viewGroup = (ViewGroup) nVar.findViewById(R.id.rr7);
        if (viewGroup != null) {
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.cgz);
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            List list2 = nVar.f280750m;
            ((ArrayList) list2).clear();
            int i26 = 0;
            boolean z16 = this.f280742e;
            if (z16) {
                ((LinkedHashMap) nVar.f280751n).clear();
                viewGroup2.setVisibility(0);
                View viewFindViewById = viewGroup.findViewById(R.id.rqv);
                if (viewFindViewById != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById2 = viewGroup.findViewById(R.id.rji);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            TextView textView = (TextView) viewGroup.findViewById(R.id.odf);
            ViewGroup viewGroup3 = null;
            if (textView != null) {
                b bVar = nVar.f280748h;
                textView.setText(bVar != null ? bVar.f280678b : null);
            }
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.rr2);
            if (textView2 != null) {
                textView2.setText(nVar.f280745e ? "\u6536\u8d77" : "\u5c55\u5f00");
            }
            View viewFindViewById3 = viewGroup.findViewById(R.id.rr1);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setRotation(nVar.f280745e ? 180.0f : 0.0f);
            }
            if (!nVar.f280746f) {
                View viewFindViewById4 = viewGroup.findViewById(R.id.rqw);
                if (viewFindViewById4 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById4, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById5 = viewGroup.findViewById(R.id.rqx);
                if (viewFindViewById5 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById5, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            int i27 = -1;
            if (z16) {
                String strT = ((g2) ((z0) bv4.n0.c(z0.class))).aa().t("websearch:history14", "");
                b bVar2 = nVar.f280748h;
                if (bVar2 != null) {
                    kotlin.jvm.internal.o.d(strT);
                    bVar2.f280679c = new ArrayList();
                    try {
                        JSONArray jSONArray = new JSONArray(strT);
                        int iMin2 = Math.min(jSONArray.length() - 1, 19);
                        if (iMin2 >= 0) {
                            int i28 = 0;
                            while (true) {
                                List list3 = bVar2.f280679c;
                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i28);
                                kotlin.jvm.internal.o.f(jSONObjectOptJSONObject, "optJSONObject(...)");
                                ((ArrayList) list3).add(new c(jSONObjectOptJSONObject));
                                if (i28 == iMin2) {
                                    break;
                                }
                                i28++;
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
            }
            b bVar3 = nVar.f280748h;
            if (((bVar3 == null || (list = bVar3.f280679c) == null) ? 0 : ((ArrayList) list).size()) > 0) {
                b bVar4 = nVar.f280748h;
                kotlin.jvm.internal.o.d(bVar4);
                int size = ((ArrayList) bVar4.f280679c).size();
                View viewFindViewById6 = viewGroup.findViewById(R.id.rr0);
                int i29 = 4;
                if (viewFindViewById6 != null) {
                    int i36 = (size <= 4 || nVar.f280746f) ? 8 : 0;
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(Integer.valueOf(i36));
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById6, arrayList5.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById6.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (nVar.f280745e || nVar.f280746f) {
                    iMin = Math.min(size, 20);
                } else {
                    b bVar5 = nVar.f280748h;
                    kotlin.jvm.internal.o.d(bVar5);
                    iMin = Math.min(((ArrayList) bVar5.f280679c).size(), 4);
                }
                char c16 = 1;
                int i37 = 2;
                int i38 = (iMin - 1) / 2;
                if (i38 >= 0) {
                    int i39 = 0;
                    while (true) {
                        LinearLayout linearLayout2 = new LinearLayout(nVar.getActivity());
                        linearLayout2.setWeightSum(2.0f);
                        int i46 = -2;
                        linearLayout2.setLayoutParams(new ViewGroup.LayoutParams(i27, -2));
                        Integer[] numArr = new Integer[i37];
                        int i47 = i39 * 2;
                        numArr[i26] = Integer.valueOf(i47);
                        numArr[c16] = Integer.valueOf(i47 + 1);
                        Iterator it = ph5.c0.i(numArr).iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            b bVar6 = nVar.f280748h;
                            kotlin.jvm.internal.o.d(bVar6);
                            c cVar = (c) ph5.n0.Y(bVar6.f280679c, iIntValue);
                            if (cVar == null) {
                                linearLayout = linearLayout2;
                                i18 = i39;
                                i17 = i38;
                                i19 = 2;
                            } else {
                                View viewInflate = LayoutInflater.from(nVar.getActivity()).inflate(R.layout.duk, viewGroup3);
                                kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                                View view = (ViewGroup) viewInflate;
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i26, i46, 1.0f);
                                int i48 = iIntValue % 2;
                                boolean z17 = nVar.f280746f;
                                float f16 = nVar.f280749i;
                                if (z17) {
                                    int i49 = (int) (i29 * f16);
                                    layoutParams.setMargins(0, i49, 0, i49);
                                    view.setPadding(i49, i49, i49, i49);
                                    AppCompatActivity activity = nVar.getActivity();
                                    Object obj = u3.j.f369215a;
                                    view.setBackgroundColor(u3.f.a(activity, R.color.d));
                                    View viewFindViewById7 = view.findViewById(R.id.cs5);
                                    if (viewFindViewById7 != null) {
                                        ArrayList arrayList6 = new ArrayList();
                                        ThreadLocal threadLocal6 = je0.c.f279565a;
                                        arrayList6.add(0);
                                        Collections.reverse(arrayList6);
                                        ie0.a.d(viewFindViewById7, arrayList6.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        viewFindViewById7.setVisibility(((Integer) arrayList6.get(0)).intValue());
                                        ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        viewFindViewById7.setOnClickListener(new k(nVar, cVar, iIntValue));
                                    }
                                } else {
                                    int i56 = (int) (6 * f16);
                                    layoutParams.setMargins(0, i56, 0, i56);
                                }
                                if (i48 == 0) {
                                    layoutParams.rightMargin = (int) (12 * f16);
                                }
                                view.setLayoutParams(layoutParams);
                                linearLayout2.addView(view);
                                ((ArrayList) list2).add(view);
                                TextView textView3 = (TextView) view.findViewById(R.id.ci2);
                                String str = cVar.f280682b;
                                textView3.setText(str);
                                linearLayout = linearLayout2;
                                i17 = i38;
                                i18 = i39;
                                i19 = 2;
                                view.setOnClickListener(new l(nVar, cVar, iIntValue, viewGroup, str));
                            }
                            i38 = i17;
                            i39 = i18;
                            linearLayout2 = linearLayout;
                            i37 = i19;
                            i46 = -2;
                            i26 = 0;
                            viewGroup3 = null;
                            i29 = 4;
                        }
                        LinearLayout linearLayout3 = linearLayout2;
                        int i57 = i39;
                        int i58 = i38;
                        int i59 = i37;
                        if (viewGroup2 != null) {
                            viewGroup2.addView(linearLayout3);
                        }
                        if (i57 == i58) {
                            break;
                        }
                        i39 = i57 + 1;
                        i38 = i58;
                        i37 = i59;
                        i26 = 0;
                        viewGroup3 = null;
                        i27 = -1;
                        i29 = 4;
                        c16 = 1;
                    }
                    i16 = 0;
                } else {
                    i16 = 0;
                }
                viewGroup.setVisibility(i16);
            } else if (nVar.f280746f) {
                View viewFindViewById8 = viewGroup.findViewById(R.id.rqv);
                if (viewFindViewById8 != null) {
                    ArrayList arrayList7 = new ArrayList();
                    ThreadLocal threadLocal7 = je0.c.f279565a;
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(viewFindViewById8, arrayList7.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById8.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(viewFindViewById8, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById9 = viewGroup.findViewById(R.id.cgz);
                if (viewFindViewById9 != null) {
                    ArrayList arrayList8 = new ArrayList();
                    ThreadLocal threadLocal8 = je0.c.f279565a;
                    arrayList8.add(8);
                    Collections.reverse(arrayList8);
                    ie0.a.d(viewFindViewById9, arrayList8.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById9.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(viewFindViewById9, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById10 = viewGroup.findViewById(R.id.rji);
                if (viewFindViewById10 != null) {
                    ArrayList arrayList9 = new ArrayList();
                    ThreadLocal threadLocal9 = je0.c.f279565a;
                    arrayList9.add(0);
                    Collections.reverse(arrayList9);
                    ie0.a.d(viewFindViewById10, arrayList9.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById10.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(viewFindViewById10, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/FTSNativeTeachHistoryBoxUIC$updateHistoryBox$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    TextView textView4 = (TextView) viewFindViewById10.findViewById(R.id.dg2);
                    if (textView4 != null) {
                        textView4.setText("\u6ca1\u6709\u6700\u8fd1\u5728\u641c\u5185\u5bb9");
                    }
                }
            } else {
                viewGroup.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
