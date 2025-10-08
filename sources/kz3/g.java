package kz3;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.widget.AbsListView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.kk;

/* loaded from: classes4.dex */
public abstract class g {

    /* renamed from: a */
    public final Context f294707a;

    /* renamed from: b */
    public View f294708b;

    /* renamed from: c */
    public nz3.p f294709c;

    /* renamed from: d */
    public c75.s0 f294710d;

    /* renamed from: e */
    public final oh5.g f294711e;

    public g(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f294707a = context;
        this.f294711e = oh5.h.a(new a(this));
    }

    public static final String g() {
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick$Companion");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        return "MicroMsg.Improve.Click";
    }

    public static /* synthetic */ void l(g gVar, View view, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("register$default", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        if (obj != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
            SnsMethodCalculate.markEndTimeMs("register$default", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
            throw unsupportedOperationException;
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        if ((i16 & 8) != 0) {
            z18 = true;
        }
        gVar.k(view, z16, z17, z18);
        SnsMethodCalculate.markEndTimeMs("register$default", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
    }

    public void a(View view) {
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
    }

    public final Context b() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        return this.f294707a;
    }

    public final nz3.p c() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        nz3.p pVar = this.f294709c;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        return pVar;
    }

    public View.OnCreateContextMenuListener d() {
        SnsMethodCalculate.markStartTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        SnsMethodCalculate.markEndTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        return null;
    }

    public final com.tencent.mm.plugin.sns.ui.listener.c e() {
        SnsMethodCalculate.markStartTimeMs("getMenuSelectListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        Context context = this.f294707a;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ImproveEventUIC improveEventUIC = (ImproveEventUIC) zVar.a((AppCompatActivity) context).a(ImproveEventUIC.class);
        improveEventUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("getMenuItemSelectListener", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
        com.tencent.mm.plugin.sns.ui.listener.c cVarB3 = improveEventUIC.B3();
        SnsMethodCalculate.markEndTimeMs("getMenuItemSelectListener", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC");
        SnsMethodCalculate.markEndTimeMs("getMenuSelectListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        return cVarB3;
    }

    public final o55.r f() {
        SnsMethodCalculate.markStartTimeMs("getPopupMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        o55.r rVar = (o55.r) ((oh5.n) this.f294711e).getValue();
        SnsMethodCalculate.markEndTimeMs("getPopupMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        return rVar;
    }

    public final View h() {
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        View view = this.f294708b;
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        return view;
    }

    public boolean i(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        SnsMethodCalculate.markEndTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        return false;
    }

    public final int j() {
        SnsMethodCalculate.markStartTimeMs("position", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        c75.s0 s0Var = this.f294710d;
        int adapterPosition = s0Var != null ? s0Var.getAdapterPosition() : -1;
        SnsMethodCalculate.markEndTimeMs("position", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        return adapterPosition;
    }

    public void k(View view, boolean z16, boolean z17, boolean z18) {
        SnsMethodCalculate.markStartTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
            return;
        }
        this.f294708b = view;
        if (z16) {
            view.setOnClickListener(new b(this, view));
        }
        if (z17) {
            if (z18) {
                o55.r rVarF = f();
                View.OnCreateContextMenuListener onCreateContextMenuListenerD = d();
                if (onCreateContextMenuListenerD == null) {
                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException("improveClick not set menu listener");
                    SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
                    throw illegalArgumentException;
                }
                rVarF.j(view, onCreateContextMenuListenerD, new c(this));
            } else {
                o55.r rVarF2 = f();
                View.OnCreateContextMenuListener onCreateContextMenuListenerD2 = d();
                if (onCreateContextMenuListenerD2 == null) {
                    IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("improveClick not set menu listener");
                    SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
                    throw illegalArgumentException2;
                }
                d dVar = new d(this);
                rVarF2.f316735f = view;
                rVarF2.f316750x = dVar;
                if (view instanceof AbsListView) {
                    kk.e("MicroMsg.MMPopupMenu", "registerForPopupMenu AbsListView", new Object[0]);
                    ((AbsListView) view).setOnItemLongClickListener(new o55.b(rVarF2, onCreateContextMenuListenerD2));
                } else {
                    kk.e("MicroMsg.MMPopupMenu", "registerForPopupMenu normal view", new Object[0]);
                    view.setOnLongClickListener(new o55.c(rVarF2, onCreateContextMenuListenerD2));
                }
            }
            f().L = e.f294693d;
            f().M = f.f294703a;
        }
        SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
    }

    public void m(c75.s0 holder, nz3.p info, int i16) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
        this.f294710d = holder;
        this.f294709c = info;
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ui.improve.item.click.BaseImproveClick");
    }
}
