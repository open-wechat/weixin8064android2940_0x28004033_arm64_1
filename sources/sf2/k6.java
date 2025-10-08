package sf2;

import android.text.SpannableStringBuilder;
import android.widget.TextView;

/* loaded from: classes7.dex */
public final class k6 implements com.tencent.mm.plugin.finder.convert.j4 {

    /* renamed from: a */
    public final /* synthetic */ m6 f355444a;

    /* renamed from: b */
    public final /* synthetic */ TextView f355445b;

    public k6(m6 m6Var, TextView textView) {
        this.f355444a = m6Var;
        this.f355445b = textView;
    }

    public void a(boolean z16, SpannableStringBuilder spannableStringBuilder) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SyncGetImageModel", "onGetDescText type match isNeedRefresh:" + z16 + ' ' + ((Object) spannableStringBuilder) + " pos:" + this.f355444a.f355476g + " hashCode:" + hashCode(), null);
        if (!z16 || spannableStringBuilder == null) {
            return;
        }
        this.f355445b.setText(spannableStringBuilder);
    }
}
