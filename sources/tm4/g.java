package tm4;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pc;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g implements pc {

    /* renamed from: a, reason: collision with root package name */
    public final String f365897a;

    /* renamed from: b, reason: collision with root package name */
    public final View f365898b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f365899c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f365900d;

    public g(String viewId, View targetView) {
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(targetView, "targetView");
        this.f365897a = viewId;
        this.f365898b = targetView;
        this.f365899c = new ArrayList(4);
        this.f365900d = new Rect();
    }

    @Override // com.tencent.mm.ui.pc
    public void a(MotionEvent motionEvent) {
        String str;
        String str2;
        if (motionEvent == null) {
            return;
        }
        if (motionEvent.getAction() == 1) {
            View view = this.f365898b;
            Rect rect = this.f365900d;
            view.getGlobalVisibleRect(rect);
            if (view.isShown() && rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                ArrayList arrayList = this.f365899c;
                arrayList.add(Long.valueOf(motionEvent.getEventTime()));
                while (arrayList.size() > 3) {
                    arrayList.remove(0);
                }
                if (arrayList.size() == 3) {
                    long jLongValue = ((Number) arrayList.get(2)).longValue();
                    Object obj = arrayList.get(0);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    long jLongValue2 = jLongValue - ((Number) obj).longValue();
                    if (jLongValue2 <= 1000) {
                        m2.s("MicroMsg.WcPayReport|WcPayBtnDisabledReport", "hit max threshold: " + jLongValue2 + ", " + arrayList, null);
                        if (!view.isEnabled()) {
                            str = "1";
                            str2 = "view is not enabled";
                        } else if (!view.isClickable()) {
                            str = "2";
                            str2 = "view is not clickable";
                        } else if (view.hasOnClickListeners()) {
                            str = "9999";
                            str2 = "common reason";
                        } else {
                            str = "3";
                            str2 = "view has not click listener";
                        }
                        String str3 = str;
                        String str4 = str2;
                        StringBuilder sb6 = new StringBuilder("btn no response: ");
                        String viewId = this.f365897a;
                        sb6.append(viewId);
                        sb6.append(", ");
                        sb6.append(str3);
                        m2.j("MicroMsg.WcPayReport|WcPayBtnDisabledReport", sb6.toString(), null);
                        kotlin.jvm.internal.o.g(viewId, "viewId");
                        g0.INSTANCE.c(24610, "3", viewId, str3, str4, "", Integer.valueOf(oj.C() ? 1 : 0), Integer.valueOf(js4.d.b() ? 1 : 0), Integer.valueOf(is4.a.q(a3.f181960a) <= 1.0f ? 0 : 1));
                        arrayList.clear();
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.pc
    public String key() {
        return this.f365897a;
    }
}
