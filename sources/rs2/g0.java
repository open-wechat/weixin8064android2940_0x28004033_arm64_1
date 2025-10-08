package rs2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.b3;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class g0 extends js2.g {

    /* renamed from: q */
    public String f349047q;

    /* renamed from: r */
    public String f349048r;

    /* renamed from: s */
    public View.OnClickListener f349049s;

    /* renamed from: t */
    public final f0 f349050t;

    /* renamed from: u */
    public final e0 f349051u;

    public g0(int i16) {
        super(0, i16);
        this.f349050t = new f0(this);
        this.f349051u = new e0(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        String strE = e3.e(this.f283909g);
        boolean z16 = x8.f182599a;
        if (strE == null) {
            strE = "";
        }
        this.f349047q = strE;
        if (this.f283908f == 2) {
            int i16 = this.f283909g != -4 ? 0 : R.string.w0;
            String string = i16 == 0 ? null : a3.f181960a.getString(i16);
            this.f349048r = string != null ? string : "";
            this.f349049s = this.f283909g == -4 ? new b3(g()) : null;
        }
        m2.j("MicroMsg.FTS.FTSHeaderDataItem", "fillingDataItem: header=%s", this.f349047q);
    }

    @Override // js2.g
    public js2.f i() {
        return this.f349050t;
    }

    public js2.e m() {
        return this.f349051u;
    }
}
