package bk2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import com.tencent.mm.plugin.finder.replay.widget.FinderLiveReplaySeekbar;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;
import md2.k4;
import pp2.qa;
import wq4.dz3;
import wq4.uz1;
import yc2.f3;

/* loaded from: classes3.dex */
public final class y1 extends com.tencent.mm.plugin.finder.live.plugin.i implements View.OnClickListener {

    /* renamed from: p */
    public final String f16813p;

    /* renamed from: q */
    public final FinderLiveReplaySeekbar f16814q;

    /* renamed from: r */
    public final WeImageView f16815r;

    /* renamed from: s */
    public final TextView f16816s;

    /* renamed from: t */
    public final TextView f16817t;

    /* renamed from: u */
    public int f16818u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f16813p = "ReplayerSeekbarPlugin";
        View viewFindViewById = root.findViewById(R.id.lym);
        ((FinderLiveReplaySeekbar) viewFindViewById).setContentDescription(root.getContext().getString(R.string.eax));
        kotlin.jvm.internal.o.f(viewFindViewById, "also(...)");
        FinderLiveReplaySeekbar finderLiveReplaySeekbar = (FinderLiveReplaySeekbar) viewFindViewById;
        this.f16814q = finderLiveReplaySeekbar;
        View viewFindViewById2 = root.findViewById(R.id.lyn);
        ((WeImageView) viewFindViewById2).setContentDescription(root.getContext().getString(R.string.eaz));
        kotlin.jvm.internal.o.f(viewFindViewById2, "also(...)");
        this.f16815r = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.lyo);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f16816s = (TextView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.lyp);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f16817t = (TextView) viewFindViewById4;
        if (Build.VERSION.SDK_INT >= 29) {
            finderLiveReplaySeekbar.setMaxHeight(v0() ? a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bl) : a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.xe));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        ((ArrayList) this.f16814q.f118033p).clear();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        u1 u1Var;
        ek2.d0 uiClickListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/plugin/ReplayerSeekbarPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.lyn && (u1Var = (u1) W0(u1.class)) != null) {
            com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = R0();
            FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = k0VarR0 instanceof FinderLiveReplayPluginLayout ? (FinderLiveReplayPluginLayout) k0VarR0 : null;
            if (finderLiveReplayPluginLayout != null && (uiClickListener = finderLiveReplayPluginLayout.getUiClickListener()) != null) {
                uiClickListener.a(!u1Var.t1());
            }
            boolean zT1 = u1Var.t1();
            ViewGroup viewGroup = this.f3734d;
            WeImageView weImageView = this.f16815r;
            if (zT1) {
                Drawable drawable = viewGroup.getContext().getDrawable(R.raw.icons_filled_play);
                gk.f(drawable, -1);
                weImageView.setImageDrawable(drawable);
                ek2.a0 a0Var = u1Var.f16795q;
                if (a0Var != null) {
                    a0Var.d();
                }
                weImageView.setContentDescription(viewGroup.getContext().getString(R.string.eau));
            } else {
                Drawable drawable2 = viewGroup.getContext().getDrawable(R.raw.icons_filled_pause);
                gk.f(drawable2, -1);
                weImageView.setImageDrawable(drawable2);
                u1Var.u1(null, false);
                weImageView.setContentDescription(viewGroup.getContext().getString(R.string.eaz));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayerSeekbarPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final String s1(String str) {
        List listV0 = ph5.n0.v0(wk5.n0.b0(str, new String[]{":"}, false, 0, 6, null));
        StringBuilder sb6 = new StringBuilder();
        List listI = ph5.c0.i("\u79d2", "\u5206\u949f", "\u5c0f\u65f6");
        int size = listV0.size();
        for (int i16 = 0; i16 < size; i16++) {
            int iO = x8.O((String) listV0.get(i16), 0);
            if (iO > 0) {
                sb6.insert(0, iO + ((String) listI.get(i16)));
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void t1(float f16) {
        float fF3 = ((dk2.j) P0(dk2.j.class)).F3();
        int iA = (int) a4.a.a(f16 * fF3, 0.0f, fF3 - 1.0f);
        xi0.l lVar = xi0.m.f423963a;
        this.f16816s.setText(iA >= 3600 ? xi0.l.a(lVar, iA, ":", true, false, false, 24, null) : xi0.l.a(lVar, iA, ":", false, false, false, 24, null));
    }

    public final void u1() {
        Drawable drawable = this.f3734d.getContext().getDrawable(R.raw.icons_filled_play);
        gk.f(drawable, -1);
        this.f16815r.setImageDrawable(drawable);
        w1();
    }

    public final void v1() {
        Drawable drawable = this.f3734d.getContext().getDrawable(R.raw.icons_filled_pause);
        gk.f(drawable, -1);
        this.f16815r.setImageDrawable(drawable);
    }

    public final void w1() {
        if (((dk2.j) P0(dk2.j.class)).D) {
            return;
        }
        K0(0);
    }

    public final void x1(int i16) {
        if (((dk2.j) P0(dk2.j.class)).F3() > 0) {
            w1();
            FinderLiveReplaySeekbar finderLiveReplaySeekbar = this.f16814q;
            finderLiveReplaySeekbar.setProgress((int) ((i16 / ((dk2.j) P0(dk2.j.class)).F3()) * finderLiveReplaySeekbar.getMax()));
            xj2.n1 n1Var = xj2.n1.f424198a;
            String strB = n1Var.b(i16);
            TextView textView = this.f16816s;
            textView.setText(strB);
            ViewGroup viewGroup = this.f3734d;
            textView.setContentDescription(viewGroup.getContext().getString(R.string.eav, s1(strB)));
            dk2.j jVar = (dk2.j) P0(dk2.j.class);
            int i17 = jVar.f212131t;
            if (i17 <= 0) {
                i17 = jVar.f212129r;
            }
            String strB2 = n1Var.b(i17);
            TextView textView2 = this.f16817t;
            textView2.setText(strB2);
            textView2.setContentDescription(viewGroup.getContext().getString(R.string.eb0, s1(strB2)));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        v1 v1Var = new v1(this);
        FinderLiveReplaySeekbar finderLiveReplaySeekbar = this.f16814q;
        finderLiveReplaySeekbar.getClass();
        ((ArrayList) finderLiveReplaySeekbar.f118033p).add(v1Var);
        uz1 uz1Var = (uz1) ((zd2.x0) P0(zd2.x0.class)).f444317q.getCustom(44);
        List<? extends dz3> list = uz1Var != null ? uz1Var.getList(7) : null;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        for (dz3 dz3Var : list) {
            qa qaVar = (qa) bv4.n0.c(qa.class);
            f3[] f3VarArr = f3.f433863d;
            String string = yc2.x0.b(yc2.x0.f434680a, null, 1, null).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((yc2.h0) qaVar).sd("watch_live_point_exp", string);
        }
        this.f16815r.setOnClickListener(this);
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        finderLiveReplaySeekbar.setFragmentPreview(new ek2.h(context));
        finderLiveReplaySeekbar.setFragmentItems(list);
        finderLiveReplaySeekbar.setBreakpointClickCallback(new w1(this));
        finderLiveReplaySeekbar.setBreakPointDoubleClickCallback(new x1(this));
        k4 k4Var = k4.f304092a;
        this.f106919f.post(new md2.o0(this, true, true));
    }
}
