package v05;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import android.view.View;
import java.util.Objects;
import kotlin.jvm.internal.o;
import y45.n;

/* loaded from: classes10.dex */
public final class b implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final View f377742d;

    /* renamed from: e, reason: collision with root package name */
    public final int f377743e;

    public b(View view, int i16) {
        this.f377742d = view;
        this.f377743e = i16;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence source, int i16, int i17, int i18) {
        o.g(source, "source");
        View view = this.f377742d;
        if (!(view != null && view.isInEditMode()) && i18 > 0 && (source instanceof Spannable)) {
            int i19 = i16 + i18;
            Spannable spannable = (Spannable) source;
            n[] nVarArr = (n[]) spannable.getSpans(i16, i19, n.class);
            t05.b[] bVarArr = (t05.b[]) spannable.getSpans(i16, i19, t05.b.class);
            o.d(bVarArr);
            boolean zA = (bVarArr.length == 0) ^ true ? true ^ bVarArr[bVarArr.length - 1].a(source.subSequence(i16, i19)) : false;
            if (nVarArr == null || nVarArr.length <= 0 || zA) {
                if (zA && nVarArr != null && nVarArr.length > 0) {
                    for (n nVar : nVarArr) {
                        spannable.removeSpan(nVar);
                    }
                }
                SpanWatcher[] spanWatcherArr = (SpanWatcher[]) spannable.getSpans(0, source.length(), SpanWatcher.class);
                if (spanWatcherArr != null) {
                    for (SpanWatcher spanWatcher : spanWatcherArr) {
                        spannable.removeSpan(spanWatcher);
                    }
                }
                Objects.toString(source.subSequence(i16, i19));
                source.hashCode();
                z05.d.c(view, new z05.a(source, 0, i19, this.f377743e, 0, false, false, false, 112, null));
                if (spanWatcherArr != null) {
                    for (SpanWatcher spanWatcher2 : spanWatcherArr) {
                        spannable.setSpan(spanWatcher2, 0, source.length(), 18);
                    }
                }
            }
        }
    }
}
