package mi0;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import com.tencent.mm.live.core.core.trtc.widget.MultiLineRadioGroup;

/* loaded from: classes6.dex */
public class c implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiLineRadioGroup f305364a;

    public c(MultiLineRadioGroup multiLineRadioGroup, a aVar) {
        this.f305364a = multiLineRadioGroup;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        View viewFindViewById;
        MultiLineRadioGroup multiLineRadioGroup = this.f305364a;
        if (multiLineRadioGroup.f64571f) {
            return;
        }
        multiLineRadioGroup.f64571f = true;
        int i16 = multiLineRadioGroup.f64569d;
        if (i16 != -1 && (viewFindViewById = multiLineRadioGroup.findViewById(i16)) != null && (viewFindViewById instanceof RadioButton)) {
            ((RadioButton) viewFindViewById).setChecked(false);
        }
        multiLineRadioGroup.f64571f = false;
        multiLineRadioGroup.setCheckedId(compoundButton.getId());
    }
}
