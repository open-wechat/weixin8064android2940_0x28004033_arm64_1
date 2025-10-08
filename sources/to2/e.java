package to2;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f366198d;

    public e(f fVar) {
        this.f366198d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM311constructorimpl;
        String str;
        ArrayList arrayList;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2;
        f fVar = this.f366198d;
        try {
            Result.Companion companion = Result.INSTANCE;
            r6 r6Var = new r6(((ap.i) bv4.n0.c(ap.i.class)).ga(9));
            if (!r6Var.w()) {
                r6Var.l();
            }
            if (!r6Var.m()) {
                r6Var.H();
            }
            str = r6Var.o() + "/18054.ext";
            w6.h(str);
            Collection collectionValues = fVar.f366211h.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            List listD0 = ph5.n0.D0(collectionValues, new d());
            arrayList = new ArrayList(listD0.subList(0, Math.min(fVar.f366210g, listD0.size())));
            byteArrayOutputStream = new ByteArrayOutputStream(512);
            objectOutputStream = null;
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        try {
            try {
                objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeObject(arrayList);
                    try {
                        objectOutputStream2.close();
                    } catch (IOException unused) {
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.18054CacheVM", "[storeCache] ret=" + w6.S(str, byteArrayOutputStream.toByteArray()) + " store cache[" + arrayList.size() + "].", null);
                    objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
                    Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
                    if (thM314exceptionOrNullimpl != null) {
                        com.tencent.mm.sdk.platformtools.m2.n("Finder.18054CacheVM", thM314exceptionOrNullimpl, "", new Object[0]);
                    }
                } catch (IOException e16) {
                    e = e16;
                    objectOutputStream = objectOutputStream2;
                    throw new ym5.i(e);
                } catch (Throwable th7) {
                    th = th7;
                    if (objectOutputStream2 != null) {
                        try {
                            objectOutputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                objectOutputStream2 = objectOutputStream;
            }
        } catch (IOException e17) {
            e = e17;
        }
    }
}
