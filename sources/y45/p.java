package y45;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.widget.FlowTextMixView;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f429898a;

    /* renamed from: b, reason: collision with root package name */
    public final int f429899b;

    /* renamed from: c, reason: collision with root package name */
    public int f429900c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f429901d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public int f429902e;

    /* renamed from: f, reason: collision with root package name */
    public int f429903f;

    /* renamed from: g, reason: collision with root package name */
    public int f429904g;

    /* renamed from: h, reason: collision with root package name */
    public int f429905h;

    /* renamed from: i, reason: collision with root package name */
    public int f429906i;

    public p(int i16, int i17, int i18) {
        this.f429898a = i16;
        this.f429899b = i17;
        this.f429900c = i18;
    }

    public final void a(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        this.f429901d.add(child);
        int i16 = this.f429902e;
        int i17 = this.f429899b;
        this.f429902e = i16 + i17;
        int i18 = this.f429905h + i17;
        this.f429905h = i18;
        o oVar = FlowTextMixView.f197864n;
        this.f429905h = i18 + o.a(oVar, child);
        this.f429902e += o.c(oVar, child);
        if (this.f429904g < child.getMeasuredHeight()) {
            this.f429904g = child.getMeasuredHeight();
        }
        int iB = o.b(oVar, child) + this.f429900c;
        if (child instanceof TextView) {
            TextView textView = (TextView) child;
            this.f429906i = textView.getLayout() == null ? 0 : textView.getLayout().getLineTop(textView.getLineCount() - 1);
        } else if (child instanceof NeatTextView) {
            this.f429906i = o.d(oVar, (NeatTextView) child);
        } else {
            iB += this.f429906i;
        }
        if (this.f429903f < iB) {
            this.f429903f = iB;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f429898a == pVar.f429898a && this.f429899b == pVar.f429899b && this.f429900c == pVar.f429900c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f429898a) * 31) + Integer.hashCode(this.f429899b)) * 31) + Integer.hashCode(this.f429900c);
    }

    public String toString() {
        return "MeasureLine(index=" + this.f429898a + ", horizontalSpacing=" + this.f429899b + ", verticalSpacing=" + this.f429900c + ')';
    }
}
