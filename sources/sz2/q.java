package sz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.m3;

/* loaded from: classes.dex */
public final class q implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f359951a;

    public q(t tVar) {
        this.f359951a = tVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        AppCompatActivity activity = this.f359951a.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.hideVKB();
        }
    }
}
