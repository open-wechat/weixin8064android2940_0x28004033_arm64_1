package g44;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.taskbar.ui.TaskBarView;
import com.tencent.mm.plugin.taskbar.ui.l1;
import com.tencent.mm.plugin.taskbar.ui.o2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f44.n;
import iw1.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;
import x34.e0;
import x34.s;

/* loaded from: classes9.dex */
public final class e extends c44.h implements f {

    /* renamed from: p, reason: collision with root package name */
    public static final int f236053p = is4.a.f(a3.f181960a, R.dimen.f36526d7);

    /* renamed from: q, reason: collision with root package name */
    public static final int f236054q = is4.a.f(a3.f181960a, R.dimen.f36490c9);

    /* renamed from: m, reason: collision with root package name */
    public final ij0.i f236055m;

    /* renamed from: n, reason: collision with root package name */
    public final a f236056n;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f236057o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(final Context context, c44.b callback, int i16) {
        super(context, callback, i16, null, 0);
        o.g(context, "context");
        o.g(callback, "callback");
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f236055m = fVar.a();
        d dVar = new d(this, context);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context) { // from class: com.tencent.mm.plugin.taskbar.ui.section.other.TaskBarSectionOtherView$layoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollVertically */
            public boolean getF116385r() {
                return false;
            }
        };
        a aVar = new a(this);
        this.f236056n = aVar;
        this.f236057o = c1.h(new l(2, new j44.a(this)), new l(6, new n(this)), new l(21, new e44.b(this)), new l(3, new d44.a(this)), new l(4, new d44.a(this)), new l(22, new h44.a(this)), new l(25, new h44.a(this)));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        int i17 = f236053p - (f236054q / 2);
        layoutParams.setMargins(i17, 0, i17, 0);
        getContainerView().addView(dVar, layoutParams);
        dVar.setLayoutManager(gridLayoutManager);
        dVar.setAdapter(aVar);
        dVar.setOverScrollMode(2);
    }

    @Override // c44.h
    public boolean a(int i16) {
        int i17 = ((MultiTaskInfo) ((ArrayList) getViewModel().f19559d).get(i16)).field_type;
        return (i17 == 6 || i17 == 25 || i17 == 21 || i17 == 22) ? false : true;
    }

    @Override // c44.h
    public void b() {
        TextView title = getTitle();
        if (title != null) {
            title.setText(e());
        }
        this.f236056n.notifyDataSetChanged();
    }

    @Override // c44.h
    public void c() {
        ViewGroup.LayoutParams layoutParams = getContainerView().getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = is4.a.f(getContext(), R.dimen.f36506cn);
        getContainerView().setLayoutParams(marginLayoutParams);
    }

    @Override // c44.h
    public void d(int i16) {
        if (i16 < 0 || i16 >= ((ArrayList) getViewModel().f19559d).size()) {
            m2.j("MicroMsg.TaskBarSectionOtherView", "remove item outOfBounds " + i16 + ' ' + ((ArrayList) getViewModel().f19559d).size(), null);
            return;
        }
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) ((ArrayList) getViewModel().f19559d).remove(i16);
        m2.j("MicroMsg.TaskBarSectionOtherView", "remove item " + i16 + ' ' + multiTaskInfo.E0().getString(1) + ' ' + multiTaskInfo.field_id, null);
        ((e0) n0.c(e0.class)).ma(multiTaskInfo);
        ((e0) ((s) n0.c(s.class))).ya(multiTaskInfo.field_id, true, 3);
        if (((ArrayList) getViewModel().f19559d).size() != 0) {
            a aVar = this.f236056n;
            aVar.notifyItemRemoved(i16);
            aVar.notifyItemRangeChanged(0, aVar.getItemCount(), Boolean.TRUE);
        }
        c44.b callback = getCallback();
        int sectionType = getSectionType();
        TaskBarView taskBarView = (TaskBarView) callback;
        if (sectionType != 4 || taskBarView.Y1.indexOf(Integer.valueOf(sectionType)) == -1 || !((ArrayList) taskBarView.W1.a(4).f19559d).isEmpty()) {
            taskBarView.postDelayed(new l1(taskBarView, sectionType), taskBarView.D0() ? 200L : 0L);
            return;
        }
        m2.j("MicroMsg.TaskBarView", "other last item removed", null);
        o2 o2Var = taskBarView.W1;
        o2Var.c(o2Var.a(4));
        taskBarView.k1(4);
    }

    @Override // c44.h
    public String e() {
        int iFloor = (int) Math.floor((((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ba(d0.clicfg_taskbar_recent_timeout, 3600L) * 1000) / 3600000.0d);
        String strR = is4.a.r(getContext(), iFloor > 1 ? R.string.f46288rk : R.string.f46289rl);
        o.f(strR, "getString(...)");
        String str = String.format(strR, Arrays.copyOf(new Object[]{Integer.valueOf(iFloor)}, 1));
        o.f(str, "format(...)");
        return str;
    }

    @Override // c44.h
    public boolean f(int i16) {
        int i17 = ((MultiTaskInfo) ((ArrayList) getViewModel().f19559d).get(i16)).field_type;
        return i17 == 2 || i17 == 4;
    }

    public final ij0.i getThumbLoaderOption() {
        return this.f236055m;
    }
}
