package ji;

import com.tencent.matrix.resource.MemoryUtil;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import oh5.f0;
import org.json.JSONException;
import ph5.n0;

/* loaded from: classes11.dex */
public final class h extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d */
    public final /* synthetic */ i f280116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(5);
        this.f280116d = iVar;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) throws JSONException, IOException {
        File hprof = (File) obj;
        File keyFile = (File) obj2;
        String activity = (String) obj3;
        String key = (String) obj4;
        String failure = (String) obj5;
        kotlin.jvm.internal.o.g(hprof, "hprof");
        kotlin.jvm.internal.o.g(keyFile, "keyFile");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(failure, "failure");
        vi.j.c("Matrix.LeakProcessor.NativeForkAnalyze", "Found record " + activity + '(' + hprof.getName() + ").", new Object[0]);
        ArrayList arrayList = new ArrayList();
        arrayList.add(failure);
        String absolutePath = hprof.getAbsolutePath();
        kotlin.jvm.internal.o.f(absolutePath, "hprof.absolutePath");
        File file = MemoryUtil.f34346a;
        MemoryUtil memoryUtil = MemoryUtil.f34349d;
        ai.a aVarF = memoryUtil.f(absolutePath, key, 1200L, new com.tencent.matrix.resource.p(memoryUtil));
        Throwable th6 = aVarF.f3578f;
        if (th6 != null) {
            arrayList.add(th6.toString());
        }
        di.b bVar = di.b.FORK_ANALYSE;
        boolean z16 = aVarF.f3576d;
        i iVar = this.f280116d;
        long j16 = aVarF.f3579g;
        if (z16) {
            iVar.f280117d.f34377a.f280119e.b(activity, false);
            String string = aVarF.toString();
            iVar.f280117d.f34377a.f280118d.d(0, bVar, activity, key, string, String.valueOf(j16), 1);
            vi.j.c("Matrix.LeakProcessor.NativeForkAnalyze", "retry leak found: " + string, new Object[0]);
        } else if (th6 != null) {
            arrayList.add(th6.toString());
            iVar.f280117d.f34377a.f280118d.d(5, bVar, activity, key, n0.e0(arrayList, ";", null, null, 0, null, null, 62, null), String.valueOf(j16), 1);
        }
        return f0.f319900a;
    }
}
