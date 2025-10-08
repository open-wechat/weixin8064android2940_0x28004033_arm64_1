package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.view.MusicMvCommentFooter;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class k0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f142418d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f142419e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f142420f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f142421g;

    /* renamed from: h, reason: collision with root package name */
    public View f142422h;

    /* renamed from: i, reason: collision with root package name */
    public View f142423i;

    /* renamed from: m, reason: collision with root package name */
    public View f142424m;

    /* renamed from: n, reason: collision with root package name */
    public final m8 f142425n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f142426o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142418d = "MicroMsg.MusicMvCommentUIC";
        this.f142419e = oh5.h.a(new h0(activity));
        this.f142420f = oh5.h.a(new i0(activity));
        this.f142421g = oh5.h.a(new j0(activity));
        this.f142425n = new m8();
    }

    public static final void B3(k0 k0Var) {
        ViewGroup viewGroup;
        k0Var.f142426o = false;
        m8 m8Var = k0Var.f142425n;
        HashMap map = m8Var.f142488b;
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            j8 j8Var = (j8) it.next();
            if (j8Var.f142415e) {
                View view = m8Var.f142487a;
                View viewFindViewById = view != null ? view.findViewById(j8Var.f142411a) : null;
                if (viewFindViewById != null) {
                    viewFindViewById.animate().cancel();
                    float f16 = j8Var.f142413c;
                    int i16 = j8Var.f142412b;
                    if (i16 == 0) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(i16));
                        Collections.reverse(arrayList);
                        View view2 = viewFindViewById;
                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/VisibleRecord", "restore", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/mv/ui/uic/VisibleRecord", "restore", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.animate().alpha(f16).setDuration(150L).start();
                    } else {
                        viewFindViewById.animate().alpha(f16).setDuration(150L).withEndAction(new l8(viewFindViewById, j8Var)).start();
                    }
                }
            }
        }
        map.clear();
        k0Var.D3().setVisibility(8);
        ((MusicMvCommentFooter) ((oh5.n) k0Var.f142420f).getValue()).setVisibility(8);
        View view3 = k0Var.f142424m;
        ViewGroup viewGroup2 = (ViewGroup) (view3 != null ? view3.getParent() : null);
        if (viewGroup2 != null) {
            viewGroup2.removeView(k0Var.f142424m);
        }
        View view4 = k0Var.f142422h;
        if (view4 == null || (viewGroup = (ViewGroup) view4.findViewById(R.id.jk8)) == null) {
            return;
        }
        viewGroup.addView(k0Var.f142424m);
    }

    public final void C3(View view, db3.e item) {
        ViewGroup viewGroup;
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j(this.f142418d, "bindView: ", null);
        View view2 = this.f142423i;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        if (this.f142426o) {
            View view3 = this.f142422h;
            if (view3 != null && !kotlin.jvm.internal.o.b(view3, view)) {
                View view4 = this.f142424m;
                ViewGroup viewGroup2 = (ViewGroup) (view4 != null ? view4.getParent() : null);
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.f142424m);
                }
                View view5 = this.f142422h;
                if (view5 != null && (viewGroup = (ViewGroup) view5.findViewById(R.id.jk8)) != null) {
                    viewGroup.addView(this.f142424m);
                }
                View viewFindViewById = view != null ? view.findViewById(R.id.c6o) : null;
                this.f142424m = viewFindViewById;
                ViewGroup viewGroup3 = (ViewGroup) (viewFindViewById != null ? viewFindViewById.getParent() : null);
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f142424m);
                }
                ((ViewGroup) ((oh5.n) this.f142421g).getValue()).addView(this.f142424m);
            }
        } else {
            this.f142424m = view != null ? view.findViewById(R.id.c6o) : null;
        }
        this.f142422h = view;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.c7a) : null;
        this.f142423i = textView;
        if (textView != null) {
            textView.setOnClickListener(new e0(this));
        }
        D3().setOnClickListener(new f0(this));
        ((MusicMvCommentFooter) ((oh5.n) this.f142420f).getValue()).setOnCommentSendImp(new g0(this, item));
    }

    public final ViewGroup D3() {
        return (ViewGroup) ((oh5.n) this.f142419e).getValue();
    }
}
