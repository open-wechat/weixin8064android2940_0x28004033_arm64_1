package fe4;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.android.wechat.TenpaySecureEditText;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c f228417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(1);
        this.f228417d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Editable text = ((TenpaySecureEditText) it.findViewById(R.id.pbn)).getText();
        boolean zJ0 = x8.J0(text);
        c cVar = this.f228417d;
        if (zJ0) {
            return String.valueOf(cVar.getString(R.string.kfl));
        }
        return cVar.getString(R.string.kfl) + ",\u00a5" + ((Object) text);
    }
}
