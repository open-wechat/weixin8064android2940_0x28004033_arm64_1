package fq;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class i implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public e4 f232691d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f232692e;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v16, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/panel/TouchToClick", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        o.g(v16, "v");
        o.g(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.f232692e = false;
            e4 e4Var = new e4(new h(this, v16), true);
            this.f232691d = e4Var;
            e4Var.c(ViewConfiguration.getKeyRepeatTimeout(), ViewConfiguration.getKeyRepeatDelay());
        } else if (actionMasked == 1 || actionMasked == 3) {
            e4 e4Var2 = this.f232691d;
            if (e4Var2 != null) {
                e4Var2.d();
            }
            this.f232691d = null;
            if (!this.f232692e && event.getActionMasked() == 1) {
                v16.performClick();
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/emoji/panel/TouchToClick", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
