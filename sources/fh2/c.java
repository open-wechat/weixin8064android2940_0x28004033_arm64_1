package fh2;

import android.view.View;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c implements ea.c {

    /* renamed from: d */
    public final /* synthetic */ d f229326d;

    public c(d dVar) {
        this.f229326d = dVar;
    }

    @Override // ea.c
    public void W1(ea.i t16) {
        o.g(t16, "t");
    }

    @Override // ea.c
    public void j1(ea.i t16) {
        o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof a) {
            a aVar = (a) obj;
            d dVar = this.f229326d;
            dVar.getClass();
            TextView textView = aVar.f229323d;
            if (textView != null) {
                View view = aVar.f229321b.f219940f;
                o.d(view);
                textView.setTextColor(view.getContext().getResources().getColor(R.color.BW_0_Alpha_0_9_Night_Mode));
            }
            aVar.a(true);
            dVar.f229329c.invoke(Integer.valueOf(t16.f219939e));
            m2.j("Finder.LiveTabListConvert", "onTabSelected position = " + t16.f219939e, null);
        }
    }

    @Override // ea.c
    public void m2(ea.i t16) {
        o.g(t16, "t");
        Object obj = t16.f219935a;
        boolean z16 = obj instanceof a;
        d dVar = this.f229326d;
        if (z16) {
            a aVar = (a) obj;
            dVar.getClass();
            TextView textView = aVar.f229323d;
            if (textView != null) {
                View view = aVar.f229321b.f219940f;
                o.d(view);
                textView.setTextColor(view.getContext().getResources().getColor(R.color.BW_0_Alpha_0_5_Night_Mode));
            }
            aVar.a(false);
        }
        TabLayout tabLayout = dVar.f229330d;
        if (tabLayout != null) {
            tabLayout.announceForAccessibility(dVar.f229327a.getString(R.string.ech, String.valueOf(t16.f219937c)));
        }
    }
}
