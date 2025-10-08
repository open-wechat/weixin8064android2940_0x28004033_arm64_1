package rs2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class c extends js2.g {

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f348988q;

    /* renamed from: r, reason: collision with root package name */
    public final b f348989r;

    public c(int i16) {
        super(7, i16);
        this.f348989r = new b(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        this.f348988q = es2.q.e(context.getResources().getString(R.string.ffl), "", fs2.i.e(g(), g(), false, false)).f233078a;
    }

    @Override // js2.g
    public js2.f i() {
        return this.f348989r;
    }
}
