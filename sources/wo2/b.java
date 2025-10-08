package wo2;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.ui.FinderFinderMsgUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.or;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import d05.z;
import dz0.w6;
import fk2.q2;
import j42.q0;
import j42.r;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import pp2.c9;
import pp2.z8;
import wq4.kr2;

/* loaded from: classes2.dex */
public class b extends po2.c {

    /* renamed from: l */
    public TextView f394102l;

    /* renamed from: m */
    public View f394103m;

    /* renamed from: n */
    public ra f394104n;

    /* renamed from: o */
    public kr2 f394105o;

    /* renamed from: p */
    public final g f394106p;

    /* renamed from: q */
    public View f394107q;

    /* renamed from: r */
    public View f394108r;

    public b(int i16, int i17) {
        super(i16);
        this.f394106p = h.a(new a(this));
    }

    @Override // po2.k, po2.i
    public int a() {
        return R.layout.b3z;
    }

    @Override // po2.i
    public int[] b() {
        return new int[]{0, 0};
    }

    @Override // po2.c, po2.k, po2.i
    public void c(ViewGroup viewGroup) {
        Context context;
        if (viewGroup != null) {
            this.f329215j = (TextView) viewGroup.findViewById(R.id.nuw);
            this.f394102l = (TextView) viewGroup.findViewById(R.id.nuu);
            this.f394103m = viewGroup.findViewById(R.id.kd7);
            this.f394108r = viewGroup.findViewById(R.id.g3w);
            TextView textView = this.f329215j;
            if (textView != null) {
                textView.setTextSize(1, 15.0f);
            }
            TextView textView2 = this.f394102l;
            if (textView2 != null) {
                textView2.setTextSize(1, 12.0f);
            }
        }
        if (viewGroup != null) {
            Context context2 = viewGroup.getContext();
            o.f(context2, "getContext(...)");
            viewGroup.setContentDescription(i(context2));
        }
        StringBuilder sb6 = new StringBuilder("onTabInflated lastTabIndex:");
        g gVar = this.f394106p;
        sb6.append(((Number) ((n) gVar).getValue()).intValue());
        sb6.append(" index:");
        sb6.append(this.f329203a);
        m2.j("Finder.FinderTab", sb6.toString(), null);
        if (viewGroup != null && (context = viewGroup.getContext()) != null && ((Number) ((n) gVar).getValue()).intValue() != this.f329203a) {
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            String strK4 = ((or) zVar.a((AppCompatActivity) context).a(or.class)).k4(this.f329203a);
            this.f394104n = c9.r(((w6) n0.c(w6.class)).ke(), strK4, p(), false, false, 12, null);
            this.f394105o = ((w6) n0.c(w6.class)).ke().b0(strK4, p());
        }
        this.f394107q = viewGroup;
        if (viewGroup != null) {
            Object parent = viewGroup.getParent();
            o.e(parent, "null cannot be cast to non-null type android.view.View");
            this.f329193k = (View) parent;
            viewGroup.setTag(this);
        }
    }

    @Override // po2.k, po2.i
    public void d(boolean z16, ViewGroup tabView) {
        TextPaint paint;
        o.g(tabView, "tabView");
        super.d(z16, tabView);
        TextView textView = this.f329215j;
        if (textView == null || (paint = textView.getPaint()) == null) {
            return;
        }
        if (z16) {
            oj.o0(paint, 0.8f);
        } else {
            oj.q0(paint);
        }
    }

    @Override // po2.k, po2.i
    public void e(boolean z16) throws Resources.NotFoundException {
        int i16 = z16 ? R.color.a0c : R.color.jj;
        int i17 = z16 ? R.raw.icons_filled_channels_like_bold : R.raw.icons_filled_channels_like_thick;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        CharSequence charSequenceI = i(context);
        int dimension = (int) a3.f181960a.getResources().getDimension(R.dimen.cs);
        Context context2 = a3.f181960a;
        o.f(context2, "getContext(...)");
        CharSequence charSequenceI2 = q0.i(charSequenceI, context2, '#', i17, i16, dimension, dimension);
        TextView textView = this.f329215j;
        if (textView != null) {
            textView.setText(charSequenceI2);
            k(z16);
            j(z16);
        }
    }

    @Override // po2.k
    public void f(ViewGroup tabView) throws JSONException {
        o.g(tabView, "tabView");
        super.f(tabView);
        if (tabView.getContext() instanceof MMActivity) {
            ra raVar = this.f394104n;
            kr2 kr2Var = this.f394105o;
            Context context = tabView.getContext();
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) context;
            if (raVar == null || kr2Var == null) {
                return;
            }
            q2 q2Var = q2.f230565a;
            jz jzVar = (jz) z.f207384a.a(mMActivity).a(jz.class);
            q2.i(q2Var, "5", raVar, kr2Var, 3, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
        }
    }

    @Override // po2.k
    public void g(ViewGroup tabView) {
        o.g(tabView, "tabView");
        super.g(tabView);
        m2.j("Finder.FinderTab", "onTabUnSelected real", null);
        r("", true);
        z8 z8VarKe = ((w6) n0.c(w6.class)).ke();
        Context context = tabView.getContext();
        o.f(context, "getContext(...)");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        z8VarKe.Q(((or) zVar.a((AppCompatActivity) context).a(or.class)).k4(this.f329203a));
    }

    @Override // po2.k
    public int h() {
        return ((Number) ((n) this.f394106p).getValue()).intValue();
    }

    @Override // po2.c
    public View l() {
        return this.f329215j;
    }

    @Override // po2.c
    public View m() {
        return this.f394108r;
    }

    @Override // po2.c
    public View o() {
        return this.f394107q;
    }

    public final String p() {
        Context context;
        View view = this.f394107q;
        if (view == null || (context = view.getContext()) == null) {
            context = a3.f181960a;
        }
        o.d(context);
        return np2.c.e(context);
    }

    public final void q(String str, boolean z16, boolean z17) {
        if (z17) {
            TextView textView = this.f394102l;
            if (textView != null) {
                if (x8.K0(str)) {
                    textView.setVisibility(4);
                    textView.setText("");
                } else {
                    textView.setVisibility(0);
                    textView.setText(str);
                }
            }
            View view = this.f394103m;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/notifytab/FinderNotifyTab", "refreshRedDotView", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/notifytab/FinderNotifyTab", "refreshRedDotView", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        TextView textView2 = this.f394102l;
        if (textView2 != null) {
            textView2.setVisibility(4);
        }
        if (x8.K0(str) || z16) {
            View view2 = this.f394103m;
            if (view2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/notifytab/FinderNotifyTab", "refreshRedDotView", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/notifytab/FinderNotifyTab", "refreshRedDotView", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f394103m;
        if (view3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/notifytab/FinderNotifyTab", "refreshRedDotView", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/notifytab/FinderNotifyTab", "refreshRedDotView", "(Ljava/lang/String;ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void r(String str, boolean z16) {
        TextView textView = this.f394102l;
        if (!((textView != null ? textView.getContext() : null) instanceof FinderFinderMsgUI)) {
            TextView textView2 = this.f394102l;
            if (textView2 != null) {
                if (x8.K0(str)) {
                    textView2.setVisibility(4);
                    textView2.setText("");
                    return;
                } else {
                    textView2.setVisibility(0);
                    textView2.setText(str);
                    return;
                }
            }
            return;
        }
        TextView textView3 = this.f394102l;
        if (textView3 != null) {
            int i16 = this.f329214i;
            if (i16 == R.string.erx) {
                b32.g gVar = b32.h.f11556a;
                Context context = textView3.getContext();
                o.f(context, "getContext(...)");
                q(str, z16, r.d(gVar.b(np2.c.e(context)), 1L));
                return;
            }
            if (i16 == R.string.erv) {
                b32.g gVar2 = b32.h.f11556a;
                Context context2 = textView3.getContext();
                o.f(context2, "getContext(...)");
                q(str, z16, r.d(gVar2.b(np2.c.e(context2)), 2L));
                return;
            }
            if (i16 == R.string.erw) {
                b32.g gVar3 = b32.h.f11556a;
                Context context3 = textView3.getContext();
                o.f(context3, "getContext(...)");
                q(str, z16, r.d(gVar3.b(np2.c.e(context3)), 4L));
            }
        }
    }
}
