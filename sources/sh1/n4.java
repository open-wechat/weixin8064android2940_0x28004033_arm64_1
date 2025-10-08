package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f356325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f356326f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(SelectPackageUI selectPackageUI, ArrayList arrayList, di5.l lVar) {
        super(0);
        this.f356324d = selectPackageUI;
        this.f356325e = arrayList;
        this.f356326f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        SelectPackageUI selectPackageUI = this.f356324d;
        if (!selectPackageUI.isFinishing() && !selectPackageUI.isDestroyed()) {
            m4 m4Var = new m4(selectPackageUI);
            ArrayList arrayList = this.f356325e;
            ph5.g0.t(arrayList, m4Var);
            k4 k4Var = selectPackageUI.f87451i;
            k4Var.getClass();
            int i16 = 0;
            if (arrayList.size() == 1) {
                k4Var.y(((com.tencent.wechat.aff.affroam.g) arrayList.get(0)).f202440d);
            }
            k4Var.f356291e = arrayList;
            k4Var.notifyDataSetChanged();
            if (selectPackageUI.f87453n.length() > 0) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (kotlin.jvm.internal.o.b(((com.tencent.wechat.aff.affroam.g) it.next()).f202443g.f202604e, selectPackageUI.f87453n)) {
                        break;
                    }
                    i16++;
                }
                if (i16 != -1) {
                    k4Var.v(((com.tencent.wechat.aff.affroam.g) arrayList.get(i16)).f202440d);
                }
            } else {
                long j16 = selectPackageUI.f87454o;
                if (j16 >= 0) {
                    k4Var.v(j16);
                }
            }
            selectPackageUI.f87453n = "";
            selectPackageUI.f87454o = -1L;
            di5.l lVar = this.f356326f;
            if (lVar != null) {
                lVar.invoke(arrayList);
            }
        }
        return oh5.f0.f319900a;
    }
}
