package vx0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.eo4;

/* loaded from: classes4.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final List f387062a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final List f387063b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final List f387064c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final List f387065d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final List f387066e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final List f387067f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final List f387068g = new ArrayList();

    public void a(LinkedList linkedList) {
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            eo4 eo4Var = (eo4) it.next();
            int i16 = eo4Var.f398347e;
            if (i16 == 0) {
                ((ArrayList) this.f387062a).add(eo4Var.f398346d);
            } else if (i16 == 3) {
                ((ArrayList) this.f387064c).add(eo4Var.f398346d);
            } else if (i16 == 1) {
                ((ArrayList) this.f387065d).add(eo4Var.f398346d);
            } else if (i16 == 2) {
                ((ArrayList) this.f387063b).add(eo4Var.f398346d);
            } else if (i16 == 4) {
                ((ArrayList) this.f387066e).add(eo4Var.f398346d);
            } else if (i16 != 5) {
                if (i16 == 6) {
                    ((ArrayList) this.f387067f).add(eo4Var.f398346d);
                } else if (i16 == 10) {
                    ((ArrayList) this.f387068g).add(eo4Var.f398346d);
                } else {
                    m2.s("OpenIMChatRoomMember.Classifier", "unknown member status : status = " + i16, null);
                }
            }
        }
    }
}
