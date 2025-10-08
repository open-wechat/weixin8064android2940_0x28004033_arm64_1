package am1;

import android.widget.TextView;

/* loaded from: classes12.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f4340d;

    public f(l lVar) {
        this.f4340d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView[] textViewArr = this.f4340d.f4387f;
        if (textViewArr == null) {
            kotlin.jvm.internal.o.o("charViews");
            throw null;
        }
        TextView textView = textViewArr[7];
        kotlin.jvm.internal.o.d(textView);
        textView.setText("");
    }
}
