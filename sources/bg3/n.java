package bg3;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ProfileNormalItemView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMGridLayout;
import com.tencent.mm.ui.wj;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oh5.f0;
import wk5.n0;

/* loaded from: classes.dex */
public final class n extends r {
    @Override // c75.r
    public int e() {
        return R.layout.f44798e15;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        f0 f0Var;
        int i18;
        c item = (c) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ProfileNormalItemView profileNormalItemView = (ProfileNormalItemView) holder.n(R.id.f41819hh0);
        profileNormalItemView.setVisibility(8);
        profileNormalItemView.setVisibility(0);
        profileNormalItemView.f145012e = profileNormalItemView.getContext().getString(item.f15680f);
        ViewGroup.LayoutParams layoutParams = profileNormalItemView.f145016i.getLayoutParams();
        Integer num = item.f15686o;
        f0 f0Var2 = f0.f319900a;
        if (num != null) {
            layoutParams.width = is4.a.h(profileNormalItemView.getContext(), num.intValue());
            profileNormalItemView.f145016i.setLayoutParams(layoutParams);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            layoutParams.width = -2;
            profileNormalItemView.f145016i.setLayoutParams(layoutParams);
        }
        TextView mTitleTv = profileNormalItemView.f145016i;
        kotlin.jvm.internal.o.f(mTitleTv, "mTitleTv");
        SnsMethodCalculate.markStartTimeMs("setSingleLine", "com.tencent.mm.plugin.sns.ad.dsl.DSLViewAttributeKt");
        mTitleTv.setSingleLine(false);
        SnsMethodCalculate.markEndTimeMs("setSingleLine", "com.tencent.mm.plugin.sns.ad.dsl.DSLViewAttributeKt");
        profileNormalItemView.f145017m.setGravity(8388613);
        profileNormalItemView.f145013f = item.f15681g;
        Integer num2 = item.f15685n;
        if (num2 != null) {
            profileNormalItemView.f145017m.setTextColor(num2.intValue());
        } else {
            profileNormalItemView.f145017m.setTextColor(is4.a.d(profileNormalItemView.getContext(), R.color.FG_1));
        }
        boolean z17 = true;
        if (item.f15688q == f.f15696d) {
            profileNormalItemView.f145015h = true;
        } else {
            profileNormalItemView.f145015h = false;
        }
        boolean z18 = item.f15683i;
        View view = profileNormalItemView.f145018n;
        int i19 = z18 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i19));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ProfileNormalItemView", "setRightArrow", "(Z)Lcom/tencent/mm/plugin/profile/ui/ProfileNormalItemView;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/ProfileNormalItemView", "setRightArrow", "(Z)Lcom/tencent/mm/plugin/profile/ui/ProfileNormalItemView;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Integer num3 = item.f15684m;
        if (num3 != null) {
            wj.d(profileNormalItemView, profileNormalItemView.getResources().getDimensionPixelSize(num3.intValue()));
        } else {
            f0Var2 = null;
        }
        if (f0Var2 == null) {
            wj.d(profileNormalItemView, 0);
        }
        profileNormalItemView.f145014g = new j(item);
        if (item.f15682h == 1) {
            profileNormalItemView.f145017m.setSingleLine(true);
        } else {
            profileNormalItemView.f145017m.setSingleLine(false);
            profileNormalItemView.f145017m.setMaxLines(item.f15682h);
            profileNormalItemView.f145017m.setEllipsize(TextUtils.TruncateAt.END);
        }
        profileNormalItemView.setClickable(true);
        float fG = is4.a.g(profileNormalItemView.getContext());
        m2.j("MicroMsg.InfoItemConvert", "reload, " + ((Object) item.f15681g) + ", images: " + item.f15689r.size(), null);
        List list2 = item.f15689r;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            z7 z7VarA = z7.a((String) obj);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            CharSequence charSequence = item.f15681g;
            if (charSequence == null || n0.K(charSequence)) {
                LinearLayout mExtraGroup = profileNormalItemView.f145019o;
                kotlin.jvm.internal.o.f(mExtraGroup, "mExtraGroup");
                wj.e(mExtraGroup, 0);
            } else {
                LinearLayout mExtraGroup2 = profileNormalItemView.f145019o;
                kotlin.jvm.internal.o.f(mExtraGroup2, "mExtraGroup");
                wj.e(mExtraGroup2, profileNormalItemView.getResources().getDimensionPixelSize(R.dimen.aih));
            }
            profileNormalItemView.f145019o.setVisibility(0);
            if (profileNormalItemView.f145019o.getChildCount() < 1) {
                Context context = profileNormalItemView.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                MMGridLayout mMGridLayout = new MMGridLayout(context, null, 0, 6, null);
                mMGridLayout.setOnCreateView(new k(profileNormalItemView));
                mMGridLayout.setOnBindView(new m(fG, item, mMGridLayout));
                profileNormalItemView.f145019o.addView(mMGridLayout);
            }
            View childAt = profileNormalItemView.f145019o.getChildAt(0);
            MMGridLayout mMGridLayout2 = childAt instanceof MMGridLayout ? (MMGridLayout) childAt : null;
            if (mMGridLayout2 != null) {
                mMGridLayout2.setData(ph5.n0.T0(arrayList2));
                mMGridLayout2.b();
            }
        } else {
            profileNormalItemView.f145019o.setVisibility(8);
        }
        TextView textView = (TextView) profileNormalItemView.findViewById(R.id.soc);
        String str2 = item.f15687p;
        if (str2 != null && !n0.K(str2)) {
            z17 = false;
        }
        if (z17) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(item.f15687p);
        }
        profileNormalItemView.f145016i.setText(profileNormalItemView.f145012e);
        if (!x8.J0(profileNormalItemView.f145013f) || profileNormalItemView.f145015h) {
            profileNormalItemView.setVisibility(0);
            profileNormalItemView.f145017m.setText(profileNormalItemView.f145013f);
            CharSequence charSequence2 = profileNormalItemView.f145013f;
            if (charSequence2 == null || charSequence2.length() <= 0) {
                i18 = 8;
                profileNormalItemView.f145017m.setVisibility(8);
            } else {
                profileNormalItemView.f145017m.setVisibility(0);
                i18 = 8;
            }
            profileNormalItemView.setOnClickListener(profileNormalItemView.f145014g);
        } else {
            profileNormalItemView.setVisibility(8);
            i18 = 8;
        }
        if (item.j()) {
            profileNormalItemView.setVisibility(0);
        } else {
            profileNormalItemView.setVisibility(i18);
        }
    }
}
