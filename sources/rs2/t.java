package rs2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class t extends p0 {
    public final s B;
    public CharSequence C;

    public t(int i16) {
        super(i16);
        this.B = new s(this);
    }

    @Override // rs2.p0, js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        super.a(context, eVar, objArr);
        String strD = es2.n.d(this.f349119q.f233147g);
        if (x8.K0(strD)) {
            strD = es2.n.d(this.f349119q.f233145e);
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float f16 = com.tencent.mm.plugin.fts.ui.d.f129727d;
        ((w90.e) xVar).getClass();
        this.C = com.tencent.mm.pluginsdk.ui.span.a0.n(context, strD, f16);
    }

    @Override // rs2.p0, js2.g
    public js2.f i() {
        return this.B;
    }
}
