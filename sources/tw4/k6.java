package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMTagPanel;

/* loaded from: classes3.dex */
public class k6 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMTagPanel f367708d;

    public k6(MMTagPanel mMTagPanel) {
        this.f367708d = mMTagPanel;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        t6 t6Var;
        if (!z16 || (t6Var = this.f367708d.C) == null) {
            return;
        }
        t6Var.c();
    }
}
