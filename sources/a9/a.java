package a9;

import java.util.List;

/* loaded from: classes15.dex */
public final class a extends y8.b {

    /* renamed from: m */
    public final j f1640m;

    public a(List list) {
        super("DvbDecoder");
        byte[] bArr = (byte[]) list.get(0);
        int length = bArr.length;
        int i16 = 0 + 1;
        int i17 = i16 + 1;
        int i18 = ((bArr[0] & 255) << 8) | (bArr[i16] & 255);
        int i19 = i17 + 1;
        this.f1640m = new j(i18, (bArr[i19] & 255) | ((bArr[i17] & 255) << 8));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v0 a9.k, still in use, count: 2, list:
          (r3v0 a9.k) from 0x02f1: PHI (r3v1 a9.k) = (r3v0 a9.k), (r3v8 a9.k) binds: [B:254:0x02e7, B:293:0x0422] A[DONT_GENERATE, DONT_INLINE]
          (r3v0 a9.k) from 0x024c: MOVE (r26v3 a9.k) = (r3v0 a9.k)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    @Override // y8.b
    public y8.d f(byte[] r48, int r49, boolean r50) {
        /*
            Method dump skipped, instructions count: 1298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a9.a.f(byte[], int, boolean):y8.d");
    }
}
