package rt2;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.s2;

/* loaded from: classes10.dex */
public final class n1 extends c {

    /* renamed from: f, reason: collision with root package name */
    public Window f349494f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // rt2.c
    public void K3(s2 oldMode, s2 newMode) {
        Window window;
        kotlin.jvm.internal.o.g(oldMode, "oldMode");
        kotlin.jvm.internal.o.g(newMode, "newMode");
        super.K3(oldMode, newMode);
        if (oldMode != newMode) {
            if (newMode == s2.FULL_SCREEN_FOCUS) {
                Window window2 = this.f349494f;
                if (window2 != null) {
                    window2.addFlags(1024);
                    return;
                }
                return;
            }
            if (newMode != s2.NORMAL || (window = this.f349494f) == null) {
                return;
            }
            window.clearFlags(1024);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        n0 n0Var = (n0) d05.z.f207384a.a(activity).e(n0.class);
        if (n0Var != null) {
            n0.N3(n0Var, this, 0, 2, null);
        }
        int iH = nk.h(getContext());
        View viewFindViewById = findViewById(R.id.hvf);
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(0, iH, 0, 0);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                int iF = layoutParams2.height;
                if (iF <= 0) {
                    iF = is4.a.f(viewFindViewById.getContext(), R.dimen.f36438ay);
                }
                layoutParams2.height = iF + iH;
            }
            viewFindViewById.setLayoutParams(layoutParams2);
        }
    }
}
