package q53;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f333355d;

    /* renamed from: e */
    public final /* synthetic */ String f333356e;

    /* renamed from: f */
    public final /* synthetic */ String f333357f;

    /* renamed from: g */
    public final /* synthetic */ int f333358g;

    public m(o oVar, String str, String str2, int i16) {
        this.f333355d = oVar;
        this.f333356e = str;
        this.f333357f = str2;
        this.f333358g = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x00a0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r7 = this;
            q53.o r0 = r7.f333355d
            java.lang.String r1 = r7.f333356e
            java.lang.String r2 = "$deviceId"
            kotlin.jvm.internal.o.f(r1, r2)
            java.lang.String r1 = r7.f333357f
            java.lang.String r2 = "$wording"
            kotlin.jvm.internal.o.f(r1, r2)
            int r2 = r7.f333358g
            r0.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "showNotify isForeground:"
            r0.<init>(r3)
            rg0.y r3 = rg0.j1.n()
            r4 = 0
            if (r3 == 0) goto L2e
            com.tencent.mm.modelbase.s1 r3 = r3.f345592b
            if (r3 == 0) goto L2e
            boolean r3 = r3.f66676n
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L2f
        L2e:
            r3 = r4
        L2f:
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "MicroMsg.PushLoginUrlAutoLoginNewXmlReceived"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            java.nio.charset.Charset r0 = wk5.c.f393260a
            byte[] r1 = r1.getBytes(r0)
            java.lang.String r3 = "getBytes(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            r3 = 2
            byte[] r1 = android.util.Base64.decode(r1, r3)
            java.lang.String r5 = "decode(...)"
            kotlin.jvm.internal.o.f(r1, r5)
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r0)
            rg0.y r0 = rg0.j1.n()
            r1 = 1
            r6 = 0
            if (r0 == 0) goto L67
            com.tencent.mm.modelbase.s1 r0 = r0.f345592b
            if (r0 == 0) goto L67
            boolean r0 = r0.f66676n
            if (r0 != r1) goto L67
            r0 = r1
            goto L68
        L67:
            r0 = r6
        L68:
            if (r0 == 0) goto Lb7
            if (r2 == r1) goto La0
            if (r2 == r3) goto L9c
            r0 = 3
            if (r2 == r0) goto L98
            r0 = 6
            if (r2 == r0) goto L94
            r0 = 7
            if (r2 == r0) goto L90
            r0 = 8
            if (r2 == r0) goto L8c
            r0 = 10
            if (r2 == r0) goto L88
            r0 = 13
            if (r2 == r0) goto L84
            goto La0
        L84:
            r0 = 2131690035(0x7f0f0233, float:1.9009102E38)
            goto La3
        L88:
            r0 = 2131691208(0x7f0f06c8, float:1.9011481E38)
            goto La3
        L8c:
            r0 = 2131691088(0x7f0f0650, float:1.9011238E38)
            goto La3
        L90:
            r0 = 2131690030(0x7f0f022e, float:1.9009092E38)
            goto La3
        L94:
            r0 = 2131690027(0x7f0f022b, float:1.9009086E38)
            goto La3
        L98:
            r0 = 2131691316(0x7f0f0734, float:1.90117E38)
            goto La3
        L9c:
            r0 = 2131691220(0x7f0f06d4, float:1.9011506E38)
            goto La3
        La0:
            r0 = 2131691161(0x7f0f0699, float:1.9011386E38)
        La3:
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.graphics.drawable.Drawable r0 = r1.getDrawable(r0)
            if (r0 == 0) goto Lb1
            r1 = -1
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r0.setColorFilter(r1, r2)
        Lb1:
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            tw4.h7.d(r0, r5, r1, r6, r4)
            goto Lc3
        Lb7:
            rd5.u0 r0 = rd5.t0.f344539d
            q53.n r1 = new q53.n
            r1.<init>(r5)
            rd5.t0 r0 = (rd5.t0) r0
            r0.g(r1)
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q53.m.run():void");
    }
}
