package nb3;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.wj;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes12.dex */
public final class d extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final g f309639d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f309640e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f309639d = h.a(new c(this));
    }

    public final void I3() {
        View currentFocus = getActivity().getWindow().getCurrentFocus();
        if (currentFocus != null) {
            int[] iArr = new int[2];
            currentFocus.getLocationInWindow(iArr);
            ViewParent parent = currentFocus.getParent();
            int height = iArr[1] + currentFocus.getHeight() + wj.a(currentFocus);
            if (parent instanceof ViewGroup) {
                int[] iArr2 = new int[2];
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.getLocationInWindow(iArr2);
                height = iArr2[1] + viewGroup.getHeight();
            }
            View decorView = getActivity().getWindow().getDecorView();
            o.f(decorView, "getDecorView(...)");
            Rect rect = new Rect();
            decorView.getWindowVisibleDisplayFrame(rect);
            int i16 = height - rect.bottom;
            int i17 = -is4.a.b(getContext(), 56);
            if (i16 > i17) {
                int scrollY = (i16 + J3().getScrollY()) - i17;
                ScrollView scrollViewJ3 = J3();
                if (scrollViewJ3 != null) {
                    scrollViewJ3.post(new a(scrollY, this));
                }
            }
        }
    }

    public final ScrollView J3() {
        return (ScrollView) ((n) this.f309639d).getValue();
    }

    public final void K3(boolean z16) {
        m2.j("MicroMsg.KeyboardInputChangeUIC", "onFocusChange() called with: focus = " + z16 + " isKeyboardShow:" + this.f309640e, null);
        if (z16 && this.f309640e) {
            I3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        InputPanelLinearLayout inputPanelLinearLayout = (InputPanelLinearLayout) findViewById(R.id.keyboard_change_input_panel);
        if (inputPanelLinearLayout != null) {
            inputPanelLinearLayout.a(new b(this));
        }
    }
}
