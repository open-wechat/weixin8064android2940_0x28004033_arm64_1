package rl0;

import android.widget.TextView;

/* loaded from: classes5.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f346826d;

    public b(String str) {
        this.f346826d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = c.f346829c;
        if (textView == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f346826d);
        sb6.append('\n');
        e eVar = c.f346832f;
        sb6.append("\u5e73\u5747\u5e27\u7387:" + eVar.f346844b.f346842d + "\n\u5b9e\u65f6\u5e27\u7387:" + eVar.f346845c);
        textView.setText(sb6.toString());
    }
}
