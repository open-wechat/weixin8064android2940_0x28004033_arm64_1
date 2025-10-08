package jk4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ w f280778d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(0);
        this.f280778d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        int i17;
        LinearLayout linearLayout;
        int i18;
        List list;
        w wVar = this.f280778d;
        ViewGroup viewGroup = (ViewGroup) wVar.findViewById(R.id.s23);
        if (viewGroup != null) {
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.cgz);
            TextView textView = (TextView) viewGroup.findViewById(R.id.odf);
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            List list2 = wVar.f280784i;
            ((ArrayList) list2).clear();
            ((LinkedHashMap) wVar.f280785m).clear();
            ViewGroup viewGroup3 = null;
            if (textView != null) {
                x xVar = wVar.f280782g;
                textView.setText(xVar != null ? xVar.f280788c : null);
            }
            x xVar2 = wVar.f280782g;
            int i19 = 0;
            if (((xVar2 == null || (list = xVar2.f280789d) == null) ? 0 : ((ArrayList) list).size()) > 0) {
                x xVar3 = wVar.f280782g;
                kotlin.jvm.internal.o.d(xVar3);
                int i26 = 1;
                int i27 = 2;
                int size = (((ArrayList) xVar3.f280789d).size() - 1) / 2;
                if (size >= 0) {
                    int i28 = 0;
                    while (true) {
                        LinearLayout linearLayout2 = new LinearLayout(wVar.getActivity());
                        linearLayout2.setWeightSum(2.0f);
                        int i29 = -2;
                        linearLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                        Integer[] numArr = new Integer[i27];
                        int i36 = i28 * 2;
                        numArr[i19] = Integer.valueOf(i36);
                        numArr[i26] = Integer.valueOf(i36 + i26);
                        Iterator it = ph5.c0.i(numArr).iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            x xVar4 = wVar.f280782g;
                            kotlin.jvm.internal.o.d(xVar4);
                            y yVar = (y) ph5.n0.Y(xVar4.f280789d, iIntValue);
                            if (yVar == null) {
                                i17 = i29;
                                linearLayout = linearLayout2;
                                i18 = i28;
                            } else {
                                View viewInflate = LayoutInflater.from(wVar.getActivity()).inflate(R.layout.dum, viewGroup3);
                                int i37 = iIntValue % 2;
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i19, i29, 1.0f);
                                if (i37 == 0) {
                                    layoutParams.rightMargin = (int) (12 * wVar.f280783h);
                                }
                                viewInflate.setLayoutParams(layoutParams);
                                linearLayout2.addView(viewInflate);
                                ((ArrayList) list2).add(viewInflate);
                                TextView textView2 = (TextView) viewInflate.findViewById(R.id.ci2);
                                String str = yVar.f280792c;
                                textView2.setText(str);
                                if (yVar.f280795f) {
                                    sj.a(textView2);
                                }
                                oh5.l lVar = yVar.f280796g;
                                if (lVar != null) {
                                    TextView textView3 = (TextView) viewInflate.findViewById(R.id.nxa);
                                    textView3.setVisibility(i19);
                                    textView3.setText((CharSequence) lVar.f319907d);
                                    String str2 = (String) lVar.f319908e;
                                    if (kotlin.jvm.internal.o.b(str2, "blue")) {
                                        textView3.setTextColor(wVar.getColor(R.color.a3));
                                    } else if (kotlin.jvm.internal.o.b(str2, "orange")) {
                                        textView3.setTextColor(wVar.getColor(R.color.a7));
                                    }
                                }
                                i17 = -2;
                                linearLayout = linearLayout2;
                                i18 = i28;
                                viewInflate.setOnClickListener(new u(wVar, yVar, iIntValue, viewGroup, str));
                            }
                            i28 = i18;
                            linearLayout2 = linearLayout;
                            i29 = i17;
                            viewGroup3 = null;
                            i19 = 0;
                        }
                        LinearLayout linearLayout3 = linearLayout2;
                        int i38 = i28;
                        if (viewGroup2 != null) {
                            viewGroup2.addView(linearLayout3);
                        }
                        if (i38 == size) {
                            break;
                        }
                        i28 = i38 + 1;
                        viewGroup3 = null;
                        i19 = 0;
                        i26 = 1;
                        i27 = 2;
                    }
                    i16 = 0;
                } else {
                    i16 = 0;
                }
                viewGroup.setVisibility(i16);
            } else {
                viewGroup.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
