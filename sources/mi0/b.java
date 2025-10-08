package mi0;

import android.view.MotionEvent;
import android.view.View;
import android.widget.RadioButton;
import com.tencent.mm.live.core.core.trtc.widget.MultiLineRadioGroup;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class b implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ RadioButton f305362d;

    /* renamed from: e */
    public final /* synthetic */ MultiLineRadioGroup f305363e;

    public b(MultiLineRadioGroup multiLineRadioGroup, RadioButton radioButton) {
        this.f305363e = multiLineRadioGroup;
        this.f305362d = radioButton;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/core/trtc/widget/MultiLineRadioGroup$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        RadioButton radioButton = this.f305362d;
        radioButton.setChecked(true);
        MultiLineRadioGroup multiLineRadioGroup = this.f305363e;
        MultiLineRadioGroup.a(multiLineRadioGroup, radioButton);
        multiLineRadioGroup.getClass();
        ie0.a.i(true, this, "com/tencent/mm/live/core/core/trtc/widget/MultiLineRadioGroup$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
