package fj4;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f229832d;

    /* renamed from: e, reason: collision with root package name */
    public int f229833e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f229834f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f229835g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f229834f = str;
        this.f229835g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f229834f, this.f229835g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f229833e
            java.lang.String r2 = "MicroMsg.EmoticonInterceptor"
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L1c
            if (r1 != r4) goto L14
            java.lang.Object r0 = r8.f229832d
            com.tencent.mm.api.IEmojiInfo r0 = (com.tencent.mm.api.IEmojiInfo) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L62
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            kotlin.ResultKt.throwOnFailure(r9)
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r1 = "md5"
            java.lang.String r5 = r8.f229834f
            r9.putString(r1, r5)
            java.lang.String r1 = "emojiInfoBuf"
            java.lang.String r5 = r8.f229835g
            r9.putString(r1, r5)
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.z9.f182649a
            java.lang.Class<fj4.d> r5 = fj4.d.class
            android.os.Parcelable r9 = com.tencent.mm.ipcinvoker.d0.f(r1, r9, r5)
            com.tencent.mm.api.IEmojiInfo r9 = (com.tencent.mm.api.IEmojiInfo) r9
            if (r9 != 0) goto L44
            java.lang.String r9 = "input emojiInfoBuf is invalid"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r9, r3)
            return r3
        L44:
            r8.f229832d = r9
            r8.f229833e = r4
            th5.n r5 = new th5.n
            kotlin.coroutines.Continuation r6 = uh5.f.b(r8)
            r5.<init>(r6)
            fj4.a r6 = new fj4.a
            r6.<init>(r5)
            java.lang.Class<fj4.f> r7 = fj4.f.class
            com.tencent.mm.ipcinvoker.d0.d(r1, r9, r7, r6)
            java.lang.Object r9 = r5.a()
            if (r9 != r0) goto L62
            return r0
        L62:
            r0 = r9
            com.tencent.mm.ipcinvoker.type.IPCString r0 = (com.tencent.mm.ipcinvoker.type.IPCString) r0
            r1 = 0
            if (r0 == 0) goto L7a
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L7a
            int r0 = r0.length()
            if (r0 <= 0) goto L76
            r0 = r4
            goto L77
        L76:
            r0 = r1
        L77:
            if (r0 != r4) goto L7a
            goto L7b
        L7a:
            r4 = r1
        L7b:
            if (r4 == 0) goto L7e
            goto L7f
        L7e:
            r9 = r3
        L7f:
            com.tencent.mm.ipcinvoker.type.IPCString r9 = (com.tencent.mm.ipcinvoker.type.IPCString) r9
            if (r9 == 0) goto L94
            java.lang.String r9 = r9.f64406d     // Catch: java.lang.Exception -> L8c
            r0 = -1
            byte[] r9 = com.tencent.mm.vfs.w6.O(r9, r1, r0)     // Catch: java.lang.Exception -> L8c
            r3 = r9
            goto L94
        L8c:
            r9 = move-exception
            java.lang.String r0 = "failed to read emoticon file"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r9, r0, r1)
        L94:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: fj4.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
