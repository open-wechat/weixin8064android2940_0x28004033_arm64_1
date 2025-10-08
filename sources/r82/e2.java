package r82;

import com.tencent.trtc.TXChorusMusicPlayer;
import kotlin.coroutines.Continuation;
import wq4.sq1;

/* loaded from: classes3.dex */
public final class e2 extends vh5.l implements di5.p {
    public final /* synthetic */ TXChorusMusicPlayer.TXChorusRole A;

    /* renamed from: d, reason: collision with root package name */
    public Object f343170d;

    /* renamed from: e, reason: collision with root package name */
    public Object f343171e;

    /* renamed from: f, reason: collision with root package name */
    public Object f343172f;

    /* renamed from: g, reason: collision with root package name */
    public Object f343173g;

    /* renamed from: h, reason: collision with root package name */
    public Object f343174h;

    /* renamed from: i, reason: collision with root package name */
    public Object f343175i;

    /* renamed from: m, reason: collision with root package name */
    public Object f343176m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f343177n;

    /* renamed from: o, reason: collision with root package name */
    public long f343178o;

    /* renamed from: p, reason: collision with root package name */
    public int f343179p;

    /* renamed from: q, reason: collision with root package name */
    public int f343180q;

    /* renamed from: r, reason: collision with root package name */
    public int f343181r;

    /* renamed from: s, reason: collision with root package name */
    public int f343182s;

    /* renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f343183t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ sq1 f343184u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f343185v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ o2 f343186w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f343187x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.e1 f343188y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ di5.p f343189z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(sq1 sq1Var, boolean z16, o2 o2Var, kotlin.jvm.internal.h0 h0Var, kotlinx.coroutines.e1 e1Var, di5.p pVar, TXChorusMusicPlayer.TXChorusRole tXChorusRole, Continuation continuation) {
        super(2, continuation);
        this.f343184u = sq1Var;
        this.f343185v = z16;
        this.f343186w = o2Var;
        this.f343187x = h0Var;
        this.f343188y = e1Var;
        this.f343189z = pVar;
        this.A = tXChorusRole;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e2 e2Var = new e2(this.f343184u, this.f343185v, this.f343186w, this.f343187x, this.f343188y, this.f343189z, this.A, continuation);
        e2Var.f343183t = obj;
        return e2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0452 A[Catch: all -> 0x0630, TryCatch #0 {all -> 0x0630, blocks: (B:13:0x004e, B:95:0x043f, B:97:0x0443, B:102:0x044e, B:104:0x0452, B:113:0x04b4, B:117:0x04c3, B:120:0x04cb, B:126:0x04f6, B:134:0x050b, B:137:0x0513, B:135:0x050e, B:136:0x0511, B:151:0x0580, B:118:0x04c6, B:119:0x04c9, B:107:0x047d, B:16:0x007b, B:73:0x0392, B:75:0x039a, B:77:0x03ce, B:79:0x03d2, B:80:0x03df, B:82:0x03e7, B:86:0x03ee, B:89:0x03f3, B:90:0x03f5, B:91:0x0406, B:19:0x00b2, B:54:0x02ad, B:56:0x02d1, B:58:0x02d5, B:61:0x02db, B:63:0x032f, B:65:0x0333, B:67:0x0340, B:69:0x0344, B:141:0x052c, B:144:0x0545, B:22:0x00ef, B:32:0x01b9, B:35:0x01c6, B:28:0x017b, B:36:0x0203, B:38:0x020d, B:40:0x0235, B:42:0x0239, B:44:0x024f, B:46:0x0253, B:48:0x025e, B:50:0x026b, B:55:0x02bc, B:148:0x0567, B:25:0x0124), top: B:169:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x04b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x04f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0511 A[Catch: all -> 0x0630, TryCatch #0 {all -> 0x0630, blocks: (B:13:0x004e, B:95:0x043f, B:97:0x0443, B:102:0x044e, B:104:0x0452, B:113:0x04b4, B:117:0x04c3, B:120:0x04cb, B:126:0x04f6, B:134:0x050b, B:137:0x0513, B:135:0x050e, B:136:0x0511, B:151:0x0580, B:118:0x04c6, B:119:0x04c9, B:107:0x047d, B:16:0x007b, B:73:0x0392, B:75:0x039a, B:77:0x03ce, B:79:0x03d2, B:80:0x03df, B:82:0x03e7, B:86:0x03ee, B:89:0x03f3, B:90:0x03f5, B:91:0x0406, B:19:0x00b2, B:54:0x02ad, B:56:0x02d1, B:58:0x02d5, B:61:0x02db, B:63:0x032f, B:65:0x0333, B:67:0x0340, B:69:0x0344, B:141:0x052c, B:144:0x0545, B:22:0x00ef, B:32:0x01b9, B:35:0x01c6, B:28:0x017b, B:36:0x0203, B:38:0x020d, B:40:0x0235, B:42:0x0239, B:44:0x024f, B:46:0x0253, B:48:0x025e, B:50:0x026b, B:55:0x02bc, B:148:0x0567, B:25:0x0124), top: B:169:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x020d A[Catch: all -> 0x0630, TryCatch #0 {all -> 0x0630, blocks: (B:13:0x004e, B:95:0x043f, B:97:0x0443, B:102:0x044e, B:104:0x0452, B:113:0x04b4, B:117:0x04c3, B:120:0x04cb, B:126:0x04f6, B:134:0x050b, B:137:0x0513, B:135:0x050e, B:136:0x0511, B:151:0x0580, B:118:0x04c6, B:119:0x04c9, B:107:0x047d, B:16:0x007b, B:73:0x0392, B:75:0x039a, B:77:0x03ce, B:79:0x03d2, B:80:0x03df, B:82:0x03e7, B:86:0x03ee, B:89:0x03f3, B:90:0x03f5, B:91:0x0406, B:19:0x00b2, B:54:0x02ad, B:56:0x02d1, B:58:0x02d5, B:61:0x02db, B:63:0x032f, B:65:0x0333, B:67:0x0340, B:69:0x0344, B:141:0x052c, B:144:0x0545, B:22:0x00ef, B:32:0x01b9, B:35:0x01c6, B:28:0x017b, B:36:0x0203, B:38:0x020d, B:40:0x0235, B:42:0x0239, B:44:0x024f, B:46:0x0253, B:48:0x025e, B:50:0x026b, B:55:0x02bc, B:148:0x0567, B:25:0x0124), top: B:169:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02d5 A[Catch: all -> 0x0630, TryCatch #0 {all -> 0x0630, blocks: (B:13:0x004e, B:95:0x043f, B:97:0x0443, B:102:0x044e, B:104:0x0452, B:113:0x04b4, B:117:0x04c3, B:120:0x04cb, B:126:0x04f6, B:134:0x050b, B:137:0x0513, B:135:0x050e, B:136:0x0511, B:151:0x0580, B:118:0x04c6, B:119:0x04c9, B:107:0x047d, B:16:0x007b, B:73:0x0392, B:75:0x039a, B:77:0x03ce, B:79:0x03d2, B:80:0x03df, B:82:0x03e7, B:86:0x03ee, B:89:0x03f3, B:90:0x03f5, B:91:0x0406, B:19:0x00b2, B:54:0x02ad, B:56:0x02d1, B:58:0x02d5, B:61:0x02db, B:63:0x032f, B:65:0x0333, B:67:0x0340, B:69:0x0344, B:141:0x052c, B:144:0x0545, B:22:0x00ef, B:32:0x01b9, B:35:0x01c6, B:28:0x017b, B:36:0x0203, B:38:0x020d, B:40:0x0235, B:42:0x0239, B:44:0x024f, B:46:0x0253, B:48:0x025e, B:50:0x026b, B:55:0x02bc, B:148:0x0567, B:25:0x0124), top: B:169:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02db A[Catch: all -> 0x0630, TryCatch #0 {all -> 0x0630, blocks: (B:13:0x004e, B:95:0x043f, B:97:0x0443, B:102:0x044e, B:104:0x0452, B:113:0x04b4, B:117:0x04c3, B:120:0x04cb, B:126:0x04f6, B:134:0x050b, B:137:0x0513, B:135:0x050e, B:136:0x0511, B:151:0x0580, B:118:0x04c6, B:119:0x04c9, B:107:0x047d, B:16:0x007b, B:73:0x0392, B:75:0x039a, B:77:0x03ce, B:79:0x03d2, B:80:0x03df, B:82:0x03e7, B:86:0x03ee, B:89:0x03f3, B:90:0x03f5, B:91:0x0406, B:19:0x00b2, B:54:0x02ad, B:56:0x02d1, B:58:0x02d5, B:61:0x02db, B:63:0x032f, B:65:0x0333, B:67:0x0340, B:69:0x0344, B:141:0x052c, B:144:0x0545, B:22:0x00ef, B:32:0x01b9, B:35:0x01c6, B:28:0x017b, B:36:0x0203, B:38:0x020d, B:40:0x0235, B:42:0x0239, B:44:0x024f, B:46:0x0253, B:48:0x025e, B:50:0x026b, B:55:0x02bc, B:148:0x0567, B:25:0x0124), top: B:169:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039a A[Catch: all -> 0x0630, TryCatch #0 {all -> 0x0630, blocks: (B:13:0x004e, B:95:0x043f, B:97:0x0443, B:102:0x044e, B:104:0x0452, B:113:0x04b4, B:117:0x04c3, B:120:0x04cb, B:126:0x04f6, B:134:0x050b, B:137:0x0513, B:135:0x050e, B:136:0x0511, B:151:0x0580, B:118:0x04c6, B:119:0x04c9, B:107:0x047d, B:16:0x007b, B:73:0x0392, B:75:0x039a, B:77:0x03ce, B:79:0x03d2, B:80:0x03df, B:82:0x03e7, B:86:0x03ee, B:89:0x03f3, B:90:0x03f5, B:91:0x0406, B:19:0x00b2, B:54:0x02ad, B:56:0x02d1, B:58:0x02d5, B:61:0x02db, B:63:0x032f, B:65:0x0333, B:67:0x0340, B:69:0x0344, B:141:0x052c, B:144:0x0545, B:22:0x00ef, B:32:0x01b9, B:35:0x01c6, B:28:0x017b, B:36:0x0203, B:38:0x020d, B:40:0x0235, B:42:0x0239, B:44:0x024f, B:46:0x0253, B:48:0x025e, B:50:0x026b, B:55:0x02bc, B:148:0x0567, B:25:0x0124), top: B:169:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0443 A[Catch: all -> 0x0630, TryCatch #0 {all -> 0x0630, blocks: (B:13:0x004e, B:95:0x043f, B:97:0x0443, B:102:0x044e, B:104:0x0452, B:113:0x04b4, B:117:0x04c3, B:120:0x04cb, B:126:0x04f6, B:134:0x050b, B:137:0x0513, B:135:0x050e, B:136:0x0511, B:151:0x0580, B:118:0x04c6, B:119:0x04c9, B:107:0x047d, B:16:0x007b, B:73:0x0392, B:75:0x039a, B:77:0x03ce, B:79:0x03d2, B:80:0x03df, B:82:0x03e7, B:86:0x03ee, B:89:0x03f3, B:90:0x03f5, B:91:0x0406, B:19:0x00b2, B:54:0x02ad, B:56:0x02d1, B:58:0x02d5, B:61:0x02db, B:63:0x032f, B:65:0x0333, B:67:0x0340, B:69:0x0344, B:141:0x052c, B:144:0x0545, B:22:0x00ef, B:32:0x01b9, B:35:0x01c6, B:28:0x017b, B:36:0x0203, B:38:0x020d, B:40:0x0235, B:42:0x0239, B:44:0x024f, B:46:0x0253, B:48:0x025e, B:50:0x026b, B:55:0x02bc, B:148:0x0567, B:25:0x0124), top: B:169:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0448  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x01a1 -> B:32:0x01b9). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.e2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
