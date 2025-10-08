package j64;

import android.content.res.AssetManager;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxTextStatusSwitch;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.MMPAGView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import oh5.n;
import rg0.j1;
import v55.c1;

/* loaded from: classes8.dex */
public final class m extends UIComponent {

    /* renamed from: d */
    public final oh5.g f277684d;

    /* renamed from: e */
    public boolean f277685e;

    /* renamed from: f */
    public WeakReference f277686f;

    /* renamed from: g */
    public WeakReference f277687g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f277684d = oh5.h.a(k.f277681d);
    }

    public final void B3() {
        ViewGroup viewGroup;
        WeakReference weakReference;
        View view;
        WeakReference weakReference2 = this.f277686f;
        if (weakReference2 == null || (viewGroup = (ViewGroup) weakReference2.get()) == null || (weakReference = this.f277687g) == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    public final void C3(ViewGroup viewGroup, String str) {
        ViewGroup.LayoutParams layoutParams;
        if (!((Boolean) ((n) this.f277684d).getValue()).booleanValue() || viewGroup == null || o.b(str, tf1.a.a()) || this.f277685e) {
            return;
        }
        ((kz.a) ((lz.h) n0.c(lz.h.class))).aa();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_TEXT_STATUS_LIKE_EDUCATION_SHOWED_INT;
        int iR = r2VarD.r(y2Var, 0);
        if (iR < 3) {
            this.f277685e = true;
            LinearLayout linearLayout = new LinearLayout(getActivity());
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            linearLayout.setBackgroundColor(Color.parseColor("#4d000000"));
            MMPAGView mMPAGView = new MMPAGView(getActivity());
            mMPAGView.o(c1.f378898a.g(new RepairerConfigRfxTextStatusSwitch()) == 1);
            int dimension = (int) getActivity().getResources().getDimension(R.dimen.bw);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dimension, dimension);
            layoutParams2.gravity = 17;
            linearLayout.addView(mMPAGView, layoutParams2);
            TextView textView = new TextView(getActivity());
            textView.setText(getActivity().getResources().getString(R.string.jwx));
            textView.setTextColor(-1);
            textView.setTextSize(1, 20.0f);
            oj.o0(textView.getPaint(), 0.8f);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.topMargin = (int) getActivity().getResources().getDimension(R.dimen.cz);
            layoutParams3.gravity = 17;
            linearLayout.addView(textView, layoutParams3);
            mMPAGView.setRepeatCount(-1);
            AssetManager assets = getContext().getAssets();
            o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, "finder_full_like_guide.pag");
            mMPAGView.g();
            if (viewGroup instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams4.gravity = 17;
                layoutParams = layoutParams4;
            } else if (viewGroup instanceof RelativeLayout) {
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams5.addRule(13, -1);
                layoutParams = layoutParams5;
            } else {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            viewGroup.addView(linearLayout, layoutParams);
            linearLayout.setClickable(false);
            linearLayout.setOnTouchListener(new l(viewGroup, linearLayout));
            this.f277686f = new WeakReference(viewGroup);
            this.f277687g = new WeakReference(linearLayout);
            j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
        }
    }
}
