package p8;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import c8.s;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.Arrays;

/* loaded from: classes15.dex */
public final class g extends c8.a implements Handler.Callback {

    /* renamed from: o, reason: collision with root package name */
    public final d f325685o;

    /* renamed from: p, reason: collision with root package name */
    public final f f325686p;

    /* renamed from: q, reason: collision with root package name */
    public final Handler f325687q;

    /* renamed from: r, reason: collision with root package name */
    public final s f325688r;

    /* renamed from: s, reason: collision with root package name */
    public final e f325689s;

    /* renamed from: t, reason: collision with root package name */
    public final Metadata[] f325690t;

    /* renamed from: u, reason: collision with root package name */
    public final long[] f325691u;

    /* renamed from: v, reason: collision with root package name */
    public int f325692v;

    /* renamed from: w, reason: collision with root package name */
    public int f325693w;

    /* renamed from: x, reason: collision with root package name */
    public b f325694x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f325695y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, Looper looper) {
        super(4);
        d dVar = d.f325683a;
        fVar.getClass();
        this.f325686p = fVar;
        this.f325687q = looper == null ? null : new Handler(looper, this);
        this.f325685o = dVar;
        this.f325688r = new s();
        this.f325689s = new e();
        this.f325690t = new Metadata[5];
        this.f325691u = new long[5];
    }

    @Override // c8.c0
    public int c(Format format) {
        ((c) this.f325685o).getClass();
        String str = format.f25709i;
        return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) ? 4 : 0;
    }

    @Override // c8.b0
    public boolean h() {
        return this.f325695y;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        this.f325686p.s((Metadata) message.obj);
        return true;
    }

    @Override // c8.b0
    public void i(long j16, long j17) {
        boolean z16 = this.f325695y;
        long[] jArr = this.f325691u;
        Metadata[] metadataArr = this.f325690t;
        if (!z16 && this.f325693w < 5) {
            e eVar = this.f325689s;
            eVar.l();
            s sVar = this.f325688r;
            if (v(sVar, eVar, false) == -4) {
                if (eVar.b(4)) {
                    this.f325695y = true;
                } else if (!eVar.k()) {
                    eVar.f325684i = sVar.f20607a.C;
                    eVar.f219617f.flip();
                    int i16 = (this.f325692v + this.f325693w) % 5;
                    metadataArr[i16] = this.f325694x.a(eVar);
                    jArr[i16] = eVar.f219618g;
                    this.f325693w++;
                }
            }
        }
        if (this.f325693w > 0) {
            int i17 = this.f325692v;
            if (jArr[i17] <= j16) {
                Metadata metadata = metadataArr[i17];
                Handler handler = this.f325687q;
                if (handler != null) {
                    handler.obtainMessage(0, metadata).sendToTarget();
                } else {
                    this.f325686p.s(metadata);
                }
                int i18 = this.f325692v;
                metadataArr[i18] = null;
                this.f325692v = (i18 + 1) % 5;
                this.f325693w--;
            }
        }
    }

    @Override // c8.b0
    public boolean isReady() {
        return true;
    }

    @Override // c8.a
    public void m() {
        Arrays.fill(this.f325690t, (Object) null);
        this.f325692v = 0;
        this.f325693w = 0;
        this.f325694x = null;
    }

    @Override // c8.a
    public void p(long j16, boolean z16) {
        Arrays.fill(this.f325690t, (Object) null);
        this.f325692v = 0;
        this.f325693w = 0;
        this.f325695y = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0017  */
    @Override // c8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void u(com.google.android.exoplayer2.Format[] r2, long r3) {
        /*
            r1 = this;
            r3 = 0
            r2 = r2[r3]
            p8.d r4 = r1.f325685o
            p8.c r4 = (p8.c) r4
            r4.getClass()
            java.lang.String r2 = r2.f25709i
            r2.getClass()
            int r4 = r2.hashCode()
            r0 = -1
            switch(r4) {
                case -1248341703: goto L2f;
                case 1154383568: goto L24;
                case 1652648887: goto L19;
                default: goto L17;
            }
        L17:
            r3 = r0
            goto L38
        L19:
            java.lang.String r3 = "application/x-scte35"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L22
            goto L17
        L22:
            r3 = 2
            goto L38
        L24:
            java.lang.String r3 = "application/x-emsg"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L2d
            goto L17
        L2d:
            r3 = 1
            goto L38
        L2f:
            java.lang.String r4 = "application/id3"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L38
            goto L17
        L38:
            switch(r3) {
                case 0: goto L4f;
                case 1: goto L49;
                case 2: goto L43;
                default: goto L3b;
            }
        L3b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Attempted to create decoder for unsupported format"
            r2.<init>(r3)
            throw r2
        L43:
            s8.b r2 = new s8.b
            r2.<init>()
            goto L55
        L49:
            q8.b r2 = new q8.b
            r2.<init>()
            goto L55
        L4f:
            r8.i r2 = new r8.i
            r3 = 0
            r2.<init>(r3)
        L55:
            r1.f325694x = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p8.g.u(com.google.android.exoplayer2.Format[], long):void");
    }
}
