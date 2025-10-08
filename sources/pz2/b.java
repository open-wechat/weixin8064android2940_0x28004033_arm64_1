package pz2;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.h5;
import java.util.HashSet;
import kotlin.jvm.internal.q;
import nt0.b2;
import oh5.n;
import wk5.t;

/* loaded from: classes.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f331921d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(j jVar) {
        super(0);
        this.f331921d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(h5.b());
        j jVar = this.f331921d;
        String stringExtra = jVar.getIntent().getStringExtra("Select_block_List");
        if (!x8.K0(stringExtra)) {
            hashSet.addAll(x8.P1(stringExtra != null ? (String[]) new t(",").e(stringExtra, 0).toArray(new String[0]) : null));
        }
        if (h5.d(((Number) ((n) jVar.f331933g).getValue()).intValue(), 2)) {
            HashSet hashSetG = b2.g();
            hashSetG.remove("filehelper");
            hashSet.addAll(hashSetG);
        }
        return hashSet;
    }
}
