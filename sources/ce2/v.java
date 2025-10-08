package ce2;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI;
import com.tencent.mm.ui.rc;
import wq4.s62;

/* loaded from: classes.dex */
public final class v implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f23236a;

    public v(z zVar) {
        this.f23236a = zVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        byte[] byteArrayExtra;
        z zVar = this.f23236a;
        if (intent != null && (byteArrayExtra = intent.getByteArrayExtra("KEY_PARAMS_WHITE_LIST")) != null) {
            s62 s62Var = new s62();
            s62Var.parseFrom(byteArrayExtra);
            zVar.G3(s62Var);
        }
        AppCompatActivity activity = zVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
        ((FinderLiveVisitorWhiteListUI) activity).W6(true);
    }
}
