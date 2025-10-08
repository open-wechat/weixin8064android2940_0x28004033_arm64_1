package tv1;

import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import r53.i3;
import rg0.j1;
import wq4.hv2;
import wq4.ji3;
import wq4.ki3;

/* loaded from: classes4.dex */
public class n extends lv1.a {

    /* renamed from: f, reason: collision with root package name */
    public List f367201f;

    /* renamed from: g, reason: collision with root package name */
    public List f367202g;

    /* renamed from: h, reason: collision with root package name */
    public List f367203h;

    /* renamed from: i, reason: collision with root package name */
    public final WeakReference f367204i;

    public n(lv1.b bVar) {
        this.f367204i = new WeakReference(bVar);
    }

    @Override // lv1.a
    public com.tencent.mm.protobuf.f L() {
        return new ji3();
    }

    @Override // lv1.a
    public com.tencent.mm.protobuf.f M() {
        return new ki3();
    }

    @Override // lv1.a
    public /* bridge */ /* synthetic */ void N(com.tencent.mm.protobuf.f fVar) {
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1758;
    }

    @Override // lv1.a
    public String getUri() {
        return "/cgi-bin/mmoc-bin/hardware/getwerunfollowerlist";
    }

    @Override // lv1.a, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        lv1.b bVar;
        if (i17 == 0 && i18 == 0) {
            ki3 ki3Var = (ki3) K();
            this.f367203h = new ArrayList();
            Iterator it = ki3Var.f403165d.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (((u1) ((i3) j1.s(i3.class))).fa().h(str2)) {
                    this.f367203h.add(str2);
                }
            }
            this.f367201f = new ArrayList();
            this.f367202g = new ArrayList();
            LinkedList linkedList = ki3Var.f403166e;
            if (linkedList != null) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    hv2 hv2Var = (hv2) it5.next();
                    if (hv2Var.f401088e) {
                        this.f367202g.add(hv2Var.f401087d);
                    }
                    if (((u1) ((i3) j1.s(i3.class))).fa().h(hv2Var.f401087d)) {
                        this.f367201f.add(hv2Var.f401087d);
                    }
                }
            }
            this.f367202g.size();
            this.f367202g.toString();
            this.f367201f.size();
        }
        super.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        WeakReference weakReference = this.f367204i;
        if (weakReference == null || (bVar = (lv1.b) weakReference.get()) == null) {
            return;
        }
        bVar.a(i17, i18, str, this);
    }
}
