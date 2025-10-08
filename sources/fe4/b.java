package fe4;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.android.wechat.TenpaySecureEditText;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f228418d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(1);
        this.f228418d = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Editable text = ((TenpaySecureEditText) it.findViewById(R.id.pbn)).getText();
        boolean zJ0 = x8.J0(text);
        c cVar = this.f228418d;
        if (zJ0) {
            return String.valueOf(cVar.getString(R.string.ken));
        }
        return cVar.getString(R.string.ken) + ",\u00a5" + ((Object) text);
    }
}
