package r34;

import android.media.AudioTrack;
import android.os.Looper;
import com.tencent.mm.plugin.talkroom.component.v2engine;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import rd5.t0;

/* loaded from: classes11.dex */
public class a0 extends m implements Runnable {

    /* renamed from: z */
    public static final int f341776z = u34.a.f369585a;

    /* renamed from: e */
    public final int f341777e;

    /* renamed from: f */
    public final int f341778f;

    /* renamed from: g */
    public AudioTrack f341779g;

    /* renamed from: h */
    public final v2engine f341780h;

    /* renamed from: i */
    public final h f341781i;

    /* renamed from: m */
    public final q3 f341782m;

    /* renamed from: n */
    public final Object f341783n;

    /* renamed from: o */
    public boolean f341784o;

    /* renamed from: p */
    public boolean f341785p;

    /* renamed from: q */
    public boolean f341786q;

    /* renamed from: r */
    public boolean f341787r;

    /* renamed from: s */
    public long f341788s;

    /* renamed from: t */
    public boolean f341789t;

    /* renamed from: u */
    public int f341790u;

    /* renamed from: v */
    public int f341791v;

    /* renamed from: w */
    public long f341792w;

    /* renamed from: x */
    public short f341793x;

    /* renamed from: y */
    public short f341794y;

    public a0(v2engine v2engineVar, h hVar) throws IllegalStateException {
        int i16 = f341776z;
        this.f341777e = i16;
        this.f341778f = (i16 / 1000) * 20 * 2;
        this.f341782m = new q3(Looper.getMainLooper());
        this.f341783n = new Object();
        this.f341784o = false;
        this.f341786q = true;
        this.f341787r = false;
        this.f341788s = 0L;
        this.f341789t = true;
        this.f341791v = 0;
        this.f341792w = 0L;
        this.f341780h = v2engineVar;
        this.f341781i = hVar;
        this.f341785p = true;
        AudioTrack audioTrack = this.f341779g;
        if (audioTrack != null && audioTrack.getState() == 1) {
            this.f341779g.stop();
        }
        AudioTrack audioTrack2 = this.f341779g;
        if (audioTrack2 != null) {
            try {
                audioTrack2.release();
            } catch (Exception unused) {
            }
        }
        nf1.f.da("music").z(true);
        int iG = nf1.f.f310832h.g(true);
        int minBufferSize = AudioTrack.getMinBufferSize(this.f341777e, 2, 2);
        if (minBufferSize == -2 || minBufferSize == -1) {
            return;
        }
        this.f341779g = new sn.e(iG, this.f341777e, 2, 2, minBufferSize * 8, 1);
        this.f341785p = false;
    }

    @Override // r34.n
    public void P0() throws IllegalStateException {
        this.f341786q = true;
        AudioTrack audioTrack = this.f341779g;
        if (audioTrack == null || audioTrack.getState() != 1) {
            return;
        }
        this.f341779g.pause();
    }

    @Override // r34.n
    public void c1() throws IllegalStateException {
        AudioTrack audioTrack = this.f341779g;
        if (audioTrack != null && audioTrack.getState() == 1) {
            this.f341779g.play();
        }
        synchronized (this.f341783n) {
            this.f341786q = false;
            this.f341783n.notify();
        }
        this.f341794y = (short) 0;
        this.f341793x = (short) 0;
    }

    @Override // r34.n
    public int e1() {
        short s16 = this.f341794y;
        short s17 = this.f341793x;
        if (s16 < s17) {
            this.f341794y = s17;
        }
        short s18 = this.f341794y;
        if (s18 == 0) {
            return 0;
        }
        short s19 = (short) ((s17 * 100) / s18);
        this.f341793x = (short) 0;
        return s19;
    }

    @Override // r34.n
    public void release() throws IllegalStateException {
        m2.j("MicroMsg.TalkRoomPlayer", "release", null);
        this.f341784o = true;
        AudioTrack audioTrack = this.f341779g;
        if (audioTrack != null && audioTrack.getState() == 1) {
            this.f341779g.stop();
        }
        AudioTrack audioTrack2 = this.f341779g;
        if (audioTrack2 != null) {
            audioTrack2.release();
        }
        synchronized (this.f341783n) {
            this.f341786q = false;
            this.f341783n.notify();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:233:0x011f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0000 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.IllegalStateException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r34.a0.run():void");
    }

    @Override // r34.n
    public void start() {
        ((t0) t0.f344539d).p(this);
    }
}
