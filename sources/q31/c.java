package q31;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import rd5.t0;

/* loaded from: classes8.dex */
public class c extends v93.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f332843a;

    public c(f fVar) {
        this.f332843a = fVar;
    }

    @Override // v93.b
    public void a(final v93.a aVar, final int i16, final int i17, final int i18, byte[] bArr) {
        if (this.f332843a.a() || this.f332843a.b()) {
            return;
        }
        final byte[] bArr2 = (byte[]) bArr.clone();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Runnable runnable = new Runnable() { // from class: q31.c$$a
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                int i19 = i18;
                byte[] bArr3 = bArr2;
                long j16 = jCurrentTimeMillis;
                f fVar = this.f332844d.f332843a;
                Map map = fVar.f332864b;
                v93.a aVar2 = aVar;
                b bVar = (b) ((HashMap) map).get(Short.valueOf(aVar2.f380350a));
                int i26 = i17;
                if (bVar == null) {
                    StringBuilder sb6 = new StringBuilder("[hilive] AbstractAudioOutputListener onOutput failed, sessionId: ");
                    short s16 = aVar2.f380350a;
                    sb6.append((int) s16);
                    sb6.append(" audioType: ");
                    sb6.append(aVar2.f380351b);
                    sb6.append(" audioId: ");
                    sb6.append(aVar2.f380352c);
                    sb6.append(" format: ");
                    sb6.append(i16);
                    sb6.append(" channel: ");
                    sb6.append(i26);
                    sb6.append(" samplerate: ");
                    sb6.append(i19);
                    sb6.append(" size: ");
                    sb6.append(bArr3.length);
                    m2.s("MicroMsg.GameRecordAudioLogic", sb6.toString(), null);
                    bVar = new b(s16, false);
                    ((HashMap) fVar.f332864b).put(Short.valueOf(s16), bVar);
                }
                bVar.d((short) i26, i19, bArr3, j16);
            }
        };
        ((t0) t0.f344539d).h(runnable, this.f332843a.f332863a);
    }

    @Override // v93.b
    public void b(final v93.a aVar, final int i16, final int i17, final int i18, float[] fArr) {
        if (this.f332843a.a() || this.f332843a.b()) {
            return;
        }
        final float[] fArr2 = (float[]) fArr.clone();
        Runnable runnable = new Runnable() { // from class: q31.c$$d
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                f fVar = this.f332855d.f332843a;
                Map map = fVar.f332864b;
                v93.a aVar2 = aVar;
                b bVar = (b) ((HashMap) map).get(Short.valueOf(aVar2.f380350a));
                int i19 = i17;
                int i26 = i18;
                float[] fArr3 = fArr2;
                if (bVar == null) {
                    StringBuilder sb6 = new StringBuilder("[hilive] AbstractAudioOutputListener onOutput failed, sessionId: ");
                    short s16 = aVar2.f380350a;
                    sb6.append((int) s16);
                    sb6.append(" audioType: ");
                    sb6.append(aVar2.f380351b);
                    sb6.append(" audioId: ");
                    sb6.append(aVar2.f380352c);
                    sb6.append(" format: ");
                    sb6.append(i16);
                    sb6.append(" channel: ");
                    sb6.append(i19);
                    sb6.append(" samplerate: ");
                    sb6.append(i26);
                    sb6.append(" size: ");
                    sb6.append(fArr3.length);
                    m2.s("MicroMsg.GameRecordAudioLogic", sb6.toString(), null);
                    bVar = new b(s16, false);
                    ((HashMap) fVar.f332864b).put(Short.valueOf(s16), bVar);
                }
                bVar.e((short) i19, i26, fArr3);
            }
        };
        ((t0) t0.f344539d).h(runnable, this.f332843a.f332863a);
    }

    @Override // v93.b
    public void c(final v93.a aVar) {
        if (this.f332843a.a() || this.f332843a.b()) {
            return;
        }
        ((t0) t0.f344539d).h(new Runnable() { // from class: q31.c$$b
            @Override // java.lang.Runnable
            public final void run() {
                f fVar = this.f332851d.f332843a;
                Map map = fVar.f332864b;
                v93.a aVar2 = aVar;
                Short shValueOf = Short.valueOf(aVar2.f380350a);
                short s16 = aVar2.f380350a;
                ((HashMap) map).put(shValueOf, new b(s16, false));
                m2.j("MicroMsg.GameRecordAudioLogic", "[hilive] onStart sessionId: " + ((int) s16) + " audioType: " + aVar2.f380351b + " audioId: " + aVar2.f380352c + " mStreams: " + ((HashMap) fVar.f332864b).size(), null);
            }
        }, this.f332843a.f332863a);
    }

    @Override // v93.b
    public void d(final v93.a aVar) {
        Runnable runnable = new Runnable() { // from class: q31.c$$c
            @Override // java.lang.Runnable
            public final void run() {
                c cVar = this.f332853d;
                cVar.getClass();
                StringBuilder sb6 = new StringBuilder("[hilive] AbstractAudioOutputListener onStop sessionId: ");
                v93.a aVar2 = aVar;
                sb6.append((int) aVar2.f380350a);
                sb6.append(" audioType: ");
                int i16 = aVar2.f380351b;
                sb6.append(i16);
                sb6.append(" audioId: ");
                String str = aVar2.f380352c;
                sb6.append(str);
                sb6.append(" mStreams: ");
                f fVar = cVar.f332843a;
                sb6.append(((HashMap) fVar.f332864b).size());
                m2.j("MicroMsg.GameRecordAudioLogic", sb6.toString(), null);
                Map map = fVar.f332864b;
                short s16 = aVar2.f380350a;
                HashMap map2 = (HashMap) map;
                b bVar = (b) map2.remove(Short.valueOf(s16));
                if (bVar != null) {
                    bVar.c();
                    return;
                }
                m2.e("MicroMsg.GameRecordAudioLogic", "[hilive] AbstractAudioOutputListener onStop, not found sessionId: " + ((int) s16) + " audioType: " + i16 + " audioId: " + str + " mStreams: " + map2.size(), null);
            }
        };
        ((t0) t0.f344539d).h(runnable, this.f332843a.f332863a);
    }
}
