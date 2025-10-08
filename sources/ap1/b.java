package ap1;

import android.R;
import android.text.SpannedString;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ c f8485d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(1);
        this.f8485d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        c cVar = this.f8485d;
        CharSequence text = ((TextView) cVar.findViewById(R.id.title)).getText();
        o.e(text, "null cannot be cast to non-null type android.text.SpannedString");
        return ((SpannedString) text).toString() + ((WalletTextView) cVar.findViewById(R.id.summary)).a().toString();
    }
}
