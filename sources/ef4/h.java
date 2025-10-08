package ef4;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.dy6;
import wq4.fy6;
import wq4.si3;

/* loaded from: classes10.dex */
public final class h implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f220979d;

    public h(s sVar) {
        this.f220979d = sVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str;
        si3 si3Var = (si3) obj;
        s sVar = this.f220979d;
        if (si3Var == null) {
            sVar.getClass();
        } else {
            TextView textView = sVar.f221087j;
            if (textView == null) {
                kotlin.jvm.internal.o.o("headerDesc");
                throw null;
            }
            textView.setVisibility(8);
        }
        if (si3Var == null) {
            sVar.getClass();
        } else {
            com.tencent.mm.ui.widget.dialog.v1 v1Var = sVar.f221080c;
            if (v1Var == null) {
                kotlin.jvm.internal.o.o("mBottomSheet");
                throw null;
            }
            v1Var.f();
            com.tencent.mm.ui.widget.dialog.v1 v1Var2 = sVar.f221080c;
            if (v1Var2 == null) {
                kotlin.jvm.internal.o.o("mBottomSheet");
                throw null;
            }
            if (!v1Var2.f()) {
                sVar.f221082e.B3(1);
            }
            sVar.c(Boolean.FALSE);
            LinkedList price_infos = si3Var.f409883d;
            kotlin.jvm.internal.o.f(price_infos, "price_infos");
            List listT0 = ph5.n0.T0(price_infos);
            dy6 dy6Var = si3Var.f409887h;
            if (dy6Var == null || dy6Var.f397771d != 1) {
                d dVar = sVar.f221085h;
                if (dVar == null) {
                    kotlin.jvm.internal.o.o("mSecondAdapter");
                    throw null;
                }
                dVar.f220939f = false;
            } else {
                ArrayList arrayList = (ArrayList) listT0;
                if (dy6Var.f397774g < arrayList.size()) {
                    arrayList.remove(si3Var.f409887h.f397774g);
                    d dVar2 = sVar.f221085h;
                    if (dVar2 == null) {
                        kotlin.jvm.internal.o.o("mSecondAdapter");
                        throw null;
                    }
                    dVar2.f220939f = true;
                    dVar2.f220940g = si3Var.f409887h.f397773f;
                } else {
                    d dVar3 = sVar.f221085h;
                    if (dVar3 == null) {
                        kotlin.jvm.internal.o.o("mSecondAdapter");
                        throw null;
                    }
                    dVar3.f220939f = false;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = (ArrayList) listT0;
            int size = arrayList4.size();
            for (int i16 = 0; i16 < size; i16++) {
                if (i16 < 3) {
                    arrayList2.add(arrayList4.get(i16));
                } else {
                    arrayList3.add(arrayList4.get(i16));
                }
            }
            d dVar4 = sVar.f221085h;
            if (dVar4 == null) {
                kotlin.jvm.internal.o.o("mSecondAdapter");
                throw null;
            }
            if (dVar4.f220939f) {
                arrayList3.add(new fy6());
            }
            d dVar5 = sVar.f221084g;
            if (dVar5 == null) {
                kotlin.jvm.internal.o.o("mFirstAdapter");
                throw null;
            }
            dVar5.f220937d = arrayList2;
            dVar5.f220941h = new q(sVar, arrayList2);
            d dVar6 = sVar.f221085h;
            if (dVar6 == null) {
                kotlin.jvm.internal.o.o("mSecondAdapter");
                throw null;
            }
            dVar6.f220937d = arrayList3;
            dVar6.f220941h = new r(sVar, si3Var, arrayList3);
            dVar5.notifyDataSetChanged();
            d dVar7 = sVar.f221085h;
            if (dVar7 == null) {
                kotlin.jvm.internal.o.o("mSecondAdapter");
                throw null;
            }
            dVar7.notifyDataSetChanged();
            if (sVar.f221079b.f2924i != null) {
                View view = sVar.f221086i;
                if (view == null) {
                    kotlin.jvm.internal.o.o("mCustomView");
                    throw null;
                }
                if (view.getParent() == null) {
                    View view2 = sVar.f221086i;
                    if (view2 == null) {
                        kotlin.jvm.internal.o.o("mCustomView");
                        throw null;
                    }
                    v vVar = new v(view2);
                    sVar.f221081d = vVar;
                    com.tencent.mm.ui.widget.dialog.v1 v1Var3 = sVar.f221080c;
                    if (v1Var3 == null) {
                        kotlin.jvm.internal.o.o("mBottomSheet");
                        throw null;
                    }
                    v1Var3.h(vVar);
                }
            } else {
                View view3 = sVar.f221086i;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("mCustomView");
                    throw null;
                }
                if (view3.getParent() == null) {
                    com.tencent.mm.ui.widget.dialog.v1 v1Var4 = sVar.f221080c;
                    if (v1Var4 == null) {
                        kotlin.jvm.internal.o.o("mBottomSheet");
                        throw null;
                    }
                    View view4 = sVar.f221086i;
                    if (view4 == null) {
                        kotlin.jvm.internal.o.o("mCustomView");
                        throw null;
                    }
                    v1Var4.k(view4);
                }
                com.tencent.mm.ui.widget.dialog.v1 v1Var5 = sVar.f221080c;
                if (v1Var5 == null) {
                    kotlin.jvm.internal.o.o("mBottomSheet");
                    throw null;
                }
                v1Var5.q();
            }
            StringBuilder sb6 = new StringBuilder();
            int size2 = arrayList4.size();
            for (int i17 = 0; i17 < size2; i17++) {
                fy6 fy6Var = (fy6) arrayList4.get(i17);
                Object objValueOf = "";
                if (fy6Var == null || (str = fy6Var.f399505d) == null) {
                    str = "";
                }
                sb6.append(str);
                sb6.append("|");
                sb6.append(fy6Var != null ? Integer.valueOf(fy6Var.f399506e) : "");
                sb6.append("|");
                sb6.append(fy6Var != null ? Integer.valueOf(fy6Var.f399507f) : "");
                sb6.append("|");
                sb6.append(fy6Var != null ? Integer.valueOf(fy6Var.f399508g) : "");
                sb6.append("|");
                if (fy6Var != null) {
                    objValueOf = Boolean.valueOf(fy6Var.f399509h);
                }
                sb6.append(objValueOf);
                sb6.append(";");
            }
            View view5 = sVar.f221086i;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("mCustomView");
                throw null;
            }
            lq1.a.j(view5, ph5.c1.k(new oh5.l("price_info", sb6), new oh5.l("diff_wecoin_count", 0)));
        }
        sVar.getClass();
        if (si3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BuyGoodsBottomDialog", "updateCheckBox: response is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BuyGoodsBottomDialog", "updateCheckBox: " + si3Var.f409885f, null);
        View view6 = sVar.f221086i;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        LinearLayout linearLayout = (LinearLayout) view6.findViewById(R.id.lma);
        if (si3Var.f409885f == 1) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
        }
        Integer numValueOf = Integer.valueOf(si3Var.f409885f);
        FragmentActivity fragmentActivity = sVar.f221078a;
        boolean z16 = sVar.f221083f;
        df4.h hVar = sVar.f221082e;
        if (numValueOf != null) {
            numValueOf.intValue();
            hVar.B3(numValueOf.intValue() == 0 ? 7 : 6);
            View view7 = sVar.f221086i;
            if (view7 == null) {
                kotlin.jvm.internal.o.o("mCustomView");
                throw null;
            }
            CheckBox checkBox = (CheckBox) view7.findViewById(R.id.lmb);
            View view8 = sVar.f221086i;
            if (view8 == null) {
                kotlin.jvm.internal.o.o("mCustomView");
                throw null;
            }
            LinearLayout linearLayout2 = (LinearLayout) view8.findViewById(R.id.lma);
            if (z16) {
                checkBox.setBackground(fragmentActivity.getResources().getDrawable(R.drawable.f38969bb1, null));
            }
            checkBox.setChecked(numValueOf.intValue() != 0);
            linearLayout2.setOnClickListener(new p(checkBox, sVar));
        }
        String str2 = si3Var.f409884e;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        View view9 = sVar.f221086i;
        if (view9 == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        TextView textView2 = (TextView) view9.findViewById(R.id.lmd);
        kotlin.jvm.internal.o.d(textView2);
        ff4.h.m(textView2, 14);
        if (z16) {
            textView2.setTextColor(fragmentActivity.getResources().getColor(R.color.BW_100_Alpha_0_3));
        }
        si3 si3Var2 = (si3) hVar.f210976h.getValue();
        String string = si3Var2 != null && si3Var2.f409885f == 1 ? fragmentActivity.getString(R.string.ob8) : fragmentActivity.getString(R.string.kqf);
        kotlin.jvm.internal.o.d(string);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string.concat(" "));
        String string2 = fragmentActivity.getString(R.string.l9x);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        spannableStringBuilder.append((CharSequence) string2);
        spannableStringBuilder.setSpan(new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new o(sVar, str2), true), string.length(), spannableStringBuilder.length(), 18);
        textView2.setText(spannableStringBuilder);
        textView2.setClickable(true);
        textView2.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(fragmentActivity));
        textView2.setVisibility(0);
    }
}
