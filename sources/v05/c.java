package v05;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;
import y45.n;

/* loaded from: classes12.dex */
public class c implements TextWatcher, SpanWatcher {

    /* renamed from: d */
    public final Object f377744d;

    /* renamed from: e */
    public final AtomicInteger f377745e = new AtomicInteger(0);

    public c(Object obj) {
        this.f377744d = obj;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f377744d).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        ((TextWatcher) this.f377744d).beforeTextChanged(charSequence, i16, i17, i18);
    }

    @Override // android.text.SpanWatcher
    public void onSpanAdded(Spannable spannable, Object obj, int i16, int i17) {
        this.f377745e.get();
        obj.getClass();
        ((SpanWatcher) this.f377744d).onSpanAdded(spannable, obj, i16, i17);
    }

    @Override // android.text.SpanWatcher
    public void onSpanChanged(Spannable spannable, Object obj, int i16, int i17, int i18, int i19) {
        AtomicInteger atomicInteger = this.f377745e;
        if (atomicInteger.get() > 0 && ((obj instanceof n) || (obj instanceof t05.b))) {
            atomicInteger.get();
            obj.getClass();
        } else {
            atomicInteger.get();
            obj.getClass();
            ((SpanWatcher) this.f377744d).onSpanChanged(spannable, obj, i16, i17, i18, i19);
        }
    }

    @Override // android.text.SpanWatcher
    public void onSpanRemoved(Spannable spannable, Object obj, int i16, int i17) {
        AtomicInteger atomicInteger = this.f377745e;
        if (atomicInteger.get() > 0 && ((obj instanceof n) || (obj instanceof t05.b))) {
            atomicInteger.get();
            obj.getClass();
        } else {
            atomicInteger.get();
            obj.getClass();
            ((SpanWatcher) this.f377744d).onSpanRemoved(spannable, obj, i16, i17);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        ((TextWatcher) this.f377744d).onTextChanged(charSequence, i16, i17, i18);
    }
}
