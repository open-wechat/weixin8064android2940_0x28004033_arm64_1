package cc2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.ry;
import com.tencent.mm.plugin.finder.live.widget.xy;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class z8 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22822h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22823i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22822h = helper.f22555u;
        this.f22823i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22823i;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    @Override // dc2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l() {
        /*
            r8 = this;
            x52.nl r0 = x52.nl.f420402a
            oh5.g r0 = x52.nl.I3
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 0
            if (r0 != 0) goto Lba
            cc2.p8 r0 = r8.f209953a
            boolean r0 = r0.h()
            if (r0 != 0) goto Lba
            md2.k4 r0 = md2.k4.f304092a
            cc2.p8 r2 = r8.f209953a
            java.lang.Class<zd2.x0> r3 = zd2.x0.class
            androidx.lifecycle.c1 r2 = r2.c(r3)
            zd2.x0 r2 = (zd2.x0) r2
            wq4.hu1 r2 = r2.f444318r
            boolean r0 = r0.Y1(r2)
            if (r0 != 0) goto Lba
            cc2.p8 r0 = r8.f209953a
            java.lang.Class<zd2.d4> r2 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r0.c(r2)
            zd2.d4 r0 = (zd2.d4) r0
            java.util.List r0 = r0.f443714w
            java.lang.String r2 = "<get-audienceLinkMicUserList>(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            monitor-enter(r0)
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> Lb7
        L4b:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> Lb7
            r4 = 0
            if (r3 == 0) goto L70
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> Lb7
            r5 = r3
            xd2.p r5 = (xd2.p) r5     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r5 = r5.f422719a     // Catch: java.lang.Throwable -> Lb7
            cc2.p8 r6 = r8.f209953a     // Catch: java.lang.Throwable -> Lb7
            java.lang.Class<zd2.v0> r7 = zd2.v0.class
            androidx.lifecycle.c1 r6 = r6.c(r7)     // Catch: java.lang.Throwable -> Lb7
            zd2.v0 r6 = (zd2.v0) r6     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r6 = r6.k5()     // Catch: java.lang.Throwable -> Lb7
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.D0(r5, r6)     // Catch: java.lang.Throwable -> Lb7
            if (r5 == 0) goto L4b
            goto L71
        L70:
            r3 = r4
        L71:
            monitor-exit(r0)
            r0 = 1
            if (r3 == 0) goto L77
            r2 = r0
            goto L78
        L77:
            r2 = r1
        L78:
            com.tencent.mm.plugin.finder.live.widget.ry r3 = com.tencent.mm.plugin.finder.live.widget.xy.f113660f
            vh0.r r2 = r3.c(r2)
            if (r2 == 0) goto L91
            java.lang.String r5 = r2.f381744c
            if (r5 == 0) goto L91
            int r5 = r5.length()
            if (r5 != 0) goto L8c
            r5 = r0
            goto L8d
        L8c:
            r5 = r1
        L8d:
            if (r5 != r0) goto L91
            r5 = r0
            goto L92
        L91:
            r5 = r1
        L92:
            if (r5 != 0) goto L9c
            boolean r3 = r3.a()
            if (r3 == 0) goto L9c
            r1 = r0
            goto Lba
        L9c:
            cc2.p8 r0 = r8.f209953a
            java.lang.String r0 = r0.f22515a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "showLevel:"
            r3.<init>(r5)
            r3.append(r2)
            java.lang.String r2 = ", and not contain video level!"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r4)
            goto Lba
        Lb7:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.z8.l():boolean");
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) throws JSONException, Resources.NotFoundException {
        Object next;
        String str;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        List list = ((zd2.d4) p8Var.c(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) p8Var.c(zd2.v0.class)).k5())) {
                        break;
                    }
                }
            }
        }
        vh0.r rVarC = xy.f113660f.c(next != null);
        if (rVarC == null || (str = rVarC.f381744c) == null) {
            str = "";
        }
        String str2 = str;
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.f47579dx3, str2);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        menu.l(this.f22822h, p8.b(p8Var, string, str2, 0, 4, null), R.raw.finder_icons_video_definition, ((zd2.v0) p8Var.c(zd2.v0.class)).d5());
        e8 e8Var = p8Var.f22525f;
        if (e8Var != null) {
            e8Var.f22211l = new xy(p8Var.f22521d, p8Var.f22517b);
        }
        e8 e8Var2 = p8Var.f22525f;
        xy xyVar = e8Var2 != null ? e8Var2.f22211l : null;
        if (xyVar != null) {
            xyVar.f113664d = rVarC;
        }
        c7.f22139a.c(1, 1, null);
    }

    @Override // dc2.g
    public int u() {
        return this.f22822h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException, Resources.NotFoundException {
        Object next;
        xy xyVar;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        ry ryVar = xy.f113660f;
        p8 p8Var2 = this.f209953a;
        if (ryVar.b(p8Var2.f22521d, p8Var2.f22517b)) {
            c7.f22139a.c(1, 2, null);
            List list = ((zd2.d4) p8Var.c(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) p8Var.c(zd2.v0.class)).k5())) {
                            break;
                        }
                    }
                }
            }
            boolean z16 = next != null;
            boolean zP4 = ((zd2.d4) p8Var.c(zd2.d4.class)).p4();
            com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "showCustomerVideoLevel linking:" + z16 + ",linkWait:" + zP4, null);
            if (z16 || zP4) {
                tw4.u7.b(this.f209953a.f22521d, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egv));
                return;
            }
            boolean z17 = ((zd2.v0) p8Var.c(zd2.v0.class)).L4 != 0;
            boolean zS = com.tencent.mm.sdk.platformtools.w4.s(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (!z17 && zS) {
                e8 e8Var = p8Var.f22525f;
                if (e8Var == null || (xyVar = e8Var.f22211l) == null) {
                    return;
                }
                xyVar.b(p8Var.h(), 1);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "anchor pause live:" + z17 + ",networkEnable:" + zS + '!', null);
            tw4.u7.b(this.f209953a.f22521d, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egu));
        }
    }
}
