package xq0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes6.dex */
public final class l1 implements ki3.r2, View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f426507d;

    /* renamed from: e, reason: collision with root package name */
    public final z f426508e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f426509f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f426510g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f426511h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f426512i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f426513m;

    public l1(ViewGroup bottomContainer, z controller) {
        kotlin.jvm.internal.o.g(bottomContainer, "bottomContainer");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f426507d = bottomContainer;
        this.f426508e = controller;
        oh5.i iVar = oh5.i.f319905f;
        this.f426509f = oh5.h.b(iVar, new j1(this));
        this.f426510g = oh5.h.b(iVar, new i1(this));
        this.f426511h = oh5.h.b(iVar, new k1(this));
        this.f426512i = oh5.h.b(iVar, new f1(this));
    }

    public final void a() {
        View view = (View) this.f426509f.getValue();
        if (view != null) {
            view.setEnabled(false);
        }
        View view2 = (View) this.f426510g.getValue();
        if (view2 != null) {
            view2.setEnabled(false);
        }
        View view3 = (View) this.f426511h.getValue();
        if (view3 != null) {
            view3.setEnabled(false);
        }
        SideBarItemView sideBarItemViewC = c();
        if (sideBarItemViewC != null) {
            sideBarItemViewC.setEnabled(false);
        }
        ViewGroup viewGroup = this.f426507d;
        viewGroup.animate().cancel();
        viewGroup.animate().alpha(0.8f).setDuration(300L).start();
    }

    public final void b() {
        View view = (View) this.f426509f.getValue();
        if (view != null) {
            view.setEnabled(true);
        }
        View view2 = (View) this.f426510g.getValue();
        if (view2 != null) {
            view2.setEnabled(true);
        }
        View view3 = (View) this.f426511h.getValue();
        if (view3 != null) {
            view3.setEnabled(true);
        }
        SideBarItemView sideBarItemViewC = c();
        if (sideBarItemViewC != null) {
            sideBarItemViewC.setEnabled(true);
        }
        ViewGroup viewGroup = this.f426507d;
        viewGroup.animate().cancel();
        viewGroup.animate().alpha(1.0f).setDuration(300L).start();
    }

    public final SideBarItemView c() {
        return (SideBarItemView) this.f426512i.getValue();
    }

    public final void d(boolean z16) {
        js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.j5(m7Var, !z16, null), 3, null);
        int i16 = z16 ? R.drawable.cws : R.drawable.d4u;
        SideBarItemView sideBarItemViewC = c();
        if (sideBarItemViewC != null) {
            sideBarItemViewC.setImageResource(i16);
        }
        this.f426513m = z16;
    }

    public final void e() {
        View view = (View) this.f426509f.getValue();
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "showButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "showButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = (View) this.f426510g.getValue();
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "showButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "showButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = (View) this.f426511h.getValue();
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "showButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "showButtons", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SideBarItemView sideBarItemViewC = c();
        if (sideBarItemViewC == null) {
            return;
        }
        sideBarItemViewC.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view == null) {
            ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int id6 = view.getId();
        if (id6 == R.id.shn) {
            ViewGroup viewGroup = this.f426507d;
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(viewGroup.getContext(), 1, true);
            i1Var.q(is4.a.r(viewGroup.getContext(), R.string.o8n), 17, 0);
            i1Var.f198461i = g1.f426368d;
            i1Var.f198469q = new h1(i1Var, this);
            i1Var.u();
        } else if (id6 == R.id.shm) {
            a();
            ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) this.f426508e;
            shootComposingPluginLayout.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "reportJump2VideoCropPageForMaterialImportPreview", null);
            ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
            js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.q5(m7Var, null), 3, null);
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            Map mapDa = m7Var.da();
            mapDa.put("view_id", "sc_asset_generate_crop");
            ((kq1.a) vVar).Qb("sc_asset_generate_crop", null, mapDa, 6, false);
            jr0.z7 z7Var = shootComposingPluginLayout.f65472v;
            e6 e6Var = new e6(shootComposingPluginLayout);
            z7Var.getClass();
            e1 e1Var = z7Var.M1;
            if (e1Var != null) {
                if (e1Var.d()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaterialImportHelper", "enterImportCrop: importPreviewState " + e1Var.f426317b, null);
                    e1Var.f(d0.f426284m);
                    kotlinx.coroutines.l.d(e1Var.f426320e, null, null, new k0(e1Var, e6Var, null), 3, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaterialImportHelper", "enterImportCrop: importPreviewState " + e1Var.f426317b, null);
                    e6Var.invoke(null);
                }
            }
        } else if (id6 == R.id.hqz) {
            a();
            ShootComposingPluginLayout shootComposingPluginLayout2 = (ShootComposingPluginLayout) this.f426508e;
            shootComposingPluginLayout2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "reportJump2VideoPostPageForMaterialImportPreview", null);
            bv4.m mVarC = bv4.n0.c(w00.e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            w00.e.t2((w00.e) mVarC, "SCAssetGenerateToPost", "MJShootComposing", ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ma(), 0, 8, null);
            RecordConfigProvider recordConfigProvider = shootComposingPluginLayout2.f65455J;
            if (recordConfigProvider != null) {
                shootComposingPluginLayout2.v0(true, new h6(recordConfigProvider, shootComposingPluginLayout2, null));
            }
        } else if (id6 == R.id.shl) {
            ((js0.o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
            js0.m7 m7Var2 = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
            kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new js0.s5(m7Var2, null), 3, null);
            lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
            Map mapDa2 = m7Var2.da();
            mapDa2.put("view_id", "sc_asset_generate_beauty_makeup");
            ((kq1.a) vVar2).Qb("sc_asset_generate_beauty_makeup", null, mapDa2, 6, false);
            a();
            SideBarItemView sideBarItemViewC = c();
            if (sideBarItemViewC != null) {
                sideBarItemViewC.performHapticFeedback(6);
            }
            this.f426508e.setShouldDisableBeautyAndMakeup(!this.f426513m);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/MaterialImportPreviewUIPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        ViewGroup viewGroup = this.f426507d;
        viewGroup.addView(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ebp, viewGroup, false));
        View view = (View) this.f426509f.getValue();
        if (view != null) {
            view.setOnClickListener(this);
        }
        View view2 = (View) this.f426510g.getValue();
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        View view3 = (View) this.f426511h.getValue();
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        SideBarItemView sideBarItemViewC = c();
        if (sideBarItemViewC != null) {
            sideBarItemViewC.setOnClickListener(this);
        }
        d(this.f426513m);
        viewGroup.setVisibility(8);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f426507d.setVisibility(i16);
    }
}
