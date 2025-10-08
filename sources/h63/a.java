package h63;

import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import vn.i1;

/* loaded from: classes13.dex */
public class a extends h {

    /* renamed from: w */
    public AudioTrack f259328w;

    /* renamed from: x */
    public int f259329x;

    /* renamed from: y */
    public int f259330y;

    /* renamed from: z */
    public boolean f259331z;

    public a(g gVar, q3 q3Var) {
        super(gVar, q3Var);
        this.f259331z = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e9  */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.media.MediaCrypto, android.view.Surface] */
    @Override // h63.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(vn.i1 r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h63.a.h(vn.i1):boolean");
    }

    @Override // h63.h
    public void j(i1 i1Var, MediaFormat mediaFormat) {
        m2.j("MicroMsg.AudioTrackDataSource", "%s on output format changed: %s", i(), mediaFormat);
        if (mediaFormat.containsKey("sample-rate")) {
            this.f259330y = mediaFormat.getInteger("sample-rate");
        }
    }

    @Override // h63.h
    public void k() throws IllegalStateException {
        m2.j("MicroMsg.AudioTrackDataSource", "%s on pause", i());
        AudioTrack audioTrack = this.f259328w;
        if (audioTrack == null || audioTrack.getState() != 1) {
            return;
        }
        this.f259328w.pause();
    }

    @Override // h63.h
    public boolean n(long j16, long j17, i1 i1Var, ByteBuffer byteBuffer, int i16, MediaCodec.BufferInfo bufferInfo) throws IllegalStateException {
        boolean z16;
        i();
        int i17 = this.f259348a;
        if (!(i17 == 3 || i17 == 5 || i17 == 7)) {
            m2.j("MicroMsg.AudioTrackDataSource", "%s it no need process buffer now state %d", i(), Integer.valueOf(this.f259348a));
            return false;
        }
        if (this.f259328w == null) {
            String strI = i();
            Integer numValueOf = Integer.valueOf(v());
            if (this.f259329x == 0) {
                this.f259329x = this.f259356i.getInteger("channel-count");
            }
            m2.j("MicroMsg.AudioTrackDataSource", "%s init audio track, sampleRate:%s, channels:%s", strI, numValueOf, Integer.valueOf(this.f259329x));
            if (this.f259329x == 0) {
                this.f259329x = this.f259356i.getInteger("channel-count");
            }
            int i18 = this.f259329x == 1 ? 4 : 12;
            sn.e eVar = new sn.e(3, v(), i18, 2, AudioTrack.getMinBufferSize(v(), i18, 2), 1);
            this.f259328w = eVar;
            if (eVar.getState() != 1) {
                m2.s("MicroMsg.AudioTrackDataSource", "%s can not create audio track [%d]", i(), Integer.valueOf(this.f259328w.getState()));
                this.f259328w.release();
                this.f259328w = null;
                z16 = false;
            } else {
                x(this.f259331z);
                z16 = true;
            }
            if (!z16) {
                return false;
            }
        }
        int i19 = this.f259348a;
        if ((i19 == 3 || i19 == 5 || i19 == 6) && (this.f259328w.getPlayState() == 2 || this.f259328w.getPlayState() == 1)) {
            w();
        }
        if ((this.f259348a == 4) && this.f259328w.getPlayState() == 3) {
            k();
        }
        try {
            this.f259349b.f259338f = bufferInfo.presentationTimeUs;
            int i26 = bufferInfo.size;
            byte[] bArr = new byte[i26];
            byteBuffer.get(bArr);
            byteBuffer.clear();
            boolean z17 = x8.f182599a;
            SystemClock.elapsedRealtime();
            if (i26 > 0) {
                this.f259328w.write(bArr, 0, i26);
            }
            i();
            long j18 = this.f259349b.f259338f;
            SystemClock.elapsedRealtime();
            i1Var.s(i16, false);
        } catch (Exception e16) {
            m2.e("MicroMsg.AudioTrackDataSource", "%s audio release output buffer error %s", i(), e16.toString());
        }
        return true;
    }

    @Override // h63.h
    public void o() {
        try {
            AudioTrack audioTrack = this.f259328w;
            if (audioTrack != null) {
                audioTrack.flush();
                this.f259328w.release();
            }
        } catch (Exception unused) {
        }
        super.o();
    }

    @Override // h63.h
    public String u() {
        return "audio";
    }

    public final int v() {
        if (this.f259330y == 0) {
            this.f259330y = this.f259356i.getInteger("sample-rate");
        }
        return this.f259330y;
    }

    public void w() throws IllegalStateException {
        m2.j("MicroMsg.AudioTrackDataSource", "%s on start", i());
        AudioTrack audioTrack = this.f259328w;
        if (audioTrack == null || audioTrack.getState() != 1) {
            return;
        }
        this.f259328w.play();
    }

    public void x(boolean z16) {
        if (this.f259328w == null) {
            m2.s("MicroMsg.AudioTrackDataSource", "%s set mute[%b] but audio track is null", i(), Boolean.valueOf(z16));
            this.f259331z = z16;
            return;
        }
        if (eo.h.a(21)) {
            i();
            if (z16) {
                this.f259328w.setStereoVolume(0.0f, 0.0f);
                return;
            } else {
                this.f259328w.setStereoVolume(1.0f, 1.0f);
                return;
            }
        }
        i();
        if (z16) {
            this.f259328w.setVolume(0.0f);
        } else {
            this.f259328w.setVolume(1.0f);
        }
    }
}
