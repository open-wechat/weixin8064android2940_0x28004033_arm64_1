package hl1;

import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.km3;
import wq4.us3;

/* loaded from: classes6.dex */
public final class h extends a {

    /* renamed from: a, reason: collision with root package name */
    public static final h f263156a = new h();

    @Override // hl1.e
    public boolean a(gl1.b request) {
        o.g(request, "request");
        return request.f254260e.length() > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    @Override // hl1.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(gl1.b r18, gl1.a r19) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hl1.h.b(gl1.b, gl1.a):boolean");
    }

    public final void d(us3 us3Var, String str, String str2) {
        if (str == null || str.length() == 0) {
            return;
        }
        LinkedList linkedList = us3Var.f411928g;
        km3 km3Var = new km3();
        km3Var.f403255d = str;
        km3Var.f403256e = str2;
        linkedList.push(km3Var);
    }

    @Override // hl1.e
    public String name() {
        return "MicroMsg.WebTransferContentFetcher";
    }
}
