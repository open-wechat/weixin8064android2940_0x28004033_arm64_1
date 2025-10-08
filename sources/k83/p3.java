package k83;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class p3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f287558d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f287559e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f287560f;

    /* renamed from: g, reason: collision with root package name */
    public int f287561g = 0;

    /* renamed from: h, reason: collision with root package name */
    public final int f287562h;

    /* renamed from: i, reason: collision with root package name */
    public final int f287563i;

    /* renamed from: m, reason: collision with root package name */
    public final int f287564m;

    /* renamed from: n, reason: collision with root package name */
    public final int f287565n;

    /* renamed from: o, reason: collision with root package name */
    public final int f287566o;

    /* renamed from: p, reason: collision with root package name */
    public int f287567p;

    public p3(Activity activity) {
        int i16 = i1.f287430b;
        this.f287564m = i16;
        int i17 = i1.f287429a;
        int i18 = i16 + i17;
        this.f287565n = i18;
        int i19 = i16 * 2;
        int i26 = i17 + i19;
        this.f287566o = i26;
        int i27 = i16 * 4;
        Context baseContext = activity.getBaseContext();
        this.f287558d = baseContext;
        int iB = is4.a.B(baseContext) - (i27 * 2);
        this.f287562h = (iB - (i18 * 10)) / 5;
        this.f287563i = (iB - (i26 * 10)) / 5;
        LinearLayout linearLayout = (LinearLayout) activity.findViewById(R.id.a9w);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.topMargin = i19;
        layoutParams.bottomMargin = i19;
        layoutParams.leftMargin = i27;
        layoutParams.rightMargin = i27;
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(baseContext);
        this.f287559e = linearLayout2;
        LinearLayout linearLayout3 = new LinearLayout(baseContext);
        this.f287560f = linearLayout3;
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        linearLayout3.setLayoutParams(layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        RelativeLayout relativeLayout = new RelativeLayout(baseContext);
        relativeLayout.addView(linearLayout3);
        relativeLayout.setLayoutParams(layoutParams3);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(relativeLayout);
    }

    public void a(String str) {
        this.f287561g++;
        ImageView imageView = new ImageView(this.f287558d);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        imageView.setTag(str);
        imageView.setOnClickListener(this);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, str);
        if (this.f287561g <= 5) {
            this.f287559e.addView(imageView);
        } else {
            this.f287560f.addView(imageView);
        }
        d(this.f287561g);
        c(this.f287561g);
    }

    public void b(String str) {
        LinearLayout linearLayout;
        boolean z16;
        boolean z17;
        if (this.f287561g == 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            linearLayout = this.f287559e;
            if (i16 >= linearLayout.getChildCount()) {
                i16 = -1;
                z16 = false;
                break;
            } else {
                if (linearLayout.getChildAt(i16).getTag().equals(str)) {
                    z16 = true;
                    break;
                }
                i16++;
            }
        }
        LinearLayout linearLayout2 = this.f287560f;
        if (i16 < 0) {
            for (int i17 = 0; i17 < linearLayout2.getChildCount(); i17++) {
                if (linearLayout2.getChildAt(i17).getTag().equals(str)) {
                    z17 = true;
                    i16 = i17;
                    break;
                }
            }
            z17 = false;
        } else {
            z17 = false;
        }
        if (i16 < 0) {
            return;
        }
        if (z17) {
            linearLayout2.removeViewAt(i16);
            this.f287561g--;
        }
        if (z16) {
            if (this.f287561g <= 5) {
                linearLayout.removeViewAt(i16);
                this.f287561g--;
            } else {
                linearLayout.removeViewAt(i16);
                View childAt = linearLayout2.getChildAt(0);
                linearLayout2.removeViewAt(0);
                linearLayout.addView(childAt);
                this.f287561g--;
            }
        }
        d(this.f287561g);
        c(this.f287561g);
    }

    public final void c(int i16) {
        int i17;
        int i18;
        int i19 = this.f287563i;
        LinearLayout linearLayout = this.f287560f;
        LinearLayout linearLayout2 = this.f287559e;
        int i26 = 0;
        if (i16 > 5) {
            int i27 = 0;
            while (true) {
                int childCount = linearLayout2.getChildCount();
                i17 = this.f287566o;
                if (i27 >= childCount) {
                    break;
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout2.getChildAt(i27).getLayoutParams();
                layoutParams.width = i19;
                layoutParams.height = i19;
                layoutParams.rightMargin = i17;
                layoutParams.leftMargin = i17;
                i27++;
            }
            while (i26 < linearLayout.getChildCount()) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) linearLayout.getChildAt(i26).getLayoutParams();
                layoutParams2.width = i19;
                layoutParams2.height = i19;
                layoutParams2.rightMargin = i17;
                layoutParams2.leftMargin = i17;
                i26++;
            }
            return;
        }
        int i28 = 0;
        while (true) {
            int childCount2 = linearLayout2.getChildCount();
            i18 = this.f287565n;
            if (i28 >= childCount2) {
                break;
            }
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) linearLayout2.getChildAt(i28).getLayoutParams();
            int i29 = this.f287562h;
            layoutParams3.width = i29;
            layoutParams3.height = i29;
            layoutParams3.rightMargin = i18;
            layoutParams3.leftMargin = i18;
            i28++;
        }
        while (i26 < linearLayout.getChildCount()) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) linearLayout.getChildAt(i26).getLayoutParams();
            layoutParams4.width = i19;
            layoutParams4.height = i19;
            layoutParams4.rightMargin = i18;
            layoutParams4.leftMargin = i18;
            i26++;
        }
    }

    public final void d(int i16) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f287559e.getLayoutParams();
        LinearLayout linearLayout = this.f287560f;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
        if (i16 <= 5) {
            layoutParams.height = this.f287562h;
            linearLayout.setVisibility(8);
            return;
        }
        int i17 = this.f287563i;
        layoutParams.height = i17;
        int i18 = this.f287564m;
        layoutParams.topMargin = i18 * 2;
        layoutParams.bottomMargin = i18 * 2;
        linearLayout.setVisibility(0);
        layoutParams2.height = i17;
        layoutParams2.topMargin = i18 * 2;
        layoutParams2.bottomMargin = i18 * 2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkSelectContactGallery", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f287567p++;
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkSelectContactGallery", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
