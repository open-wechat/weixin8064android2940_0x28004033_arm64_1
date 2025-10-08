package r25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.h5;
import gl.f2;
import java.util.ArrayList;
import java.util.Iterator;
import lt4.d0;
import lt4.g0;
import ph5.b0;
import wk5.n0;

/* loaded from: classes.dex */
public final class e extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f341695d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f341696e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f341697f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f341698g;

    public e(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341695d = activity;
        this.f341696e = oh5.h.a(a.f341689d);
        this.f341697f = new ArrayList();
        this.f341698g = oh5.h.a(new d(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0112  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.coroutines.Continuation, kotlinx.coroutines.z0] */
    @Override // qb3.a, qb3.f
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public kotlinx.coroutines.flow.j a(us4.i r23, qb3.c r24) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r25.e.a(us4.i, qb3.c):kotlinx.coroutines.flow.j");
    }

    @Override // qb3.f
    public void onCreate() {
        ArrayList arrayList = this.f341697f;
        arrayList.clear();
        d0 d0VarG = f2.K.g(b0.c(f2.L));
        d0VarG.f300465d = f2.Q.j("conversationboxservice");
        d0VarG.f300467f = b0.c(new zu4.f());
        g0 g0VarA = d0VarG.a();
        oh5.g gVar = this.f341698g;
        boolean zD = h5.d(((Number) ((oh5.n) gVar).getValue()).intValue(), 4);
        boolean zD2 = h5.d(((Number) ((oh5.n) gVar).getValue()).intValue(), 16);
        Iterator it = ((ArrayList) g0VarA.l(((ug0.l) ((oh5.n) this.f341696e).getValue()).L2())).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!zD || !d3.E4(str)) {
                if (!zD2 || d3.E4(str)) {
                    if (!n0.A(str, ",", false, 2, null)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        m2.j("MicroMsg.SelectContactDataSource", "onCreate  contactListSize=" + arrayList.size(), null);
    }
}
