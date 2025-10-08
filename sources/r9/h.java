package r9;

import android.widget.CompoundButton;
import com.google.android.material.chip.ChipGroup;

/* loaded from: classes12.dex */
public class h implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChipGroup f343442a;

    public h(ChipGroup chipGroup, g gVar) {
        this.f343442a = chipGroup;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        ChipGroup chipGroup = this.f343442a;
        if (chipGroup.f26116p) {
            return;
        }
        int id6 = compoundButton.getId();
        if (!z16) {
            if (chipGroup.f26115o == id6) {
                chipGroup.setCheckedId(-1);
            }
        } else {
            int i16 = chipGroup.f26115o;
            if (i16 != -1 && i16 != id6 && chipGroup.f26112i) {
                chipGroup.b(i16, false);
            }
            chipGroup.setCheckedId(id6);
        }
    }
}
