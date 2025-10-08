package dw0;

import com.tencent.mm.autogen.events.SceneVoiceRcdDataEvent;
import dl.dt;
import java.util.Arrays;

/* loaded from: classes13.dex */
public class l0 implements wk.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f216675a;

    public l0(m0 m0Var) {
        this.f216675a = m0Var;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        m0 m0Var = this.f216675a;
        bl.g gVar = m0Var.f216682e;
        if (gVar != null) {
            gVar.a(new wk.h0(bArr, i16), 0);
        }
        m0Var.getClass();
        for (int i17 = 0; i17 < i16 / 2; i17++) {
            int i18 = i17 * 2;
            short s16 = (short) ((bArr[i18 + 1] << 8) | (bArr[i18] & 255));
            if (s16 > m0Var.f216679b) {
                m0Var.f216679b = s16;
            }
        }
        int length = bArr.length;
        SceneVoiceRcdDataEvent sceneVoiceRcdDataEvent = new SceneVoiceRcdDataEvent();
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        dt dtVar = sceneVoiceRcdDataEvent.f52086g;
        dtVar.f212655a = bArrCopyOf;
        dtVar.f212656b = i16;
        sceneVoiceRcdDataEvent.e();
    }
}
