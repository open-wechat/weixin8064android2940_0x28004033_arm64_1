package rs2;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class j0 extends js2.g {

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f349070q;

    /* renamed from: r, reason: collision with root package name */
    public final js2.f f349071r;

    /* renamed from: s, reason: collision with root package name */
    public final js2.e f349072s;

    public j0(int i16) {
        super(11, i16);
        this.f349071r = new i0(this);
        this.f349072s = new h0(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        this.f349070q = es2.q.m(context.getString(R.string.icq), context.getString(R.string.icp), TextUtils.ellipsize(g(), com.tencent.mm.plugin.fts.ui.d.f129728e, 400.0f, TextUtils.TruncateAt.MIDDLE).toString());
    }

    @Override // js2.g
    public js2.f i() {
        return this.f349071r;
    }
}
