package sw4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import rd5.t0;

/* loaded from: classes7.dex */
public class e extends yp4.b {

    /* renamed from: m */
    public String f359431m;

    /* renamed from: n */
    public String f359432n;

    /* renamed from: o */
    public boolean f359433o;

    /* renamed from: p */
    public final pt0.c f359434p;

    /* renamed from: q */
    public String f359435q;

    public e(Context context, pt0.c cVar) {
        super(context);
        this.f359431m = null;
        this.f359432n = null;
        this.f359433o = false;
        this.f359434p = null;
        this.f359435q = "";
        this.f359434p = cVar;
        ((t0) t0.f344539d).p(new d(this));
    }

    public static void m(e eVar, int i16) {
        eVar.getClass();
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[3];
        objArr[0] = eVar.f359435q;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(eVar.f359434p != pt0.c.Main ? 1 : 0);
        g0Var.c(14439, objArr);
        g0Var.idkeyStat(633L, i16, 1L, false);
    }

    @Override // yp4.b
    public void a() {
    }

    @Override // yp4.b
    public int c() {
        return R.layout.xv;
    }

    @Override // yp4.b
    public void i(View view) {
    }

    @Override // yp4.b
    public boolean j() {
        ((t0) t0.f344539d).p(new d(this));
        return super.j();
    }

    @Override // yp4.b
    public void l(int i16) {
        super.l(i16);
        if (!this.f438414i) {
            if (i16 == 0) {
                m2.e("MicroMsg.ChattingMonitoredBanner", "isViewInitialized() should not be false!", null);
                return;
            }
            return;
        }
        View viewFindViewById = this.f438413h.findViewById(R.id.jqb);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/ui/banner/ChattingMonitoredBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/ui/banner/ChattingMonitoredBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
