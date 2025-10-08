package com.tencent.mm.plugin.appbrand.ui.recents;

import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.s6;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import wq4.gh0;

/* loaded from: classes8.dex */
public abstract class m extends c implements View.OnClickListener {

    /* renamed from: e */
    public final FragmentActivity f84888e;

    /* renamed from: f */
    public final ViewGroup f84889f;

    /* renamed from: g */
    public final ImageView f84890g;

    /* renamed from: h */
    public final View f84891h;

    /* renamed from: i */
    public final ImageView f84892i;

    /* renamed from: m */
    public final MMAnimateView f84893m;

    /* renamed from: n */
    public final TextView f84894n;

    /* renamed from: o */
    public final View f84895o;

    /* renamed from: p */
    public gh0 f84896p;

    public m(FragmentActivity fragmentActivity, ViewGroup viewGroup) {
        super(fragmentActivity, viewGroup);
        this.f84888e = fragmentActivity;
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(fragmentActivity).inflate(R.layout.gh, viewGroup, false);
        this.f84889f = viewGroup2;
        viewGroup2.setOnClickListener(this);
        ((TextView) viewGroup2.findViewById(R.id.obc)).setText(m());
        this.f84890g = (ImageView) viewGroup2.findViewById(R.id.ws);
        WeImageView weImageView = (WeImageView) viewGroup2.findViewById(R.id.h5n);
        this.f84895o = viewGroup2.findViewById(R.id.lqe);
        if (weImageView != null) {
            j(weImageView);
        }
        this.f84891h = viewGroup2.findViewById(R.id.mvv);
        this.f84892i = (ImageView) viewGroup2.findViewById(R.id.mvw);
        this.f84893m = (MMAnimateView) viewGroup2.findViewById(R.id.mvx);
        this.f84894n = (TextView) viewGroup2.findViewById(R.id.mvy);
    }

    public void b(gh0 gh0Var) {
        n(gh0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public View c() {
        return this.f84889f;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void e() {
        l(true);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void f() {
        this.f84893m.y();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void g() {
        this.f84893m.pause();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void h() {
        n(this.f84896p);
        this.f84893m.resume();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void i(int i16) {
        ImageView imageView = this.f84890g;
        if (imageView != null) {
            imageView.setVisibility(i16);
        }
        ViewGroup viewGroup = this.f84889f;
        TextView textView = (TextView) viewGroup.findViewById(R.id.obc);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.leftMargin = viewGroup.getResources().getDimensionPixelOffset(R.dimen.n3);
        textView.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void k(int i16) {
        this.f84889f.setBackgroundResource(i16);
    }

    public abstract String m();

    public void n(gh0 gh0Var) {
        s6 s6Var;
        if (gh0Var == null) {
            return;
        }
        this.f84896p = gh0Var;
        int i16 = gh0Var.f399901f;
        s6.f72156d.getClass();
        s6[] s6VarArrValues = s6.values();
        int length = s6VarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                s6Var = null;
                break;
            }
            s6Var = s6VarArrValues[i17];
            if (i16 == s6Var.ordinal()) {
                break;
            } else {
                i17++;
            }
        }
        if (s6Var == null) {
            return;
        }
        m2.j("AppBrandLauncherListHeaderFolderEntrance", "[showShowCaseView]  wording=" + gh0Var.f399902g + " icon_url=" + gh0Var.f399903h + " icon_url2=" + gh0Var.f399904i, null);
        l lVar = new l(gh0Var.f399903h, gh0Var.f399904i, new h(this, gh0Var, s6Var));
        String str = lVar.f84880a;
        if (!TextUtils.isEmpty(str)) {
            wt0.d0.f417016a.m(new i(lVar), str, null);
        }
        String str2 = lVar.f84881b;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        wt0.d0.f417016a.o(str2, new j(lVar));
    }

    public final void o() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f84891h, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(30L);
        objectAnimatorOfFloat.start();
    }

    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherListHeaderFolderEntrance", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
