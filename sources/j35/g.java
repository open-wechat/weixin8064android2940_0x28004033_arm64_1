package j35;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.h5;
import java.util.HashSet;
import nt0.b2;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f276543d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(t tVar) {
        super(0);
        this.f276543d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(h5.b());
        t tVar = this.f276543d;
        String stringExtra = tVar.getIntent().getStringExtra("Select_block_List");
        if (!x8.K0(stringExtra)) {
            hashSet.addAll(x8.P1(stringExtra != null ? (String[]) new wk5.t(",").e(stringExtra, 0).toArray(new String[0]) : null));
        }
        if (h5.d(((Number) ((oh5.n) tVar.f276577h).getValue()).intValue(), 2)) {
            HashSet hashSetG = b2.g();
            hashSetG.remove("filehelper");
            hashSet.addAll(hashSetG);
        }
        return hashSet;
    }
}
