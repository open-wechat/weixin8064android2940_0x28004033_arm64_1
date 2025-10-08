package kl2;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import com.tencent.mm.plugin.finder.view.rj;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import s65.n0;

/* loaded from: classes2.dex */
public final class a extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpannableString f291320a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f291321b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f291322c;

    public a(SpannableString spannableString, View view, long j16) {
        this.f291320a = spannableString;
        this.f291321b = view;
        this.f291322c = j16;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        o.g(view, "view");
        if (z16) {
            SpannableString spannableString = this.f291320a;
            Object[] spans = spannableString.getSpans(0, spannableString.length(), rj.class);
            o.f(spans, "getSpans(...)");
            for (rj rjVar : (rj[]) spans) {
                if (rjVar.f124937f) {
                    b bVar = b.f291323a;
                    Context context = this.f291321b.getContext();
                    o.f(context, "getContext(...)");
                    bVar.a(context, "link_topic_tag", 0, this.f291322c, 0L, rjVar.f124935d);
                }
            }
        }
    }
}
