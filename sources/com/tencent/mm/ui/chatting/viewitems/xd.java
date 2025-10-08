package com.tencent.mm.ui.chatting.viewitems;

import android.text.SpannableStringBuilder;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes7.dex */
public class xd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Long f193039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f193040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yd f193041f;

    public xd(yd ydVar, Long l16, int i16) {
        this.f193041f = ydVar;
        this.f193039d = l16;
        this.f193040e = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        yd ydVar = this.f193041f;
        if (((Long) ydVar.f193115a.getTag(R.id.bon)).longValue() == this.f193039d.longValue()) {
            int length = ydVar.f193116b.length();
            int i16 = this.f193040e;
            if (i16 < length) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                CharSequence charSequence = ydVar.f193116b;
                spannableStringBuilder.append(charSequence.subSequence(0, charSequence.length())).setSpan(ydVar.f193117c.f193192g, i16, ydVar.f193116b.length(), 33);
                View view = ydVar.f193115a;
                if (view instanceof MMNeat7extView) {
                    ((MMNeat7extView) view).b(spannableStringBuilder);
                }
            }
        }
    }
}
