package fi2;

import ah0.v;
import com.tencent.mm.autogen.events.LiveThemeTagChangeEvent;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.ThemeLivingViewPagerWidget$themeTagChangEvent$1;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dl.cj;
import fi2.o0;
import fi2.p0;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public class p0 implements bi2.z {

    /* renamed from: a */
    public final MMActivity f229564a;

    /* renamed from: b */
    public final ci2.c f229565b;

    /* renamed from: c */
    public final int f229566c;

    /* renamed from: d */
    public final int f229567d;

    /* renamed from: e */
    public final LinkedList f229568e;

    /* renamed from: f */
    public FinderViewPager f229569f;

    /* renamed from: g */
    public yh2.c f229570g;

    /* renamed from: h */
    public int f229571h;

    /* renamed from: i */
    public final ThemeLivingViewPagerWidget$themeTagChangEvent$1 f229572i;

    /* renamed from: j */
    public final n0 f229573j;

    /* JADX WARN: Type inference failed for: r3v5, types: [com.tencent.mm.plugin.finder.nearby.ui.special.view.ThemeLivingViewPagerWidget$themeTagChangEvent$1] */
    public p0(final MMActivity context, ci2.c outsideOperator, float f16, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        i17 = (i18 & 16) != 0 ? 0 : i17;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
        this.f229564a = context;
        this.f229565b = outsideOperator;
        this.f229566c = i16;
        this.f229567d = i17;
        LinkedList linkedList = new LinkedList();
        this.f229568e = linkedList;
        this.f229571h = -1;
        this.f229572i = new IListener<LiveThemeTagChangeEvent>(context) { // from class: com.tencent.mm.plugin.finder.nearby.ui.special.view.ThemeLivingViewPagerWidget$themeTagChangEvent$1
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
                m2.j("Finder.ThemeLivingViewPagerConvert", sb6.toString(), null);
                if (cjVar.f212499a != 1) {
                    return false;
                }
                int i19 = cjVar.f212500b;
                p0 p0Var = this.f115226d;
                p0Var.getClass();
                v.V(new o0(i19, p0Var));
                p0Var.f229571h = i19;
                m2.j("Finder.ThemeLivingViewPagerConvert", "onSelectThemeTag pos: " + i19, null);
                return true;
            }
        };
        this.f229573j = new n0(this, context, linkedList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ca  */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.app.Activity r23, yh2.c r24) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fi2.p0.a(android.app.Activity, yh2.c):void");
    }
}
