package sk2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import dz0.a7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import jk2.m0;
import m00.k0;
import oe2.o1;
import oe2.p1;
import wq4.gw2;
import wq4.vk2;

/* loaded from: classes2.dex */
public class e extends j {

    /* renamed from: r, reason: collision with root package name */
    public final String f356951r;

    /* renamed from: s, reason: collision with root package name */
    public vk2 f356952s;

    /* renamed from: t, reason: collision with root package name */
    public Runnable f356953t;

    /* renamed from: u, reason: collision with root package name */
    public ViewTreeObserver.OnGlobalLayoutListener f356954u;

    /* renamed from: v, reason: collision with root package name */
    public int f356955v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f356956w;

    /* renamed from: x, reason: collision with root package name */
    public float f356957x;

    /* renamed from: y, reason: collision with root package name */
    public final int f356958y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f356951r = "FinderFirstFeedRecommendTipUIC";
        this.f356956w = true;
        this.f356957x = -1.0f;
        this.f356958y = ViewConfiguration.getTouchSlop();
    }

    @Override // sk2.j
    public int D3() {
        u uVar;
        Fragment fragment = getFragment();
        if (fragment == null || (uVar = (u) d05.z.f207384a.b(fragment).e(u.class)) == null) {
            return 0;
        }
        return uVar.f357005g;
    }

    @Override // sk2.j
    public int E3() {
        return R.id.g6p;
    }

    @Override // sk2.j
    public void G3(RecyclerView recyclerView) throws Resources.NotFoundException {
        TextView textView;
        String strRa;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.G3(recyclerView);
        vk2 vk2Var = this.f356952s;
        if (vk2Var != null) {
            View view = this.f356979e;
            kq1.a aVar = null;
            ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.a9p) : null;
            View view2 = this.f356979e;
            ImageView imageView2 = view2 != null ? (ImageView) view2.findViewById(R.id.a9r) : null;
            View view3 = this.f356979e;
            ImageView imageView3 = view3 != null ? (ImageView) view3.findViewById(R.id.a9t) : null;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            LinkedList list = vk2Var.getList(2);
            kotlin.jvm.internal.o.f(list, "getFriend_like_users(...)");
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                gw2 gw2Var = (gw2) obj;
                ImageView imageView4 = i16 != 0 ? i16 != 1 ? i16 != 2 ? null : imageView3 : imageView2 : imageView;
                if (imageView4 != null) {
                    p1 p1Var = p1.f319052a;
                    p1Var.l().c(new oe2.w(gw2Var.getString(2), null, 2, null), imageView4, p1Var.h(o1.f319032n));
                    imageView4.setVisibility(0);
                }
                i16 = i17;
            }
            View view4 = this.f356979e;
            if (view4 != null && (textView = (TextView) view4.findViewById(R.id.g6q)) != null) {
                String string = vk2Var.getString(1);
                strRa = "";
                if (!(string == null || string.length() == 0)) {
                    m0 m0Var = (m0) n0.c(m0.class);
                    String string2 = vk2Var.getString(1);
                    strRa = m0Var.Ra(string2 != null ? string2 : "", (int) textView.getTextSize(), true);
                }
                textView.setText(strRa);
            }
            View view5 = this.f356979e;
            if (view5 != null) {
                view5.setOnClickListener(new a(this));
            }
            View view6 = this.f356979e;
            if (view6 != null) {
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(view6, "bottom_recommendation");
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ae(view6, 40, 25496);
                kq1.a aVar2 = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
                aVar2.da(view6, new b(this));
                aVar = aVar2;
            }
            if (aVar != null) {
                return;
            }
        }
        View view7 = this.f356979e;
        if (view7 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view7, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderFirstFeedRecommendTipUIC", "initContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/finder/share/FinderFirstFeedRecommendTipUIC", "initContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // sk2.j
    public void K3(float f16) {
        if (this.f356956w) {
            View view = this.f356979e;
            if (view != null && view.getVisibility() == 0) {
                View view2 = this.f356979e;
                if (view2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/share/FinderFirstFeedRecommendTipUIC", "onScrollDown", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/share/FinderFirstFeedRecommendTipUIC", "onScrollDown", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                O3();
                this.f356956w = false;
            }
        }
    }

    @Override // sk2.j
    public boolean M3() {
        a20 a20Var = a20.f118939a;
        return (((Number) ((o32.g) ((oh5.n) a20.f119122m3).getValue()).p()).intValue() == 1 || ((a7) ((k0) n0.c(k0.class))).f217060d || ((Number) ((o32.g) ((oh5.n) a20.D2).getValue()).p()).intValue() != 0 || ((Number) ((o32.g) ((oh5.n) a20.f119316z2).getValue()).p()).intValue() != 1 || this.f356952s == null) ? false : true;
    }

    @Override // sk2.j
    public void N3() {
        View view;
        if (this.f356980f || I3() || (view = this.f356979e) == null) {
            return;
        }
        this.f356954u = new d(this, view);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f356954u);
        }
    }

    public final void O3() {
        int iB = this.f356955v;
        if (iB <= 0) {
            iB = is4.a.b(getContext(), 170);
        }
        j.C3(this, iB, 260L, 0.0f, 4, null);
    }

    @Override // sk2.j
    public String getTag() {
        return this.f356951r;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        View view = this.f356979e;
        if (view != null) {
            view.removeCallbacks(this.f356953t);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f356951r = "FinderFirstFeedRecommendTipUIC";
        this.f356956w = true;
        this.f356957x = -1.0f;
        this.f356958y = ViewConfiguration.getTouchSlop();
    }
}
