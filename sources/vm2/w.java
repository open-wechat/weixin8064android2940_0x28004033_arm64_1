package vm2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import b32.a1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import j42.o0;
import ph5.c1;
import pp2.f5;
import pp2.k9;
import pp2.m9;
import wq4.al2;
import y42.l0;
import y42.t2;

/* loaded from: classes2.dex */
public final class w extends b {

    /* renamed from: h, reason: collision with root package name */
    public final int f384667h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AppCompatActivity activity, FinderJumperView jumpView, int i16) {
        super(activity, jumpView);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        this.f384667h = i16;
    }

    @Override // vm2.b, vm2.j0
    public void b() {
        String str = this.f384667h == 57 ? "pages/profile/entry" : "pages/audio-profile/entry";
        ((f5) n0.c(f5.class)).getClass();
        m9.a(a1.f11528a, this.f384639d, "wxalitef1d58076d58fb4e8cc6bed37a19a4534", str, "{\"mode\":\"selector\"}", false, false, false, new t(this), 112, null);
    }

    @Override // vm2.b
    public void d(FinderJumpInfo jumpInfo) throws Resources.NotFoundException {
        String string;
        String wording;
        String wording2;
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        super.d(jumpInfo);
        int i16 = this.f384667h;
        String str = "";
        AppCompatActivity appCompatActivity = this.f384639d;
        if (i16 == 57) {
            Resources resources = appCompatActivity.getResources();
            Object[] objArr = new Object[1];
            FinderJumpInfo finderJumpInfo = this.f384641f;
            if (finderJumpInfo != null && (wording2 = finderJumpInfo.getWording()) != null) {
                str = wording2;
            }
            objArr[0] = str;
            string = resources.getString(R.string.loz, objArr);
        } else {
            Resources resources2 = appCompatActivity.getResources();
            Object[] objArr2 = new Object[1];
            FinderJumpInfo finderJumpInfo2 = this.f384641f;
            if (finderJumpInfo2 != null && (wording = finderJumpInfo2.getWording()) != null) {
                str = wording;
            }
            objArr2[0] = str;
            string = resources2.getString(R.string.loy, objArr2);
        }
        kotlin.jvm.internal.o.d(string);
        FinderJumperView.c(this.f384640e, string, false, 2, null);
    }

    @Override // vm2.b
    public void f() throws Resources.NotFoundException {
        super.f();
        AppCompatActivity activity = this.f384639d;
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(R.dimen.f36539dj);
        FinderJumperView finderJumperView = this.f384640e;
        finderJumperView.setMinimumHeight(dimensionPixelSize);
        int i16 = this.f384667h;
        if (i16 == 57) {
            finderJumperView.setDefaultIconId(R.raw.icons_filled_music3_regular);
            finderJumperView.setFilledIconId(R.raw.icons_filled_music3_regular);
        } else {
            finderJumperView.setDefaultIconId(R.raw.icons_outlined_audio_fav);
            finderJumperView.setFilledIconId(R.raw.icons_outlined_audio_fav);
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) ((k9) d05.z.f207384a.a(activity).c(k9.class))).J3();
        o0.b(this.f384640e, null, "post_selected_music_audio", 0, c1.j(new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("behaviour_session_id", al2VarJ3.getString(0)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("jump_business_type", Integer.valueOf(i16))), null, 21, null);
    }

    @Override // vm2.b
    public void k() {
        hp2.j.f264186a.a(this.f384639d, ph5.c0.i(new hp2.f(1, 0, 0, new u(this), null, 22, null), new hp2.f(2, R.color.Red_100, 0, new v(this), null, 20, null)), null);
    }

    public void l() {
        FinderJumpInfo finderJumpInfo = this.f384641f;
        if (finderJumpInfo != null) {
            t2 t2Var = t2.f429717a;
            AppCompatActivity appCompatActivity = this.f384639d;
            l0 l0Var = new l0(finderJumpInfo);
            com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
            sVar.f135536d = new z42.g(this.f384639d);
            l0Var.R = sVar;
            t2.g(t2Var, appCompatActivity, l0Var, 0, null, 12, null);
        }
    }
}
