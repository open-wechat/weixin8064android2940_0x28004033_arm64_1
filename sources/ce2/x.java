package ce2;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI;
import com.tencent.mm.ui.rc;

/* loaded from: classes.dex */
public final class x implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f23238a;

    public x(z zVar) {
        this.f23238a = zVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        z zVar = this.f23238a;
        zVar.I3(intent);
        AppCompatActivity activity = zVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWhiteListUI");
        ((FinderLiveVisitorWhiteListUI) activity).W6(true);
    }
}
