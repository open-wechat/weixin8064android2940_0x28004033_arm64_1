package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import com.tencent.mm.ui.tools.k7;

/* loaded from: classes7.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356284d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(SelectContactUI selectContactUI) {
        super(0);
        this.f356284d = selectContactUI;
    }

    @Override // di5.a
    public Object invoke() {
        k7 k7Var = new k7();
        k7Var.f197216i = new c3(this.f356284d);
        return k7Var;
    }
}
