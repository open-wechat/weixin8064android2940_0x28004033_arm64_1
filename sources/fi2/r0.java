package fi2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LiveThemeTagChangeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.cj;

/* loaded from: classes9.dex */
public final class r0 implements ea.c {
    @Override // ea.c
    public void W1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
    }

    @Override // ea.c
    public void j1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof q0) {
            q0 q0Var = (q0) obj;
            TextView textView = q0Var.f229577c;
            if (textView != null) {
                View view = q0Var.f229576b.f219940f;
                kotlin.jvm.internal.o.d(view);
                textView.setTextColor(view.getContext().getResources().getColor(R.color.aaz));
            }
            q0Var.a(true);
            m2.j("Finder.ThemeTagListWidget", "onTabSelected position = " + t16.f219939e, null);
            LiveThemeTagChangeEvent liveThemeTagChangeEvent = new LiveThemeTagChangeEvent();
            int i16 = q0Var.f229579e;
            cj cjVar = liveThemeTagChangeEvent.f51825g;
            cjVar.f212500b = i16;
            cjVar.f212499a = 1;
            liveThemeTagChangeEvent.e();
        }
    }

    @Override // ea.c
    public void m2(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof q0) {
            q0 q0Var = (q0) obj;
            TextView textView = q0Var.f229577c;
            if (textView != null) {
                View view = q0Var.f229576b.f219940f;
                kotlin.jvm.internal.o.d(view);
                textView.setTextColor(view.getContext().getResources().getColor(R.color.f36081u4));
            }
            q0Var.a(false);
        }
    }
}
