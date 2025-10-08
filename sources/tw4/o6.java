package tw4;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.base.MMTagPanel;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class o6 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z6 f367744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMTagPanel f367745e;

    public o6(MMTagPanel mMTagPanel, z6 z6Var) {
        this.f367745e = mMTagPanel;
        this.f367744d = z6Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMTagPanel$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        MMTagPanel mMTagPanel = this.f367745e;
        if (mMTagPanel.f185987q) {
            String editText = mMTagPanel.getEditText();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(editText)) {
                z6 z6Var = this.f367744d;
                if (z6Var != null) {
                    int iF = com.tencent.mm.ui.tools.q3.f(editText);
                    z6Var.getClass();
                    if (iF > 36) {
                        z6Var.getClass();
                        int iA = 36 - com.tencent.mm.ui.tools.q3.a(editText);
                        if (iA < editText.length()) {
                            editText = editText.substring(0, iA);
                        }
                    }
                }
                mMTagPanel.d(editText, true);
                t6 t6Var = mMTagPanel.C;
                if (t6Var != null) {
                    t6Var.d(editText);
                }
                mMTagPanel.g();
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/base/MMTagPanel$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
