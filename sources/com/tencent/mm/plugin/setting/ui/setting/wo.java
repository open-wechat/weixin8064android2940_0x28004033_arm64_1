package com.tencent.mm.plugin.setting.ui.setting;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class wo extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UnfamiliarContactDetailUI f152170d;

    public wo(UnfamiliarContactDetailUI unfamiliarContactDetailUI) {
        this.f152170d = unfamiliarContactDetailUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f152170d.f151361u.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        if (h3Var instanceof ap) {
            ap apVar = (ap) h3Var;
            apVar.f151399i.setTag(Integer.valueOf(i16));
            apVar.f151401n.setTag(Integer.valueOf(i16));
            UnfamiliarContactDetailUI unfamiliarContactDetailUI = this.f152170d;
            xo xoVar = (xo) unfamiliarContactDetailUI.f151361u.get(i16);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) apVar.f151394d.getContentView(), xoVar.f152204c.h1());
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = unfamiliarContactDetailUI.getContext();
            String str = xoVar.f152203b;
            TextView textView = apVar.f151395e;
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
            apVar.f151398h.setVisibility(xoVar.f152204c.A2() ? 0 : 8);
            String strH1 = xoVar.f152204c.h1();
            if (cw3.q0.f() != null && unfamiliarContactDetailUI.f151365y.size() == 0) {
                unfamiliarContactDetailUI.f151365y.addAll(((com.tencent.mm.plugin.sns.storage.m2) cw3.q0.f()).S0(5L));
            }
            apVar.f151397g.setVisibility(unfamiliarContactDetailUI.f151365y.contains(strH1) ? 0 : 8);
            boolean zContainsKey = unfamiliarContactDetailUI.f151360t.containsKey(Integer.valueOf(i16));
            TextView textView2 = apVar.f151396f;
            if (zContainsKey) {
                textView2.setVisibility(0);
                textView2.setText((CharSequence) unfamiliarContactDetailUI.f151360t.get(Integer.valueOf(i16)));
            } else {
                textView2.setVisibility(8);
            }
            boolean z16 = unfamiliarContactDetailUI.A;
            LinearLayout linearLayout = apVar.f151399i;
            LinearLayout linearLayout2 = apVar.f151402o;
            if (!z16) {
                linearLayout2.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), (int) unfamiliarContactDetailUI.getResources().getDimension(R.dimen.f36687hp), linearLayout2.getPaddingBottom());
                linearLayout.setVisibility(8);
                return;
            }
            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), 0, linearLayout2.getPaddingBottom());
            boolean zContains = unfamiliarContactDetailUI.f151362v.contains(Integer.valueOf(i16));
            CheckBox checkBox = apVar.f151400m;
            if (zContains) {
                checkBox.setChecked(true);
            } else {
                checkBox.setChecked(false);
            }
            linearLayout.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new ap(this.f152170d, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.d2j, viewGroup, false));
    }

    public xo v(int i16) {
        UnfamiliarContactDetailUI unfamiliarContactDetailUI = this.f152170d;
        return unfamiliarContactDetailUI.f151361u.size() > i16 ? (xo) unfamiliarContactDetailUI.f151361u.get(i16) : new xo(unfamiliarContactDetailUI, new com.tencent.mm.storage.d3());
    }
}
