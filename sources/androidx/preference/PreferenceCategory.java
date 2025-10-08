package androidx.preference;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
    }

    @Override // androidx.preference.Preference
    public boolean H() {
        return !super.m();
    }

    @Override // androidx.preference.Preference
    public boolean m() {
        return false;
    }

    @Override // androidx.preference.Preference
    public void r(f0 f0Var) {
        super.r(f0Var);
        if (Build.VERSION.SDK_INT >= 28) {
            f0Var.itemView.setAccessibilityHeading(true);
        }
    }

    @Override // androidx.preference.Preference
    public void w(h4.l lVar) {
        if (Build.VERSION.SDK_INT < 28) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = lVar.f258879a.getCollectionItemInfo();
            h4.k kVar = collectionItemInfo != null ? new h4.k(collectionItemInfo) : null;
            if (kVar == null) {
                return;
            }
            Object obj = kVar.f258877a;
            lVar.o(h4.k.a(((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowIndex(), ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowSpan(), ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnIndex(), ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnSpan(), true, ((AccessibilityNodeInfo.CollectionItemInfo) obj).isSelected()));
        }
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, w3.r.a(context, R.attr.f35203ht, android.R.attr.preferenceCategoryStyle));
    }
}
