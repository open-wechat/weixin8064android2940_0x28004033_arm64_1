package am1;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes12.dex */
public final class l implements m {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f4382a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f4383b;

    /* renamed from: c, reason: collision with root package name */
    public a f4384c;

    /* renamed from: d, reason: collision with root package name */
    public String f4385d;

    /* renamed from: e, reason: collision with root package name */
    public int f4386e;

    /* renamed from: f, reason: collision with root package name */
    public TextView[] f4387f;

    public l(MMActivity activity, LinearLayout inputLayout) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(inputLayout, "inputLayout");
        this.f4382a = activity;
        this.f4383b = inputLayout;
        this.f4385d = "";
    }

    public void a() {
        TextView[] textViewArr = this.f4387f;
        if (textViewArr == null) {
            kotlin.jvm.internal.o.o("charViews");
            throw null;
        }
        TextView textView = textViewArr[this.f4386e];
        kotlin.jvm.internal.o.d(textView);
        textView.setText("");
        b(Math.max(this.f4386e - 1, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(int r30) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: am1.l.b(int):void");
    }
}
