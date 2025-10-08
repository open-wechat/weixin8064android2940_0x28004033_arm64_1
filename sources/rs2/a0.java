package rs2;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class a0 extends js2.g {

    /* renamed from: q, reason: collision with root package name */
    public boolean f348968q;

    /* renamed from: r, reason: collision with root package name */
    public String f348969r;

    /* renamed from: s, reason: collision with root package name */
    public CharSequence f348970s;

    /* renamed from: t, reason: collision with root package name */
    public final z f348971t;

    public a0(int i16) {
        super(12, i16);
        this.f348971t = new z(this);
        this.f283906d = false;
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        String str = this.f283907e.f233102d[0];
        TextPaint textPaint = com.tencent.mm.plugin.fts.ui.d.f129728e;
        CharSequence charSequenceEllipsize = TextUtils.ellipsize(str, textPaint, 200.0f, TextUtils.TruncateAt.MIDDLE);
        CharSequence charSequenceEllipsize2 = TextUtils.ellipsize(this.f283907e.f233102d[1], textPaint, 400.0f, TextUtils.TruncateAt.MIDDLE);
        if (x8.K0(this.f348969r)) {
            String string = context.getString(R.string.idy);
            String string2 = context.getString(R.string.idz);
            String string3 = context.getString(R.string.f48739ie0);
            int length = string.length();
            int length2 = string.length() + charSequenceEllipsize.length() + string2.length();
            this.f348970s = es2.q.l(es2.q.l(string + ((Object) charSequenceEllipsize) + string2 + ((Object) charSequenceEllipsize2) + string3, length, charSequenceEllipsize.length() + length), length2, charSequenceEllipsize2.length() + length2);
            return;
        }
        String string4 = context.getString(R.string.f48740ie1);
        String string5 = context.getString(R.string.idz);
        String string6 = context.getString(R.string.f48739ie0);
        int length3 = string4.length();
        int length4 = string4.length() + charSequenceEllipsize.length() + string5.length();
        this.f348970s = es2.q.l(es2.q.l(string4 + ((Object) charSequenceEllipsize) + string5 + ((Object) charSequenceEllipsize2) + string6, length3, charSequenceEllipsize.length() + length3), length4, charSequenceEllipsize2.length() + length4);
    }

    @Override // js2.g
    public js2.f i() {
        return this.f348971t;
    }
}
