package rs2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class o extends g0 {

    /* renamed from: v, reason: collision with root package name */
    public String f349111v;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f349112w;

    /* renamed from: x, reason: collision with root package name */
    public int f349113x;

    /* renamed from: y, reason: collision with root package name */
    public final m f349114y;

    /* renamed from: z, reason: collision with root package name */
    public final n f349115z;

    public o(int i16) {
        super(i16);
        this.f349114y = new m(this);
        this.f349115z = new n(this);
    }

    @Override // rs2.g0, js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        this.f349047q = context.getString(R.string.idj, Integer.valueOf(this.f349113x));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strD = es2.n.d(this.f349111v);
        float textSize = ((n) eVar).f349100e.getTextSize();
        ((w90.e) xVar).getClass();
        this.f349112w = com.tencent.mm.pluginsdk.ui.span.a0.n(context, strD, textSize);
    }

    @Override // rs2.g0, js2.g
    public js2.f i() {
        return this.f349114y;
    }

    @Override // rs2.g0
    public js2.e m() {
        return this.f349115z;
    }
}
