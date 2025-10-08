package v9;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.material.internal.CheckableImageButton;

/* loaded from: classes12.dex */
public class a extends g4.c {

    /* renamed from: e */
    public final /* synthetic */ CheckableImageButton f380258e;

    public a(CheckableImageButton checkableImageButton) {
        this.f380258e = checkableImageButton;
    }

    @Override // g4.c
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.f380258e.isChecked());
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        lVar.m(true);
        lVar.f258879a.setChecked(this.f380258e.isChecked());
    }
}
