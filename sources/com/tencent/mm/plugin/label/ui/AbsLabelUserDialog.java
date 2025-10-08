package com.tencent.mm.plugin.label.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.b0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import f40.b;
import f40.c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.g;
import oh5.h;
import oh5.n;
import oz2.e;
import oz2.f;
import oz2.j;
import oz2.k;
import oz2.q;
import oz2.t;
import oz2.u;
import oz2.v;
import r05.d;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0004\u001a\u00020\u0003H\u0007\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/label/ui/AbsLabelUserDialog;", "Lr05/d;", "Landroidx/lifecycle/x;", "Loh5/f0;", "checkDismissOnContextDestroy", "Landroid/content/Context;", "uiContext", "Lf40/d;", "uiParamConfig", "Lf40/b;", "dataFetcher", "Lf40/c;", "opCallback", "<init>", "(Landroid/content/Context;Lf40/d;Lf40/b;Lf40/c;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AbsLabelUserDialog extends d implements x {
    public static final /* synthetic */ int K = 0;
    public final g A;
    public final g B;
    public final g C;
    public final g D;
    public final g E;
    public final g F;
    public final g G;
    public final g H;
    public final x0 I;

    /* renamed from: J, reason: collision with root package name */
    public final g f134706J;

    /* renamed from: r, reason: collision with root package name */
    public final f40.d f134707r;

    /* renamed from: s, reason: collision with root package name */
    public final b f134708s;

    /* renamed from: t, reason: collision with root package name */
    public final c f134709t;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f134710u;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f134711v;

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f134712w;

    /* renamed from: x, reason: collision with root package name */
    public int f134713x;

    /* renamed from: y, reason: collision with root package name */
    public int f134714y;

    /* renamed from: z, reason: collision with root package name */
    public final g f134715z;

    public /* synthetic */ AbsLabelUserDialog(Context context, f40.d dVar, b bVar, c cVar, int i16, i iVar) {
        this(context, dVar, (i16 & 4) != 0 ? null : bVar, (i16 & 8) != 0 ? null : cVar);
    }

    @Override // r05.d
    public void B() {
        super.B();
        y0.e(this.I, null, 1, null);
        Object context = getContext();
        y yVar = context instanceof y ? (y) context : null;
        if (yVar != null) {
            m2.j("MicroMsg.AbsLabelUserDialog", "onDismiss: removeObserver to " + getContext(), null);
            yVar.getLifecycle().c(this);
        }
    }

    public final TextView C() {
        return (TextView) ((n) this.B).getValue();
    }

    public final WxRecyclerView D() {
        return (WxRecyclerView) ((n) this.A).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0149 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0156 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0211  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object E(kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.label.ui.AbsLabelUserDialog.E(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object F(int r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.label.ui.AbsLabelUserDialog.F(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object G(int r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.label.ui.AbsLabelUserDialog.G(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @l0(m.ON_DESTROY)
    public final void checkDismissOnContextDestroy() {
        m2.j("MicroMsg.AbsLabelUserDialog", "checkDismissWhenContextDestroy: dialog lifecycle state:" + ((b0) getLifecycle()).f7280c.name(), null);
        if (((b0) getLifecycle()).f7280c != androidx.lifecycle.n.DESTROYED) {
            B();
        }
    }

    @Override // r05.d
    public View y() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.crx, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // r05.d
    public void z() {
        WxRecyclerView wxRecyclerViewD;
        super.z();
        m2.j("MicroMsg.AbsLabelUserDialog", "[" + hashCode() + "] initContentView", null);
        View view = (View) ((n) this.F).getValue();
        if (view != null) {
            view.setOnClickListener(new oz2.m(this));
        }
        WxRecyclerView wxRecyclerViewD2 = D();
        if (wxRecyclerViewD2 != null) {
            wxRecyclerViewD2.setLayoutManager((WxLinearLayoutManager) ((n) this.G).getValue());
        }
        WxRecyclerView wxRecyclerViewD3 = D();
        if ((wxRecyclerViewD3 != null ? wxRecyclerViewD3.getAdapter() : null) == null && (wxRecyclerViewD = D()) != null) {
            wxRecyclerViewD.setAdapter((e) ((n) this.f134706J).getValue());
        }
        WxRecyclerView wxRecyclerViewD4 = D();
        if (wxRecyclerViewD4 != null) {
            wxRecyclerViewD4.N(new oz2.o(this));
        }
        l.d(this.I, null, null, new oz2.n(this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsLabelUserDialog(Context uiContext, f40.d uiParamConfig, b bVar, c cVar) {
        super(uiContext);
        o.g(uiContext, "uiContext");
        o.g(uiParamConfig, "uiParamConfig");
        this.f134707r = uiParamConfig;
        this.f134708s = bVar;
        this.f134709t = cVar;
        this.f134710u = new ArrayList();
        this.f134711v = new ArrayList();
        this.f134712w = new ArrayList();
        this.f134715z = h.a(new v(this));
        this.A = h.a(new u(this));
        this.B = h.a(new oz2.i(this));
        this.C = h.a(new t(this));
        this.D = h.a(new j(this));
        this.E = h.a(new k(this));
        this.F = h.a(new oz2.g(this));
        this.G = h.a(new q(this));
        this.H = h.a(oz2.h.f323321d);
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        this.I = y0.a(((b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a));
        this.f134706J = h.a(new f(this, uiContext));
    }
}
