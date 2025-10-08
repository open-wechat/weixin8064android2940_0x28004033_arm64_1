package iq4;

import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class e implements g {
    public void a(i iVar, int i16) {
        if ((iVar != null ? iVar.f272036d : null) == null) {
            return;
        }
        WeakReference weakReference = iVar.f272036d;
        kotlin.jvm.internal.o.d(weakReference);
        TextView textView = (TextView) weakReference.get();
        if (textView == null) {
            return;
        }
        i.f272034h.a(textView, i16);
        i.f272035i.remove(textView);
    }
}
