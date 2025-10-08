package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;
import java.util.List;

/* loaded from: classes7.dex */
public final class s3 implements d90.b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356385a;

    public s3(SelectContactUI selectContactUI) {
        this.f356385a = selectContactUI;
    }

    @Override // d90.b1
    public final void a(List list) {
        ph1.u uVar = this.f356385a.f87443v;
        if (uVar == null) {
            list.clear();
        } else {
            kotlin.jvm.internal.o.d(list);
            yg1.f.b(list, new r3(uVar));
        }
    }
}
