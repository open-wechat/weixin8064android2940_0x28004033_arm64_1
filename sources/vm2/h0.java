package vm2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import b32.a1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import dz0.na;
import fk2.p5;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.m9;
import rg0.j1;
import wq4.al2;
import wq4.bx3;
import wq4.of2;
import wq4.qw3;
import wq4.w26;
import y42.l0;
import y42.t2;

/* loaded from: classes2.dex */
public final class h0 extends b {

    /* renamed from: i, reason: collision with root package name */
    public static final d0 f384652i = new d0(null);

    /* renamed from: m, reason: collision with root package name */
    public static final oh5.g f384653m = oh5.h.a(c0.f384644d);

    /* renamed from: h, reason: collision with root package name */
    public final al2 f384654h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(AppCompatActivity activity, FinderJumperView jumpView) {
        super(activity, jumpView);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        this.f384654h = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
    }

    @Override // vm2.b, vm2.j0
    public void b() {
        char c16;
        if (f384652i.b()) {
            bx3 bx3Var = (bx3) ((oh5.n) f384653m).getValue();
            ((f5) n0.c(f5.class)).getClass();
            m9.a(a1.f11528a, this.f384639d, bx3Var.f395971d, bx3Var.f395972e, bx3Var.f395973f, false, false, false, new e0(this), 112, null);
            return;
        }
        AppCompatActivity activity = this.f384639d;
        kotlin.jvm.internal.o.g(activity, "activity");
        hp2.o oVarN3 = ((PostMainUIC) d05.z.f207384a.a(activity).a(PostMainUIC.class)).N3();
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) n0.c(na.class))).getClass();
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderTencentVideoChooseLink");
        if (x8.K0(strD)) {
            strD = "https://m.v.qq.com/video/selection/index.html";
        }
        of2 of2Var = oVarN3.f264199J;
        boolean z16 = true;
        char c17 = '&';
        if (of2Var != null && of2Var.getInteger(0) == 1) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strD);
            sb6.append("?" + ("businessType=" + of2Var + "?.businessType"));
            strD = sb6.toString();
            c16 = '&';
        } else {
            c16 = '?';
        }
        String string = of2Var != null ? of2Var.getString(1) : null;
        if (!(string == null || string.length() == 0)) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(strD);
            sb7.append(c16 + ("cid=" + of2Var + "?.cid"));
            strD = sb7.toString();
            c16 = '&';
        }
        String string2 = of2Var != null ? of2Var.getString(2) : null;
        if (string2 != null && string2.length() != 0) {
            z16 = false;
        }
        if (z16) {
            c17 = c16;
        } else {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(strD);
            sb8.append(c16 + ("lid=" + of2Var + "?.lid"));
            strD = sb8.toString();
        }
        String str = strD + c17 + "callBackKey=" + z2.a(strD);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(activity, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // vm2.b
    public boolean c() {
        return f384652i.a(this.f384639d);
    }

    @Override // vm2.b
    public void d(FinderJumpInfo jumpInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        super.d(jumpInfo);
        String wording = jumpInfo.getWording();
        if (wording == null) {
            wording = "";
        }
        FinderJumperView.c(this.f384640e, wording, false, 2, null);
    }

    @Override // vm2.b
    public void f() throws Resources.NotFoundException {
        super.f();
        boolean zB = f384652i.b();
        FinderJumperView finderJumperView = this.f384640e;
        if (!zB) {
            finderJumperView.setFilledIconId(R.drawable.f38662c70);
            finderJumperView.setFilledIconColor(0);
            return;
        }
        AppCompatActivity appCompatActivity = this.f384639d;
        String string = appCompatActivity.getResources().getString(R.string.f7z);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        finderJumperView.setDefaultTitle(string);
        finderJumperView.setFilledIconId(R.raw.icons_filled_square_play);
        finderJumperView.setFilledIconColor(appCompatActivity.getResources().getColor(R.color.f35342m));
    }

    @Override // vm2.b
    public void j() throws JSONException {
        this.f384654h.set(5, 74);
        p5.e(p5.f230556a, this.f384654h, "button_post_choose_tencentVideo", 0, null, false, 24, null);
    }

    @Override // vm2.b
    public void k() {
        hp2.j.f264186a.a(this.f384639d, ph5.c0.i(new hp2.f(1, 0, 0, new f0(this), null, 22, null), new hp2.f(2, R.color.Red_100, 0, new g0(this), null, 20, null)), null);
    }

    public final w26 l(int i16, int i17, JSONObject jSONObject) {
        w26 w26Var = new w26();
        w26Var.set(1, Integer.valueOf(i16));
        w26Var.set(2, Integer.valueOf(i17));
        qw3 qw3Var = new qw3();
        qw3Var.set(0, jSONObject.optString("iconUrl"));
        qw3Var.set(1, jSONObject.optString("wording"));
        w26Var.set(5, qw3Var);
        w26Var.set(0, 1);
        return w26Var;
    }

    public void m() {
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if ((weakReferenceK != null ? (Activity) weakReferenceK.get() : null) == null) {
            weakReferenceK = com.tencent.mm.app.x.INSTANCE.j();
        }
        Object element = a3.f181960a;
        if ((weakReferenceK != null ? (Activity) weakReferenceK.get() : null) != null) {
            element = weakReferenceK.get();
        }
        FinderJumpInfo finderJumpInfo = this.f384641f;
        if (finderJumpInfo != null) {
            t2 t2Var = t2.f429717a;
            kotlin.jvm.internal.o.f(element, "element");
            l0 l0Var = new l0(finderJumpInfo);
            l0Var.f429628r = 6;
            l0Var.f429629s = 2;
            l0Var.f429625o = "commentScene=" + this.f384654h.getInteger(5);
            t2.g(t2Var, (Context) element, l0Var, 0, null, 12, null);
        }
    }
}
