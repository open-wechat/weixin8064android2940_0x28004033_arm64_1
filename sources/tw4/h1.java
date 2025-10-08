package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMAutoCompleteTextView;

/* loaded from: classes.dex */
public class h1 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MMAutoCompleteTextView f367649d;

    public h1(MMAutoCompleteTextView mMAutoCompleteTextView) {
        this.f367649d = mMAutoCompleteTextView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        int i16 = MMAutoCompleteTextView.f185707e;
        this.f367649d.a();
    }
}
