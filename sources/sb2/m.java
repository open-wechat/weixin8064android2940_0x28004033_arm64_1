package sb2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import qb2.b7;
import qb2.fd;
import qb2.jd;
import wq4.wu3;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class m extends r62.h implements jd {

    /* renamed from: i, reason: collision with root package name */
    public final r62.a f354521i;

    /* renamed from: j, reason: collision with root package name */
    public final String f354522j;

    /* renamed from: k, reason: collision with root package name */
    public wu3 f354523k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r62.a liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f354521i = liveContext;
        this.f354522j = "CommentItemAskProduct";
        this.f354523k = wu3.SUCCESS;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    @Override // r62.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r38, od2.b2 r39, qb2.fd r40, int r41) {
        /*
            Method dump skipped, instructions count: 982
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb2.m.c(android.content.Context, od2.b2, qb2.fd, int):void");
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new b7(msg);
    }

    @Override // qb2.jd
    public wu3 getStatus() {
        return this.f354523k;
    }

    @Override // r62.h
    public int m() {
        return 20112;
    }

    public final String p() throws Resources.NotFoundException {
        String string = a3.f181960a.getResources().getString(R.string.moj);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // qb2.jd
    public void s(wu3 wu3Var) {
        kotlin.jvm.internal.o.g(wu3Var, "<set-?>");
        this.f354523k = wu3Var;
    }
}
