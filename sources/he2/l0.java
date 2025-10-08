package he2;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import md2.k4;
import qb2.fd;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f260851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f260852e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f260853f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(o0 o0Var, List list, boolean z16) {
        super(0);
        this.f260851d = o0Var;
        this.f260852e = list;
        this.f260853f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        o0 o0Var = this.f260851d;
        o0Var.getClass();
        List list = this.f260852e;
        if (list.size() > 0) {
            StringBuilder sb6 = new StringBuilder("before merge local size:");
            sb6.append(o0Var.f260869i.size());
            sb6.append(",remote size:");
            sb6.append(list.size());
            sb6.append(",max length:");
            int i16 = o0Var.f260863c;
            sb6.append(i16);
            m2.j("Finder.LiveCommentPlugin_BulletNew", sb6.toString(), null);
            o0Var.f260869i.addAll(list);
            o0Var.d("ken-after merge", o0Var.f260869i);
            ArrayList arrayList = new ArrayList(ph5.n0.D0(o0Var.f260869i, new h0(o0Var)));
            o0Var.f260869i = arrayList;
            o0Var.d("ken-after sorted", arrayList);
            if (i16 > 0) {
                while (o0Var.f260869i.size() > i16) {
                    fd fdVar = (fd) ph5.h0.D(o0Var.f260869i);
                    if (fdVar != null) {
                        StringBuilder sb7 = new StringBuilder("drop msg:");
                        sb7.append(fdVar.i() + ':' + fdVar.j());
                        m2.j("Finder.LiveCommentPlugin_BulletNew", sb7.toString(), null);
                    }
                }
            }
        }
        ah0.v.F(list, k0.f260847d);
        boolean z16 = this.f260853f;
        if (!z16 || o0Var.f260868h) {
            if (o0Var.f260870j) {
                m2.j("Finder.LiveCommentPlugin_BulletNew", "updateBulletComment ignore", null);
            } else {
                long jCurrentTimeMillis = o0Var.b().f260765g != 0 ? System.currentTimeMillis() - o0Var.b().f260765g : 0L;
                ViewGroup viewGroup = o0Var.f260861a;
                if (jCurrentTimeMillis > 30000 && o0Var.f260869i.size() > 0) {
                    o0Var.b().f260765g = 0L;
                    o0Var.c(5);
                    ah0.z.a(np2.b.f313277b, "bulletAnimSliceTooMuchTime", false, null, null, false, false, null, 124, null);
                    k4 k4Var = k4.f304092a;
                    Context context = viewGroup.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    k4Var.e3(context, "DEBUG \u8fdb\u573a\u6d88\u606f\u72b6\u6001\u9519\u8bef!");
                }
                StringBuilder sb8 = new StringBuilder("updateBulletComment setVisible:");
                sb8.append(z16);
                sb8.append(",bullet:");
                sb8.append(viewGroup.hashCode());
                sb8.append(",bulletInvisible:");
                sb8.append(viewGroup.getVisibility() != 0);
                sb8.append(",animationHelper:");
                sb8.append(o0Var.b().hashCode());
                sb8.append(",lastAnimPassTime:");
                sb8.append(jCurrentTimeMillis);
                sb8.append('!');
                m2.j("Finder.LiveCommentPlugin_BulletNew", sb8.toString(), null);
            }
        } else if (!o0Var.f260870j) {
            ah0.v.V(new j0(o0Var, 1, true));
        }
        return oh5.f0.f319900a;
    }
}
