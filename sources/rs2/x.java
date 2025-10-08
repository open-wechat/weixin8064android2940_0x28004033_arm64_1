package rs2;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class x extends js2.g {

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f349178q;

    /* renamed from: r, reason: collision with root package name */
    public final w f349179r;

    /* renamed from: s, reason: collision with root package name */
    public final v f349180s;

    public x(int i16) {
        super(10, i16);
        this.f349179r = new w(this, null);
        this.f349180s = new v(this, null);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (String str : this.f283907e.f233101c) {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ForegroundColorSpan(com.tencent.mm.plugin.fts.ui.c.f129709a), 0, str.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) "\u3001");
        }
        this.f349178q = TextUtils.concat(context.getString(R.string.igc), spannableStringBuilder.subSequence(0, spannableStringBuilder.length() - 1), context.getString(R.string.igb));
    }

    @Override // js2.g
    public js2.f i() {
        return this.f349179r;
    }
}
