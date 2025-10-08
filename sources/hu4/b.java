package hu4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import jp1.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import t64.p;
import wq4.q84;

/* loaded from: classes4.dex */
public final class b implements iu4.g {

    /* renamed from: a */
    public static final b f265249a = new b();

    @Override // iu4.g
    public void a(Context context, String snsId) {
        o.g(context, "context");
        o.g(snsId, "snsId");
        m2.j("PlatformOp", "showDetailUI() called with: context = " + context + ", snsId = " + snsId, null);
        lp1.g.f299044a.j("MomentsTogetherHistoryBrowsing", "withFriendDetailCount", snsId, u.f281700h);
    }

    @Override // iu4.g
    public p b(int i16, q84 media, int i17) {
        o.g(media, "media");
        o.d(null);
        return null;
    }

    @Override // iu4.g
    public void c(Context context, int i16, boolean z16, iu4.e data) {
        o.g(context, "context");
        o.g(data, "data");
        m2.j("PlatformOp", "imagePreview() called with: context = " + context + ", localId = " + i16, null);
        lp1.g.f299044a.j("MomentsTogetherHistoryBrowsing", "withFriendGalleryCount", Integer.valueOf(i16), u.f281700h);
    }

    @Override // iu4.g
    public boolean d() {
        return false;
    }

    @Override // iu4.g
    public String e() {
        return "";
    }

    @Override // iu4.g
    public Object f(String str, String str2, boolean z16, Continuation continuation) {
        return null;
    }

    @Override // iu4.g
    public String g(Context context, int i16) {
        o.g(context, "context");
        m2.j("PlatformOp", "getDisplayTime() called with: context = " + context + ", createTime = " + i16, null);
        return "";
    }

    @Override // iu4.g
    public String getDisplayName(String userName) {
        o.g(userName, "userName");
        m2.j("PlatformOp", "getDisplayName() called with: userName = ".concat(userName), null);
        return "";
    }

    @Override // iu4.g
    public String getUsername() {
        return "";
    }

    @Override // iu4.g
    public void h(Context context, String username, int i16, int i17) {
        o.g(context, "context");
        o.g(username, "username");
    }

    @Override // iu4.g
    public void i(Context context, x0 scope, String seq, int i16, int i17, l cb6) {
        o.g(context, "context");
        o.g(scope, "scope");
        o.g(seq, "seq");
        o.g(cb6, "cb");
    }

    @Override // iu4.g
    public Object j(q84 q84Var, boolean z16, Continuation continuation) {
        m2.j("PlatformOp", "getSnsMediaBitmap() called with: mediaId = " + q84Var.f408099d + ", thumb = " + z16, null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    @Override // iu4.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object k(long r5, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof hu4.a
            if (r0 == 0) goto L13
            r0 = r8
            hu4.a r0 = (hu4.a) r0
            int r1 = r0.f265248f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f265248f = r1
            goto L18
        L13:
            hu4.a r0 = new hu4.a
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f265246d
            uh5.a r1 = uh5.a.f373049d
            int r0 = r0.f265248f
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L34
            if (r0 != r2) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            iu4.k r8 = (iu4.k) r8
            if (r8 != 0) goto L57
            goto L52
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "getPage() called with: feedId = "
            r8.<init>(r0)
            r8.append(r5)
            java.lang.String r5 = ", pageSize = "
            r8.append(r5)
            r8.append(r7)
            java.lang.String r5 = r8.toString()
            java.lang.String r6 = "PlatformOp"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r1)
        L52:
            iu4.i r8 = new iu4.i
            r8.<init>(r1, r2, r1)
        L57:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: hu4.b.k(long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // iu4.g
    public String l() {
        return "";
    }

    @Override // iu4.g
    public String m(int i16, q84 media) {
        o.g(media, "media");
        return null;
    }

    @Override // iu4.g
    public long n(String snsId) {
        o.g(snsId, "snsId");
        return 0L;
    }

    @Override // iu4.g
    public Object o(String str, Continuation continuation) {
        m2.j("PlatformOp", "getAvatarBitmap() called with: userName = " + str, null);
        return null;
    }

    @Override // iu4.g
    public boolean p() {
        return false;
    }

    @Override // iu4.g
    public String q() {
        return "";
    }

    @Override // iu4.g
    public int r() {
        return 0;
    }
}
