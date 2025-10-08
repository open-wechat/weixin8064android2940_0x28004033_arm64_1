package l8;

import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class e extends n {

    /* renamed from: n, reason: collision with root package name */
    public j9.h f296495n;

    /* renamed from: o, reason: collision with root package name */
    public d f296496o;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // l8.n
    public long b(j9.p pVar) {
        int i16;
        int i17;
        int i18;
        byte[] bArr = pVar.f278621a;
        int i19 = -1;
        if (!(bArr[0] == -1)) {
            return -1L;
        }
        int i26 = (bArr[2] & 255) >> 4;
        switch (i26) {
            case 1:
                i19 = 192;
                return i19;
            case 2:
            case 3:
            case 4:
            case 5:
                i16 = i26 - 2;
                i17 = 576;
                i19 = i17 << i16;
                return i19;
            case 6:
            case 7:
                pVar.x(4);
                long j16 = pVar.f278621a[pVar.f278622b];
                int i27 = 7;
                while (true) {
                    if (i27 >= 0) {
                        if (((1 << i27) & j16) != 0) {
                            i27--;
                        } else if (i27 < 6) {
                            j16 &= r8 - 1;
                            i18 = 7 - i27;
                        } else if (i27 == 7) {
                            i18 = 1;
                        }
                    }
                }
                i18 = 0;
                if (i18 == 0) {
                    throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j16);
                }
                for (int i28 = 1; i28 < i18; i28++) {
                    if ((pVar.f278621a[pVar.f278622b + i28] & 192) != 128) {
                        throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j16);
                    }
                    j16 = (j16 << 6) | (r8 & 63);
                }
                pVar.f278622b += i18;
                int iM = i26 == 6 ? pVar.m() : pVar.r();
                pVar.w(0);
                i19 = iM + 1;
                return i19;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i16 = i26 - 8;
                i17 = 256;
                i19 = i17 << i16;
                return i19;
            default:
                return i19;
        }
    }

    @Override // l8.n
    public boolean c(j9.p pVar, long j16, l lVar) {
        byte[] bArr = pVar.f278621a;
        if (this.f296495n == null) {
            this.f296495n = new j9.h(bArr, 17);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 9, pVar.f278623c);
            bArrCopyOfRange[4] = -128;
            List listSingletonList = Collections.singletonList(bArrCopyOfRange);
            j9.h hVar = this.f296495n;
            int i16 = hVar.f278596c;
            int i17 = hVar.f278594a;
            lVar.f296516a = Format.c(null, MimeTypes.AUDIO_FLAC, null, -1, i16 * i17, hVar.f278595b, i17, listSingletonList, null, 0, null);
        } else {
            byte b16 = bArr[0];
            if ((b16 & 127) == 3) {
                d dVar = new d(this);
                this.f296496o = dVar;
                pVar.x(1);
                int iO = pVar.o() / 18;
                dVar.f296490a = new long[iO];
                dVar.f296491b = new long[iO];
                for (int i18 = 0; i18 < iO; i18++) {
                    dVar.f296490a[i18] = pVar.h();
                    dVar.f296491b[i18] = pVar.h();
                    pVar.x(2);
                }
            } else if (b16 == -1) {
                d dVar2 = this.f296496o;
                if (dVar2 != null) {
                    dVar2.f296492c = j16;
                    lVar.f296517b = dVar2;
                }
                return false;
            }
        }
        return true;
    }

    @Override // l8.n
    public void d(boolean z16) {
        super.d(z16);
        if (z16) {
            this.f296495n = null;
            this.f296496o = null;
        }
    }
}
