package b35;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f11715d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(r0 r0Var) {
        super(0);
        this.f11715d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet hashSet = new HashSet();
        String stringExtra = this.f11715d.getIntent().getStringExtra("block_contact");
        if (!x8.K0(stringExtra)) {
            hashSet.addAll(x8.P1(stringExtra != null ? (String[]) new wk5.t(",").e(stringExtra, 0).toArray(new String[0]) : null));
        }
        return hashSet;
    }
}
