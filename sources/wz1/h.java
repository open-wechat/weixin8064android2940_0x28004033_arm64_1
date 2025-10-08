package wz1;

import com.tencent.wcdb.core.Database;
import kotlin.jvm.internal.q;
import oh5.n;

/* loaded from: classes10.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f418256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar) {
        super(0);
        this.f418256d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        return ((Database) ((n) this.f418256d.f418267a).getValue()).getTable("FavDelInfo", da5.d.f209600b);
    }
}
