package ce2;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI;
import com.tencent.mm.plugin.finder.feed.ui.yc;
import com.tencent.mm.ui.rc;
import wq4.s62;

/* loaded from: classes.dex */
public final class a0 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f23183a;

    public a0(e0 e0Var) {
        this.f23183a = e0Var;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        byte[] byteArrayExtra;
        e0 e0Var = this.f23183a;
        if (intent != null && (byteArrayExtra = intent.getByteArrayExtra("KEY_PARAMS_WHITE_LIST")) != null) {
            s62 s62Var = new s62();
            s62Var.parseFrom(byteArrayExtra);
            e0Var.G3(s62Var);
        }
        AppCompatActivity activity = e0Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
        yc ycVar = FinderLiveVisitorWhiteListUI.C;
        ((FinderLiveVisitorWhiteListUI) activity).W6(false);
    }
}
