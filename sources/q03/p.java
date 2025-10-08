package q03;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppLiteUI;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import rd5.t0;
import wq4.dx3;
import wq4.eg4;

/* loaded from: classes9.dex */
public class p extends b93.v {
    public static final l I = new l(null);
    public String A;
    public long B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;

    /* renamed from: x, reason: collision with root package name */
    public String f332071x;

    /* renamed from: y, reason: collision with root package name */
    public String f332072y;

    /* renamed from: z, reason: collision with root package name */
    public String f332073z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s83.c pageAdapter) {
        super(pageAdapter);
        kotlin.jvm.internal.o.g(pageAdapter, "pageAdapter");
        this.f332071x = "";
        this.f332072y = "";
        this.f332073z = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "liteapp";
    }

    private final void R() throws Resources.NotFoundException {
        if (a() && s()) {
            if (this.f13436i == null) {
                ((p1) ((l0) n0.c(l0.class))).getClass();
                x83.o oVar = new x83.o();
                this.f13436i = oVar;
                s83.c cVar = this.f13431d;
                if (cVar != null) {
                    oVar.e(cVar, this, this.f13433f);
                }
            }
            this.f13446s = true;
        }
    }

    public static final void c0(p pVar, String str) {
        pVar.getClass();
        lf0.g gVar = new lf0.g();
        gVar.h("type", "star");
        gVar.h(TPReportKeys.PlayerStep.PLAYER_REASON, str);
        LiteAppCenter.publishGlobalEvent(pVar.B, 0L, "tasks.addTask", gVar);
    }

    @Override // b93.b
    public void B(boolean z16) {
        if (z16) {
            j();
            ((t0) t0.f344539d).g(new n(this));
        }
        super.B(z16);
    }

    @Override // b93.v
    public boolean U(int i16, boolean z16) throws Resources.NotFoundException {
        R();
        return super.U(i16, z16);
    }

    @Override // b93.v
    public void Y(int i16, MultiTaskInfo multiTaskInfo) {
        m2.j("LiteAppMultiTaskHelper", "onMultiTaskInfoChangedInner way:" + i16 + " multiTaskInfo:" + multiTaskInfo, null);
        if (i16 == 1) {
            LiteAppCenter.releaseKeepAlive(this.f332071x, this.f332072y, this.f332073z, 1);
        }
    }

    @Override // b93.v
    public boolean Z() {
        ((t0) t0.f344539d).g(new o(this));
        s83.c cVar = this.f13431d;
        Activity activity = cVar != null ? cVar.getActivity() : null;
        WxaLiteAppLiteUI wxaLiteAppLiteUI = activity instanceof WxaLiteAppLiteUI ? (WxaLiteAppLiteUI) activity : null;
        if (wxaLiteAppLiteUI != null) {
            wxaLiteAppLiteUI.f27622p0 = 1;
            wxaLiteAppLiteUI.R6(180);
        }
        return true;
    }

    public final void d0() {
        Intent intent;
        if (a()) {
            s83.c cVar = this.f13431d;
            if (cVar != null && (intent = cVar.getIntent()) != null) {
                intent.putExtra("disable_swipe_back", true);
            }
            if (cVar != null) {
                cVar.i(false);
            }
        }
    }

    public final void e0(String bizName) {
        Intent intent;
        kotlin.jvm.internal.o.g(bizName, "bizName");
        this.G = bizName;
        int i16 = kotlin.jvm.internal.o.b(bizName, "ask") ? 29 : 28;
        s83.c cVar = this.f13431d;
        if (cVar != null && (intent = cVar.getIntent()) != null) {
            if (!intent.hasExtra(WxaLiteAppInfo.KEY_EXTRA_DATA)) {
                intent = null;
            }
            if (intent != null) {
                Bundle bundleExtra = intent.getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
                intent.putExtra("key_multi_task_common_info", bundleExtra != null ? bundleExtra.getByteArray("key_multi_task_common_info") : null);
                Bundle bundleExtra2 = intent.getBundleExtra(WxaLiteAppInfo.KEY_EXTRA_DATA);
                this.H = bundleExtra2 != null ? bundleExtra2.getString("coverBitmapPath") : null;
            }
        }
        y(i16, "");
        R();
        d0();
    }

    @Override // b93.b, b93.e
    public void j() {
        MultiTaskInfo multiTaskInfo = this.f13397a;
        if (multiTaskInfo != null) {
            eg4 eg4VarE0 = multiTaskInfo.E0();
            eg4VarE0.set(1, this.D);
            eg4VarE0.set(0, this.C);
            eg4VarE0.set(5, this.E);
            dx3 dx3Var = new dx3();
            dx3Var.set(0, this.f332071x);
            dx3Var.set(1, this.f332072y);
            dx3Var.set(2, this.f332073z);
            dx3Var.set(3, this.A);
            byte[] byteArray = dx3Var.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            multiTaskInfo.field_data = byteArray;
        }
    }

    @Override // b93.b
    public boolean x() {
        return true;
    }
}
