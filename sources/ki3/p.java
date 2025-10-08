package ki3;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class p implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ui3.z f290172d;

    /* renamed from: e, reason: collision with root package name */
    public final EditorInputView f290173e;

    /* renamed from: f, reason: collision with root package name */
    public final RelativeLayout f290174f;

    /* renamed from: g, reason: collision with root package name */
    public final int f290175g;

    public p(ViewGroup parent, ui3.z status, EditorInputView inputPanel) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(inputPanel, "inputPanel");
        this.f290172d = status;
        this.f290173e = inputPanel;
        View viewFindViewById = parent.findViewById(R.id.d7q);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        this.f290174f = relativeLayout;
        this.f290175g = 4;
        relativeLayout.setOnClickListener(this);
        inputPanel.setConfirmBtnBg(R.drawable.b47);
        inputPanel.setOnVisibleChangeCallback(new n(this));
        inputPanel.setTipCallback(new o(this));
        Point pointB = nk.b(parent.getContext());
        float f16 = pointB.y;
        float f17 = pointB.x;
        float f18 = f16 / f17;
        float f19 = f16 / 2.18f;
        float f26 = (f17 - f19) / 2;
        if (f18 <= 1.78f) {
            inputPanel.d(f19, f26);
        } else {
            if (f18 >= 2.18f) {
                return;
            }
            inputPanel.d(f19, f26);
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorInputView editorInputView = this.f290173e;
        if (!(editorInputView.getVisibility() == 0)) {
            return false;
        }
        editorInputView.setShow(false);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditAddTipPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorInputView editorInputView = this.f290173e;
        editorInputView.mode = 1;
        editorInputView.setShow(true);
        int[] iArr = EditorInputView.N;
        editorInputView.e("", -1, 0);
        yi3.h.f437076a.b(18);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditAddTipPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void reset() {
        RelativeLayout relativeLayout = this.f290174f;
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = lk.a(relativeLayout.getContext(), 44);
        relativeLayout.setVisibility(this.f290175g);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290174f.setVisibility(i16);
    }
}
