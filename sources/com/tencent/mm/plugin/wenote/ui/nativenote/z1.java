package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;

/* loaded from: classes13.dex */
public class z1 extends yp4.b {

    /* renamed from: m */
    public TextView f178100m;

    /* renamed from: n */
    public View f178101n;

    /* renamed from: o */
    public View f178102o;

    public z1(Context context) {
        super(context);
        this.f178100m = null;
    }

    @Override // yp4.b
    public void a() {
    }

    @Override // yp4.b
    public int c() {
        return R.layout.d_c;
    }

    @Override // yp4.b
    public int d() {
        return 0;
    }

    @Override // yp4.b
    public void i(View view) {
        this.f178100m = (TextView) view.findViewById(R.id.pl8);
        this.f178102o = view.findViewById(R.id.pl9);
        this.f178101n = view.findViewById(R.id.af3);
        this.f178100m.setTextSize(0, is4.a.h(r0.getContext(), R.dimen.h2));
        view.setOnClickListener(new y1(this));
    }

    @Override // yp4.b
    public boolean j() {
        try {
            if (tl4.b0.b().a() != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                r2 r2VarQ = n8.b().q();
                y2 y2Var = y2.USERINFO_WENOTE_KEEP_TOP_DATA_LAST_REPORT_TIME_LONG_SYNC;
                if (jCurrentTimeMillis - ((Long) r2VarQ.m(y2Var, 0L)).longValue() > 86400000) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18728, 1);
                    n8.b().q().x(y2Var, Long.valueOf(jCurrentTimeMillis));
                }
            }
        } catch (Throwable unused) {
        }
        pl4.r rVarA = tl4.b0.b().a();
        boolean z16 = (rVarA != null && rVarA.f328390d && rVarA.f328392f > 0 && !x8.K0(rVarA.f328396m)) || !(rVarA == null || rVarA.f328390d || ol4.k.a(rVarA.f328391e) == null);
        if (!z16 && rVarA != null) {
            tl4.b0.b().c(null);
        }
        if (z16) {
            g();
        } else if (!this.f438414i) {
            return false;
        }
        boolean z17 = this.f438409d;
        if (z17 && this.f438410e) {
            this.f178102o.setBackgroundResource(R.drawable.b73);
            this.f178100m.setBackground(null);
        } else if (z17) {
            this.f178101n.setBackgroundResource(R.drawable.aj6);
            this.f178102o.setBackgroundResource(R.drawable.c7z);
            this.f178100m.setBackgroundResource(R.drawable.bfj);
        } else if (this.f438410e) {
            this.f178101n.setBackgroundResource(R.drawable.aj6);
            this.f178102o.setBackgroundResource(R.drawable.bfj);
            this.f178100m.setBackground(null);
        } else {
            this.f178101n.setBackgroundResource(R.drawable.aj6);
            this.f178102o.setBackground(null);
            this.f178100m.setBackgroundResource(R.drawable.bfj);
        }
        if (!z16) {
            l(8);
            return false;
        }
        String str = rVarA.f328395i;
        TextView textView = this.f178100m;
        if (textView != null) {
            textView.setText(str);
        }
        l(0);
        return true;
    }

    @Override // yp4.b
    public void l(int i16) {
        if (!this.f438414i) {
            if (i16 == 0) {
                m2.e("WNNoteBanner", "isViewInitialized() should not be false!", null);
                return;
            }
            return;
        }
        LinearLayout linearLayout = this.f438413h;
        if (linearLayout != null) {
            View viewFindViewById = linearLayout.findViewById(R.id.pl9);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/WNNoteBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wenote/ui/nativenote/WNNoteBanner", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
