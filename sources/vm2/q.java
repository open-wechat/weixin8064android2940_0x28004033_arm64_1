package vm2;

import android.content.Intent;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.finder.feed.ui.FinderEmojiSelectUI;
import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import dz0.na;
import fk2.p5;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class q extends b {

    /* renamed from: h, reason: collision with root package name */
    public final s1 f384664h;

    /* renamed from: i, reason: collision with root package name */
    public final al2 f384665i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity, FinderJumperView jumpView) {
        super(activity, jumpView);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        this.f384665i = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        this.f384664h = b32.h.f11556a.b(np2.c.e(activity));
    }

    @Override // vm2.b, vm2.j0
    public void b() {
        s1 s1Var = this.f384664h;
        String strE = s1Var != null ? s1Var.field_username : null;
        AppCompatActivity activity = this.f384639d;
        if (strE == null) {
            strE = np2.c.e(activity);
        }
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) n0.c(na.class))).getClass();
        kotlin.jvm.internal.o.g(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) FinderEmojiSelectUI.class);
        intent.putExtra("finder_username", strE);
        activity.startActivityForResult(intent, 20004);
    }

    @Override // vm2.b
    public boolean c() {
        return ((rj2.p) ((w00.e) n0.c(w00.e.class))).Ra(this.f384664h);
    }

    @Override // vm2.b
    public void d(FinderJumpInfo jumpInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        super.d(jumpInfo);
        String string = this.f384639d.getResources().getString(R.string.evg);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        FinderJumperView.c(this.f384640e, string + '\uff1a' + jumpInfo.getWording(), false, 2, null);
    }

    @Override // vm2.b
    public void f() throws Resources.NotFoundException {
        super.f();
        String string = this.f384639d.getResources().getString(R.string.evg);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        FinderJumperView finderJumperView = this.f384640e;
        finderJumperView.setDefaultTitle(string);
        finderJumperView.setDefaultIconId(R.raw.icons_outlined_sticker);
        finderJumperView.setFilledIconId(R.raw.icons_outlined_sticker);
    }

    @Override // vm2.b
    public void j() throws JSONException {
        this.f384665i.set(5, 74);
        p5.e(p5.f230556a, this.f384665i, "button_post_choose_emoji", 0, null, false, 24, null);
    }

    @Override // vm2.b
    public void k() {
        hp2.j.f264186a.a(this.f384639d, ph5.c0.i(new hp2.f(1, 0, 0, new o(this), null, 22, null), new hp2.f(2, R.color.Red_100, 0, new p(this), null, 20, null)), null);
    }

    public void l() {
        NativeInfo native_info;
        String necessary_params;
        FinderJumpInfo finderJumpInfo = this.f384641f;
        if (finderJumpInfo == null || (native_info = finderJumpInfo.getNative_info()) == null || (necessary_params = native_info.getNecessary_params()) == null) {
            return;
        }
        try {
            String strOptString = new JSONObject(necessary_params).optString("productId");
            kotlin.jvm.internal.o.d(strOptString);
            vj.c0 c0Var = new vj.c0(strOptString);
            c0Var.f383223f = 0;
            ((t3) ((p6) n0.c(p6.class))).aa(this.f384639d, c0Var);
        } catch (JSONException unused) {
        }
    }
}
