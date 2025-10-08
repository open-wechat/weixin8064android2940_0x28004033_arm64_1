package nm2;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import im2.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import lm2.g;
import lm2.m;
import nt0.kc;
import oh5.n;
import ph5.d0;
import ph5.p0;

/* loaded from: classes9.dex */
public final class b extends m {

    /* renamed from: e */
    public final String f312737e;

    public b() {
        super("PostFileClearStage");
        this.f312737e = "LogPost.PostFileClearStage";
    }

    @Override // lm2.g
    public int a() {
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [ph5.p0] */
    @Override // lm2.m
    public g c() {
        ArrayList arrayList;
        m2.j(this.f312737e, "PostFileClearStage exec", null);
        q qVar = q.f271016a;
        if ((kc.a() - q.f271018c > a20.f118939a.u()) || ((Boolean) ((q32.a) ((n) a20.Y0).getValue()).p()).booleanValue()) {
            m2.j("LogPost.FinderPostFileManager", "FinderFileTrack checkPostingFolder", null);
            q.f271018c = kc.a();
            try {
                String str = j9.f96813n;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterable iterableT = w6.t(str, false);
                if (iterableT != null) {
                    arrayList = new ArrayList(d0.q(iterableT, 10));
                    Iterator it = iterableT.iterator();
                    while (it.hasNext()) {
                        arrayList.add(str + ((x1) it.next()).f199918b);
                    }
                } else {
                    arrayList = null;
                }
                linkedHashSet.addAll(arrayList != null ? arrayList : p0.f327427d);
                Iterator it5 = ((ArrayList) q.f271019d).iterator();
                while (it5.hasNext()) {
                    im2.n nVar = (im2.n) it5.next();
                    List listA = nVar.a();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listA) {
                        String str2 = (String) obj;
                        if ((str2 == null || o.b(str2, "")) ? false : true) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it6 = arrayList2.iterator();
                    while (it6.hasNext()) {
                        m2.j("LogPost.FinderPostFileManager", "ownership, " + nVar.name() + " owns:" + ((String) it6.next()), null);
                    }
                    m0.a(linkedHashSet).removeAll(arrayList2);
                }
                Iterator it7 = linkedHashSet.iterator();
                while (it7.hasNext()) {
                    q.f271016a.m((String) it7.next());
                }
            } catch (Throwable th6) {
                m2.n("LogPost.FinderPostFileManager", th6, "checkPostingFolder", new Object[0]);
            }
        }
        return new a("PostFileClearStage");
    }

    @Override // lm2.m
    public void d(g nextStage) {
        o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void e(g nextStage) {
        o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(g nextStage) {
        o.g(nextStage, "nextStage");
    }
}
