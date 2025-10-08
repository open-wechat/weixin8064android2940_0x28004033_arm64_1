package t13;

import com.tencent.wcdb.core.Database;
import da5.j;
import kotlin.jvm.internal.q;
import oh5.n;

/* loaded from: classes10.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f f360235d = new f();

    public f() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        oh5.g gVar = g.f360236a;
        return ((Database) ((n) g.f360236a).getValue()).getTable("WalletCommonPayMsgRecord", j.f209661b);
    }
}
