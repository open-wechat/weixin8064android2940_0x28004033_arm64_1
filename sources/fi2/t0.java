package fi2;

import ah0.v;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LiveThemeTagChangeEvent;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.ThemeTagListWidget$themeTagChangEvent$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dl.cj;
import fi2.s0;
import fi2.t0;
import g4.o1;
import g4.y0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public class t0 {

    /* renamed from: a */
    public final MMActivity f229587a;

    /* renamed from: b */
    public final ThemeTagListWidget$themeTagChangEvent$1 f229588b;

    /* renamed from: c */
    public TabLayout f229589c;

    /* JADX WARN: Type inference failed for: r2v2, types: [com.tencent.mm.plugin.finder.nearby.ui.special.view.ThemeTagListWidget$themeTagChangEvent$1] */
    public t0(final MMActivity context, float f16, int i16, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f229587a = context;
        this.f229588b = new IListener<LiveThemeTagChangeEvent>(context) { // from class: com.tencent.mm.plugin.finder.nearby.ui.special.view.ThemeTagListWidget$themeTagChangEvent$1
            {
                this.__eventId = 1093141053;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiveThemeTagChangeEvent event = (LiveThemeTagChangeEvent) iEvent;
                o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("receive themeTagChangEvent: ");
                cj cjVar = event.f51825g;
                sb6.append(cjVar != null ? Integer.valueOf(cjVar.f212499a) : null);
                sb6.append(" pos: ");
                sb6.append(cjVar != null ? Integer.valueOf(cjVar.f212500b) : null);
                m2.j("Finder.ThemeTagListWidget", sb6.toString(), null);
                if (cjVar.f212499a != 2) {
                    return false;
                }
                int i17 = cjVar.f212500b;
                t0 t0Var = this.f115227d;
                t0Var.getClass();
                v.V(new s0(i17, t0Var));
                return true;
            }
        };
    }

    public final void a(Activity context, ArrayList data) {
        ea.i iVarK;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        View viewFindViewById = context.findViewById(R.id.nva);
        this.f229589c = (TabLayout) context.findViewById(R.id.nv8);
        if (data.size() <= 0) {
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/view/ThemeTagListWidget", "onBindData", "(Landroid/app/Activity;Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/ui/special/view/ThemeTagListWidget", "onBindData", "(Landroid/app/Activity;Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/view/ThemeTagListWidget", "onBindData", "(Landroid/app/Activity;Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/ui/special/view/ThemeTagListWidget", "onBindData", "(Landroid/app/Activity;Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TabLayout tabLayout = this.f229589c;
        if (tabLayout != null) {
            int i16 = 0;
            for (Object obj : data) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                q0 q0Var = new q0(this.f229587a, tabLayout.l());
                String string = ((yh2.e) obj).f436945d.getString(0);
                if (string == null) {
                    string = "";
                }
                TextView textView = q0Var.f229577c;
                if (textView != null) {
                    textView.setText(string);
                }
                q0Var.f229579e = i16;
                int size = data.size();
                Context context2 = q0Var.f229575a;
                int iB = is4.a.b(context2, 4);
                int iB2 = is4.a.b(context2, 8);
                int iB3 = is4.a.b(context2, 4);
                int iB4 = is4.a.b(context2, 8);
                int i18 = q0Var.f229579e;
                if (i18 == 0) {
                    iB = is4.a.b(context2, 24);
                } else if (i18 == size - 1) {
                    iB3 = is4.a.b(context2, 24);
                }
                ea.i iVar = q0Var.f229576b;
                ea.k kVar = iVar.f219942h;
                WeakHashMap weakHashMap = o1.f235921a;
                y0.k(kVar, iB, iB2, iB3, iB4);
                tabLayout.d(iVar, false);
                i16 = i17;
            }
            tabLayout.a(new r0());
            TabLayout tabLayout2 = this.f229589c;
            if (tabLayout2 != null && (iVarK = tabLayout2.k(0)) != null && !iVarK.a()) {
                iVarK.b();
            }
        }
        alive();
    }
}
