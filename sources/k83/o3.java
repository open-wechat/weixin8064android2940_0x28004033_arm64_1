package k83;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes13.dex */
public final class o3 {

    /* renamed from: e */
    public static final n3 f287539e = new n3(null);

    /* renamed from: a */
    public final MultiTalkMainUI f287540a;

    /* renamed from: b */
    public m83.p f287541b;

    /* renamed from: c */
    public m83.i f287542c;

    /* renamed from: d */
    public int f287543d;

    public o3(MultiTalkMainUI mainUI) {
        kotlin.jvm.internal.o.g(mainUI, "mainUI");
        this.f287540a = mainUI;
        this.f287543d = -1;
    }

    public final void a() {
        MultiTalkMainUI multiTalkMainUI = this.f287540a;
        if (multiTalkMainUI.K6() == null || multiTalkMainUI.K6().findViewById(R.id.m7w) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        n3 n3Var = f287539e;
        int iA = n3Var.a(multiTalkMainUI);
        this.f287543d = iA;
        if (iA == 0 || iA == 180) {
            n3Var.d(multiTalkMainUI, true);
            layoutParams.bottomMargin = n3Var.c(multiTalkMainUI);
        } else if (iA == 270) {
            n3Var.d(multiTalkMainUI, false);
            layoutParams.leftMargin = n3Var.c(multiTalkMainUI);
        } else if (iA == 90) {
            n3Var.d(multiTalkMainUI, false);
            layoutParams.rightMargin = n3Var.c(multiTalkMainUI);
        }
        multiTalkMainUI.K6().findViewById(R.id.m7w).setLayoutParams(layoutParams);
    }

    public final void b() {
        MultiTalkMainUI multiTalkMainUI = this.f287540a;
        ViewGroup viewGroupK6 = multiTalkMainUI.K6();
        if (viewGroupK6 != null) {
            viewGroupK6.removeView(this.f287541b);
        }
        ViewGroup viewGroupK62 = multiTalkMainUI.K6();
        if (viewGroupK62 != null) {
            viewGroupK62.removeView(this.f287542c);
        }
        m83.p pVar = this.f287541b;
        if (pVar != null) {
            pVar.l();
        }
        m83.i iVar = this.f287542c;
        if (iVar != null) {
            iVar.l();
        }
        this.f287541b = null;
        this.f287542c = null;
        com.tencent.mm.plugin.multitalk.model.e3.sa().f141367r1 = false;
        com.tencent.mm.plugin.multitalk.model.e3.sa().f141360o = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProjectReportHelper", "markExitProject", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 4L, 1L);
    }

    public final void c(int i16) {
        ViewGroup viewGroupK6 = this.f287540a.K6();
        if (viewGroupK6 != null) {
            if (i16 == 2) {
                Context context = viewGroupK6.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                m83.p pVar = new m83.p(context);
                this.f287541b = pVar;
                pVar.setVisibility(0);
                viewGroupK6.addView(this.f287541b);
            } else {
                Context context2 = viewGroupK6.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                m83.i iVar = new m83.i(context2);
                this.f287542c = iVar;
                iVar.setVisibility(0);
                viewGroupK6.addView(this.f287542c);
            }
            a();
        }
    }

    public final boolean d() {
        m83.p pVar = this.f287541b;
        if (pVar != null) {
            return pVar != null && pVar.getVisibility() == 0;
        }
        m83.i iVar = this.f287542c;
        if (iVar != null) {
            return iVar.isShown();
        }
        return false;
    }

    public final void e() {
        MultiTalkMainUI multiTalkMainUI = this.f287540a;
        if (multiTalkMainUI.K6() != null) {
            m83.p pVar = this.f287541b;
            if (pVar != null) {
                pVar.p();
            }
            a();
            com.tencent.mm.plugin.multitalk.model.q3 q3VarR = com.tencent.mm.plugin.multitalk.model.e3.sa().r();
            n3 n3Var = f287539e;
            int iA = n3Var.a(multiTalkMainUI);
            ((com.tencent.mm.plugin.multitalk.model.r3) q3VarR).getClass();
            int i16 = iA != 0 ? iA != 90 ? iA != 180 ? iA != 270 ? iA != 360 ? 0 : 5 : 4 : 3 : 2 : 1;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN).putInt(i16);
            com.tencent.mm.plugin.multitalk.ilinkservice.i4 i4Var = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE;
            byte[] bArrArray = byteBufferAllocate.array();
            i4Var.getClass();
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(62, bArrArray, 4);
            if (n3Var.a(multiTalkMainUI) == 90 || n3Var.a(multiTalkMainUI) == 270) {
                if (this.f287541b != null) {
                    r83.g.f343355a.b(3, 1);
                    String str = com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t.f67482d;
                }
                if (this.f287542c != null) {
                    String str2 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t.f67482d;
                }
            }
        }
    }
}
