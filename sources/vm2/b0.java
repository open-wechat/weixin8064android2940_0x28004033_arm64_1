package vm2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import b32.a1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import pp2.f5;
import pp2.m9;

/* loaded from: classes2.dex */
public final class b0 extends b {

    /* renamed from: h, reason: collision with root package name */
    public final int f384643h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(AppCompatActivity activity, FinderJumperView jumpView, int i16) {
        super(activity, jumpView);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        this.f384643h = i16;
    }

    @Override // vm2.b, vm2.j0
    public void b() {
        String strConcat = "jumpType=".concat(this.f384643h == 34 ? "1" : "2");
        oh5.g gVar = c70.f119444a;
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) c70.F).getValue()).p()).booleanValue();
        ((f5) n0.c(f5.class)).getClass();
        m9.a(a1.f11528a, this.f384639d, "wxaliteb74f4307807cc9004781ffe66f3b87c3", "pages/EventPicker", strConcat, zBooleanValue, false, false, new x(this), 96, null);
    }

    @Override // vm2.b
    public void d(FinderJumpInfo jumpInfo) throws Resources.NotFoundException {
        String wording;
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        super.d(jumpInfo);
        FinderJumpInfo finderJumpInfo = this.f384641f;
        if (finderJumpInfo == null || (wording = finderJumpInfo.getWording()) == null) {
            wording = "";
        }
        FinderJumperView.c(this.f384640e, wording, false, 2, null);
    }

    @Override // vm2.b
    public void f() throws Resources.NotFoundException {
        super.f();
        int i16 = this.f384643h;
        FinderJumperView finderJumperView = this.f384640e;
        if (i16 == 34) {
            finderJumperView.setDefaultIconId(R.raw.finder_mini_game_regular);
            finderJumperView.setFilledIconId(R.raw.finder_mini_game_filled);
        } else {
            finderJumperView.setDefaultIconId(R.raw.finder_playlist_regular);
            finderJumperView.setFilledIconId(R.raw.finder_playlist_filled);
        }
    }

    @Override // vm2.b
    public void k() {
        hp2.j.f264186a.a(this.f384639d, ph5.c0.i(new hp2.f(1, 0, 0, new y(this), null, 22, null), new hp2.f(6, 0, 0, new z(this), null, 22, null), new hp2.f(2, 0, 0, new a0(this), null, 22, null)), null);
    }
}
