package y62;

import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f430717d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(String str, Continuation continuation) {
        super(2, continuation);
        this.f430717d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g8(this.f430717d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k92.f fVar = k92.f.f287813a;
        String path = this.f430717d;
        String strT = wk5.i0.t(path, ".zip", "", false, 4, null);
        kotlin.jvm.internal.o.g(path, "path");
        try {
            com.tencent.mm.vfs.x1 x1Var = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderInteractiveGiftLoader", "unzipFile path:" + path + ", targetPath:" + strT, null);
            if (com.tencent.mm.vfs.w6.k(strT)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderInteractiveGiftLoader", "fileExist", null);
            } else {
                int iR = com.tencent.mm.vfs.w6.R(path, strT);
                if (iR < 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderInteractiveGiftLoader", "unzip failed. unzipRet=" + iR, null);
                    return new k92.a(10002);
                }
            }
            List listJ = com.tencent.mm.vfs.e8.j(com.tencent.mm.vfs.w6.t(strT, false));
            if (listJ != null) {
                Iterator it = listJ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String name = ((com.tencent.mm.vfs.x1) next).f199918b;
                    kotlin.jvm.internal.o.f(name, "name");
                    if (!wk5.i0.w(name, "_", false)) {
                        x1Var = next;
                        break;
                    }
                }
                x1Var = x1Var;
            }
            if (x1Var == null) {
                return new k92.a(10002);
            }
            return new k92.b(strT + '/' + x1Var.f199918b);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderInteractiveGiftLoader", "unzipFile failed.", e16);
            return new k92.a(10002);
        }
    }
}
