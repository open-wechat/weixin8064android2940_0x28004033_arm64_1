package e55;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import android.text.method.MetaKeyKeyListener;
import android.view.accessibility.AccessibilityEvent;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class f implements TextWatcher, SpanWatcher {

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f218767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CustomTextView f218768e;

    public f(CustomTextView customTextView, a aVar) {
        this.f218768e = customTextView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        CustomTextView customTextView = this.f218768e;
        ArrayList arrayList = customTextView.f198189J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                ((TextWatcher) arrayList.get(i16)).afterTextChanged(editable);
            }
        }
        if (MetaKeyKeyListener.getMetaState(editable, 2048) != 0) {
            h55.c.b(customTextView, editable);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        CharSequence charSequence2;
        boolean zG = dw4.b.f216875a.g(true);
        CustomTextView customTextView = this.f218768e;
        if (zG && (charSequence2 = customTextView.C) != null) {
            this.f218767d = charSequence2.toString();
        }
        float[] fArr = CustomTextView.f198182h2;
        customTextView.h0(charSequence, i16, i17, i18);
    }

    @Override // android.text.SpanWatcher
    public void onSpanAdded(Spannable spannable, Object obj, int i16, int i17) {
        this.f218768e.r0(spannable, obj, -1, i16, -1, i17);
    }

    @Override // android.text.SpanWatcher
    public void onSpanChanged(Spannable spannable, Object obj, int i16, int i17, int i18, int i19) {
        this.f218768e.r0(spannable, obj, i16, i18, i17, i19);
    }

    @Override // android.text.SpanWatcher
    public void onSpanRemoved(Spannable spannable, Object obj, int i16, int i17) {
        this.f218768e.r0(spannable, obj, i16, -1, i17, -1);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        CustomTextView customTextView = this.f218768e;
        customTextView.getClass();
        float[] fArr = CustomTextView.f198182h2;
        e0 e0Var = customTextView.Z1;
        s sVar = e0Var == null ? null : e0Var.f218751k;
        if (sVar == null || sVar.f218886c == 0) {
            customTextView.v0();
        }
        if (sVar != null) {
            sVar.f218889f = true;
            int i19 = sVar.f218890g;
            if (i19 < 0) {
                sVar.f218890g = i16;
                sVar.f218891h = i16 + i17;
            } else {
                sVar.f218890g = Math.min(i19, i16);
                sVar.f218891h = Math.max(sVar.f218891h, (i16 + i17) - sVar.f218892i);
            }
            sVar.f218892i += i18 - i17;
        }
        customTextView.i0(charSequence, i16, i17, i18);
        if (dw4.b.f216875a.g(true)) {
            if (customTextView.isFocused() || (customTextView.isSelected() && customTextView.isShown())) {
                CharSequence charSequence2 = this.f218767d;
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16);
                accessibilityEventObtain.setFromIndex(i16);
                accessibilityEventObtain.setRemovedCount(i17);
                accessibilityEventObtain.setAddedCount(i18);
                accessibilityEventObtain.setBeforeText(charSequence2);
                customTextView.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                this.f218767d = null;
            }
        }
    }
}
