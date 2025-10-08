package bd2;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.FinderLiveRecyclerView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import d72.y;
import h72.a0;
import java.util.ArrayList;
import nt0.kc;
import pp2.k9;
import qb2.nc;
import v52.d4;
import v52.e4;
import v52.g4;
import v52.s1;
import v52.u4;
import yc2.m1;
import yc2.p0;
import yc2.q3;

/* loaded from: classes3.dex */
public final class j extends no2.d {

    /* renamed from: a */
    public boolean f14473a;

    /* renamed from: b */
    public TextView f14474b;

    /* renamed from: c */
    public ImageView f14475c;

    /* renamed from: d */
    public View f14476d;

    /* renamed from: e */
    public View f14477e;

    /* renamed from: f */
    public View f14478f;

    /* renamed from: g */
    public boolean f14479g;

    /* renamed from: h */
    public View f14480h;

    /* renamed from: i */
    public final /* synthetic */ q f14481i;

    public j(q qVar) {
        this.f14481i = qVar;
    }

    @Override // no2.d
    public void a(boolean z16) {
        q qVar;
        boolean z17;
        q qVar2 = this.f14481i;
        Context contextB = qVar2.b();
        z zVar = z.f207384a;
        if (!(contextB instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) contextB).a(v.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        v vVar = (v) c1VarA;
        if (!z16 || this.f14479g) {
            if (z16 || !this.f14479g) {
                qVar = qVar2;
            } else {
                u uVar = vVar.f14525i;
                uVar.getClass();
                long jC = kc.c() - uVar.f14511b;
                v vVar2 = uVar.f14519j;
                Activity context = vVar2.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                String chnlExtra = uVar.a(uVar.a(uVar.a(uVar.a(((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).f126840s, "event_type", "2"), "model_operat_type", String.valueOf(uVar.f14517h)), "model_stay_time", String.valueOf(jC)), "active_id", String.valueOf(uVar.f14510a));
                p0 p0Var = (p0) n0.c(p0.class);
                p0Var.getClass();
                kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
                q3 q3Var = q3.X;
                m1 m1Var = m1.f434097d;
                p0.Ma(p0Var, q3Var, "", 0L, null, "temp_33", chnlExtra, null, null, 204, null);
                m2.j(vVar2.f14520d, vVar2.f14525i.hashCode() + "report reportExitSideBar " + uVar.f14517h + ", " + jC + ", " + chnlExtra, null);
                uVar.f14517h = 2;
                uVar.f14518i.clear();
                qVar = qVar2;
                qVar.f14498l = false;
            }
            z17 = z16;
        } else {
            u uVar2 = vVar.f14525i;
            WxRecyclerView wxRecyclerViewC = qVar2.c();
            ArrayList sideBarDataList = qVar2.f14495i;
            i iVar = new i(qVar2);
            uVar2.getClass();
            kotlin.jvm.internal.o.g(sideBarDataList, "sideBarDataList");
            RecyclerView.LayoutManager layoutManager = wxRecyclerViewC.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iW = ((LinearLayoutManager) layoutManager).w();
            RecyclerView.LayoutManager layoutManager2 = wxRecyclerViewC.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            ah0.v.K("SideBarReport", true, new t(iW, ((LinearLayoutManager) layoutManager2).y(), uVar2, sideBarDataList, iVar));
            u uVar3 = vVar.f14525i;
            uVar3.getClass();
            uVar3.f14511b = kc.c();
            v vVar3 = uVar3.f14519j;
            Activity context2 = vVar3.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            String chnlExtra2 = uVar3.a(uVar3.a(uVar3.a(((jz) ((k9) zVar.a((AppCompatActivity) context2).c(k9.class))).f126840s, "event_type", "1"), "model_operat_type", String.valueOf(uVar3.f14516g)), "active_id", String.valueOf(uVar3.f14510a));
            p0 p0Var2 = (p0) n0.c(p0.class);
            p0Var2.getClass();
            kotlin.jvm.internal.o.g(chnlExtra2, "chnlExtra");
            q3 q3Var2 = q3.X;
            m1 m1Var2 = m1.f434097d;
            p0.Ma(p0Var2, q3Var2, "", 0L, null, "temp_33", chnlExtra2, null, null, 204, null);
            m2.j(vVar3.f14520d, vVar3.f14525i.hashCode() + "report reportEnterSideBar " + uVar3.f14516g + ", " + chnlExtra2, null);
            uVar3.f14516g = 2;
            uVar3.f14518i.clear();
            z17 = z16;
            qVar = qVar2;
        }
        vVar.B3(z17);
        if (z17) {
            ImageView imageView = this.f14475c;
            if (imageView != null) {
                imageView.setVisibility(this.f14473a ? 0 : 8);
            }
        } else {
            this.f14473a = false;
            ImageView imageView2 = this.f14475c;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        k kVar = qVar.f14492f;
        if (kVar != null) {
            g4 g4Var = (g4) kVar;
            m2.j("Finder.FinderLiveViewCallback", "sidebar onDragFinished show:" + z17, null);
            q qVar3 = g4Var.f378487d;
            FinderLiveViewCallback finderLiveViewCallback = g4Var.f378486c;
            if (z17) {
                finderLiveViewCallback.f105642d.setCanRefresh(false);
                e4 e4Var = new e4(finderLiveViewCallback, z17);
                FinderLiveRecyclerView finderLiveRecyclerView = finderLiveViewCallback.f105652q;
                finderLiveRecyclerView.post(e4Var);
                qVar3.g(0);
                c2 adapter = finderLiveRecyclerView.getAdapter();
                s1 s1Var = adapter instanceof s1 ? (s1) adapter : null;
                if (s1Var != null) {
                    s1Var.x(finderLiveViewCallback.f105655t.f378679e, true);
                }
            } else {
                finderLiveViewCallback.f105642d.setCanRefresh(true);
                u4 u4Var = finderLiveViewCallback.f105655t;
                FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = u4Var.f378679e;
                if (finderLiveVisitorPluginLayout != null) {
                    finderLiveVisitorPluginLayout.showFromSideBar();
                }
                FinderLiveRecyclerView finderLiveRecyclerView2 = finderLiveViewCallback.f105652q;
                c2 adapter2 = finderLiveRecyclerView2.getAdapter();
                s1 s1Var2 = adapter2 instanceof s1 ? (s1) adapter2 : null;
                if (s1Var2 != null) {
                    s1Var2.C(false, "onDragFinished");
                }
                finderLiveRecyclerView2.post(new d4(finderLiveViewCallback, z17));
                qVar3.g(8);
                c2 adapter3 = finderLiveRecyclerView2.getAdapter();
                s1 s1Var3 = adapter3 instanceof s1 ? (s1) adapter3 : null;
                if (s1Var3 != null) {
                    s1Var3.x(u4Var.f378679e, false);
                }
            }
            LiveRoomControllerStore liveRoomControllerStore = nc.F;
            if (liveRoomControllerStore != null) {
                y.f208552a.i(liveRoomControllerStore, new h72.z(liveRoomControllerStore, z17));
            }
        }
    }

    @Override // no2.d
    public void b(boolean z16) {
        q qVar = this.f14481i;
        Context contextB = qVar.b();
        z zVar = z.f207384a;
        if (!(contextB instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f14479g = ((v) zVar.a((AppCompatActivity) contextB).a(v.class)).f14521e;
        Context contextB2 = qVar.b();
        z zVar2 = z.f207384a;
        if (!(contextB2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((v) zVar2.a((AppCompatActivity) contextB2).a(v.class)).B3(true);
        k kVar = qVar.f14492f;
        if (kVar != null) {
            g4 g4Var = (g4) kVar;
            m2.j("Finder.FinderLiveViewCallback", "sidebar onDragStarted toShow:" + z16, null);
            if (z16) {
                FinderLiveViewCallback finderLiveViewCallback = g4Var.f378486c;
                FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = finderLiveViewCallback.f105655t.f378679e;
                if (finderLiveVisitorPluginLayout != null) {
                    finderLiveVisitorPluginLayout.clearForSideBar();
                }
                c2 adapter = finderLiveViewCallback.f105652q.getAdapter();
                s1 s1Var = adapter instanceof s1 ? (s1) adapter : null;
                if (s1Var != null) {
                    s1Var.C(true, "onDragStarted");
                }
            }
            g4Var.f378487d.g(8);
            LiveRoomControllerStore liveRoomControllerStore = nc.F;
            if (liveRoomControllerStore != null) {
                y.f208552a.i(liveRoomControllerStore, new a0(liveRoomControllerStore, z16));
            }
        }
    }
}
