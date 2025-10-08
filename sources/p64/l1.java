package p64;

import android.content.Context;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TextView f325379d;

    /* renamed from: e */
    public final /* synthetic */ CharSequence f325380e;

    /* renamed from: f */
    public final /* synthetic */ int f325381f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f325382g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(TextView textView, CharSequence charSequence, int i16, di5.l lVar) {
        super(1);
        this.f325379d = textView;
        this.f325380e = charSequence;
        this.f325381f = i16;
        this.f325382g = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CharSequence it = (CharSequence) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Context context = a3.f181960a;
        CharSequence charSequence = this.f325380e;
        CharSequence charSequenceA = z05.d.a(context, charSequence);
        TextView textView = this.f325379d;
        textView.setText(charSequenceA);
        textView.setMaxLines(this.f325381f);
        di5.l lVar = this.f325382g;
        if (lVar != null) {
            lVar.invoke(charSequence);
        }
        return oh5.f0.f319900a;
    }
}
