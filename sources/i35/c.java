package i35;

import com.tencent.mm.R;
import kotlin.jvm.internal.q;
import wk5.n0;

/* loaded from: classes.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f266613d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(0);
        this.f266613d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f266613d;
        String stringExtra = eVar.getIntent().getStringExtra("key_rightButtonWord");
        if (stringExtra != null) {
            if (!(!n0.K(stringExtra))) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                return stringExtra;
            }
        }
        return eVar.getString(R.string.vn);
    }
}
