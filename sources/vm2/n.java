package vm2;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import oe2.o1;
import oe2.p1;
import oe2.z3;

/* loaded from: classes2.dex */
public final class n extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity, FinderJumperView jumpView) {
        super(activity, jumpView);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
    }

    @Override // vm2.b
    public void d(FinderJumpInfo jumpInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        super.d(jumpInfo);
        String wording = jumpInfo.getWording();
        if (wording == null) {
            wording = "";
        }
        FinderJumperView finderJumperView = this.f384640e;
        FinderJumperView.c(finderJumperView, wording, false, 2, null);
        p1 p1Var = p1.f319052a;
        p1Var.e().c(new z3(jumpInfo.getIcon_url(), f40.f119622f), finderJumperView.getIconDefaultIv(), p1Var.h(o1.f319036r));
    }

    @Override // vm2.b
    public void f() throws Resources.NotFoundException {
        super.f();
        FinderJumperView finderJumperView = this.f384640e;
        finderJumperView.setVisibility(0);
        finderJumperView.setDefaultTitle("");
        finderJumperView.setDefaultIconId(0);
        finderJumperView.setFilledIconId(0);
    }
}
