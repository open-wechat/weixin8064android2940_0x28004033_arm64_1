package h8;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import g8.o;
import j9.p;
import java.util.Collections;

/* loaded from: classes15.dex */
public final class a extends e {

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f259726e = {5512, 11025, 22050, 44100};

    /* renamed from: b, reason: collision with root package name */
    public boolean f259727b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f259728c;

    /* renamed from: d, reason: collision with root package name */
    public int f259729d;

    public boolean a(p pVar) throws d {
        if (this.f259727b) {
            pVar.x(1);
        } else {
            int iM = pVar.m();
            int i16 = (iM >> 4) & 15;
            this.f259729d = i16;
            o oVar = this.f259745a;
            if (i16 == 2) {
                oVar.a(Format.c(null, MimeTypes.AUDIO_MPEG, null, -1, -1, 1, f259726e[(iM >> 2) & 3], null, null, 0, null));
                this.f259728c = true;
            } else if (i16 == 7 || i16 == 8) {
                oVar.a(Format.b(null, i16 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW, null, -1, -1, 1, 8000, (iM & 1) == 1 ? 2 : 3, null, null, 0, null));
                this.f259728c = true;
            } else if (i16 != 10) {
                throw new d("Audio format not supported: " + this.f259729d);
            }
            this.f259727b = true;
        }
        return true;
    }

    public void b(p pVar, long j16) {
        int i16 = this.f259729d;
        o oVar = this.f259745a;
        if (i16 == 2) {
            int i17 = pVar.f278623c - pVar.f278622b;
            oVar.d(pVar, i17);
            this.f259745a.c(j16, 1, i17, 0, null);
            return;
        }
        int iM = pVar.m();
        if (iM != 0 || this.f259728c) {
            if (this.f259729d != 10 || iM == 1) {
                int i18 = pVar.f278623c - pVar.f278622b;
                oVar.d(pVar, i18);
                this.f259745a.c(j16, 1, i18, 0, null);
                return;
            }
            return;
        }
        int i19 = pVar.f278623c - pVar.f278622b;
        byte[] bArr = new byte[i19];
        pVar.b(bArr, 0, i19);
        Pair pairB = j9.e.b(bArr);
        oVar.a(Format.c(null, "audio/mp4a-latm", null, -1, -1, ((Integer) pairB.second).intValue(), ((Integer) pairB.first).intValue(), Collections.singletonList(bArr), null, 0, null));
        this.f259728c = true;
    }
}
