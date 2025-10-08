package rs2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class s0 extends js2.g {

    /* renamed from: q */
    public String f349150q;

    /* renamed from: r */
    public final r0 f349151r;

    public s0(int i16) {
        super(8, i16);
        this.f349151r = new r0(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        String strE = e3.e(this.f283909g);
        if (strE == null) {
            this.f349150q = "";
        } else {
            this.f349150q = context.getResources().getString(R.string.icl, strE);
        }
        m2.j("MicroMsg.FTS.FTSMoreDataItem", "fillDataItem: tip=%s", this.f349150q);
    }

    @Override // js2.g
    public js2.f i() {
        return this.f349151r;
    }
}
