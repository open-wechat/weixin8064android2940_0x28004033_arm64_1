package j35;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f276547d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(t tVar) {
        super(0);
        this.f276547d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f276547d;
        String stringExtra = tVar.getIntent().getStringExtra("key_chatroomSessionWord");
        if (stringExtra != null) {
            if (!(!wk5.n0.K(stringExtra))) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                return stringExtra;
            }
        }
        return tVar.getString(R.string.ifz);
    }
}
