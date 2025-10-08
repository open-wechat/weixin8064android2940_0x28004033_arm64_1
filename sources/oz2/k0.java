package oz2;

import com.tencent.mm.plugin.label.ui.ContactEditLabel;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactEditLabel f323350d;

    public k0(ContactEditLabel contactEditLabel) {
        this.f323350d = contactEditLabel;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.l3 l3VarAa = kz2.r.aa();
        ContactEditLabel contactEditLabel = this.f323350d;
        ArrayList arrayListO2 = l3VarAa.o2(contactEditLabel.f134721m);
        if (arrayListO2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s(contactEditLabel.f134716e, "result is null", null);
            return;
        }
        int size = arrayListO2.size();
        for (int i16 = 0; i16 < size; i16++) {
            kotlin.jvm.internal.o.f(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n((String) arrayListO2.get(i16), true), "get(...)");
        }
        contactEditLabel.f134726r = arrayListO2;
        ArrayList arrayList = contactEditLabel.f134727s;
        if (arrayList == null) {
            contactEditLabel.f134727s = new ArrayList();
        } else {
            arrayList.clear();
        }
        contactEditLabel.f134727s.addAll(arrayListO2);
        q3 q3Var = contactEditLabel.F;
        if (q3Var != null) {
            q3Var.sendEmptyMessage(contactEditLabel.f134718g);
        }
    }
}
