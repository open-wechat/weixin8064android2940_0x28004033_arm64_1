package sb2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import qb2.fd;
import wq4.ku1;

/* loaded from: classes3.dex */
public final class d1 extends r62.h {

    /* renamed from: i, reason: collision with root package name */
    public final String f354464i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(r62.a commentItemDependency) {
        super(commentItemDependency);
        kotlin.jvm.internal.o.g(commentItemDependency, "commentItemDependency");
        this.f354464i = "CommentItemLocalSetManager";
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0190  */
    @Override // r62.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r27, od2.b2 r28, qb2.fd r29, int r30) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb2.d1.c(android.content.Context, od2.b2, qb2.fd, int):void");
    }

    @Override // r62.h
    public fd e(ku1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new qb2.t(msg);
    }

    @Override // r62.h
    public int m() {
        return 100001;
    }

    public final String p() throws Resources.NotFoundException {
        String string = a3.f181960a.getResources().getString(R.string.d5u);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final String q() throws Resources.NotFoundException {
        String string = a3.f181960a.getResources().getString(R.string.f47408da3);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
