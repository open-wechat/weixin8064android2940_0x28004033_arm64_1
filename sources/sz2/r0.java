package sz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.m3;

/* loaded from: classes.dex */
public final class r0 implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f359959a;

    public r0(v0 v0Var) {
        this.f359959a = v0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        AppCompatActivity activity = this.f359959a.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.hideVKB();
        }
    }
}
