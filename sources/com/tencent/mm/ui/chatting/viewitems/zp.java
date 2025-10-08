package com.tencent.mm.ui.chatting.viewitems;

import android.text.SpannableStringBuilder;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class zp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Long f193217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f193218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ aq f193219f;

    public zp(aq aqVar, Long l16, int i16) {
        this.f193219f = aqVar;
        this.f193217d = l16;
        this.f193218e = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        aq aqVar = this.f193219f;
        ((Long) aqVar.f190609a.getTag(R.id.bon)).longValue();
        if (((Long) aqVar.f190609a.getTag(R.id.bon)).longValue() == this.f193217d.longValue()) {
            int length = aqVar.f190610b.length();
            int i16 = this.f193218e;
            if (i16 < length) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                CharSequence charSequence = aqVar.f190610b;
                spannableStringBuilder.append(charSequence.subSequence(0, charSequence.length())).setSpan(aqVar.f190611c.f190677g, i16, aqVar.f190610b.length(), 33);
                View view = aqVar.f190609a;
                if (view instanceof MMNeat7extView) {
                    ((MMNeat7extView) view).b(spannableStringBuilder);
                }
            }
        }
    }
}
