package o53;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMSucceedContactLogStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.t1;
import o60.b0;
import ox0.h0;
import rg0.j1;
import tw4.e1;

/* loaded from: classes.dex */
public class q implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f316689a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f316690b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f316691c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f316692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f316693e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f316694f;

    public q(r rVar, String str, String str2, String str3, String str4, Context context) {
        this.f316694f = rVar;
        this.f316689a = str;
        this.f316690b = str2;
        this.f316691c = str3;
        this.f316692d = str4;
        this.f316693e = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            String str2 = this.f316689a;
            if (d3.d4(str2)) {
                OpenIMSucceedContactLogStruct openIMSucceedContactLogStruct = new OpenIMSucceedContactLogStruct();
                openIMSucceedContactLogStruct.p(this.f316690b);
                openIMSucceedContactLogStruct.f56878f = 1L;
                String str3 = this.f316691c;
                openIMSucceedContactLogStruct.q(str3);
                openIMSucceedContactLogStruct.f56879g = 1L;
                openIMSucceedContactLogStruct.f56881i = 2L;
                openIMSucceedContactLogStruct.k();
                ((n60.k) ((b0) n0.c(b0.class))).getClass();
                h0 h0Var = new h0(str2, this.f316692d, 0);
                r rVar = this.f316694f;
                rVar.f316696n = h0Var;
                ((h0) rVar.f316696n).f322887h = str3;
                j1.d().g((n1) rVar.f316696n);
                Context context = this.f316693e;
                rVar.f316695m = e1.P(context, context.getString(R.string.f46545yv), this.f316693e.getString(R.string.hfj), true, true, new p(this));
            }
        }
    }
}
