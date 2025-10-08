package mi0;

import android.view.MotionEvent;
import android.view.View;
import android.widget.RadioButton;
import com.tencent.mm.live.core.core.trtc.widget.MultiLineRadioGroup;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class a implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ View f305360d;

    /* renamed from: e */
    public final /* synthetic */ MultiLineRadioGroup f305361e;

    public a(MultiLineRadioGroup multiLineRadioGroup, View view) {
        this.f305361e = multiLineRadioGroup;
        this.f305360d = view;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/core/trtc/widget/MultiLineRadioGroup$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        View view2 = this.f305360d;
        ((RadioButton) view2).setChecked(true);
        MultiLineRadioGroup multiLineRadioGroup = this.f305361e;
        MultiLineRadioGroup.a(multiLineRadioGroup, (RadioButton) view2);
        multiLineRadioGroup.getClass();
        ie0.a.i(true, this, "com/tencent/mm/live/core/core/trtc/widget/MultiLineRadioGroup$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
