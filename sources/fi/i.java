package fi;

import com.tencent.mapsdk.internal.rv;
import com.tencent.thumbplayer.api.TPOptionalID;
import io.flutter.embedding.android.KeyboardMap;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* loaded from: classes14.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f229426a;

    /* renamed from: b, reason: collision with root package name */
    public int f229427b = 0;

    public i(InputStream inputStream) {
        this.f229426a = inputStream;
    }

    public void a(j jVar) throws IOException {
        InputStream inputStream;
        StringBuilder sb6 = new StringBuilder();
        while (true) {
            inputStream = this.f229426a;
            int i16 = inputStream.read();
            if (i16 == 0) {
                break;
            } else {
                sb6.append((char) i16);
            }
        }
        String string = sb6.toString();
        int iA = hi.a.a(inputStream);
        if (iA <= 0 || iA >= 1073741823) {
            throw new IOException("bad idSize: " + iA);
        }
        long jB = hi.a.b(inputStream);
        this.f229427b = iA;
        jVar.b(string, iA, jB);
        while (true) {
            try {
                int i17 = inputStream.read();
                int iA2 = hi.a.a(inputStream);
                long jA = KeyboardMap.kValueMask & hi.a.a(inputStream);
                if (i17 == 1) {
                    gi.b bVarE = hi.a.e(inputStream, this.f229427b);
                    long j16 = jA - this.f229427b;
                    byte[] bArr = new byte[(int) j16];
                    hi.a.d(inputStream, bArr, 0, j16);
                    jVar.g(bVarE, new String(bArr, Charset.forName(rv.f32703b)), iA2, jA);
                } else if (i17 == 2) {
                    jVar.d(hi.a.a(inputStream), hi.a.e(inputStream, this.f229427b), hi.a.a(inputStream), hi.a.e(inputStream, this.f229427b), iA2, jA);
                } else if (i17 == 4) {
                    jVar.e(hi.a.e(inputStream, this.f229427b), hi.a.e(inputStream, this.f229427b), hi.a.e(inputStream, this.f229427b), hi.a.e(inputStream, this.f229427b), hi.a.a(inputStream), hi.a.a(inputStream), iA2, jA);
                } else if (i17 == 5) {
                    int iA3 = hi.a.a(inputStream);
                    int iA4 = hi.a.a(inputStream);
                    int iA5 = hi.a.a(inputStream);
                    gi.b[] bVarArr = new gi.b[iA5];
                    for (int i18 = 0; i18 < iA5; i18++) {
                        bVarArr[i18] = hi.a.e(inputStream, this.f229427b);
                    }
                    jVar.f(iA3, iA4, bVarArr, iA2, jA);
                } else if (i17 == 12 || i17 == 28) {
                    b(i17, iA2, jA, jVar);
                } else {
                    byte[] bArr2 = new byte[(int) jA];
                    hi.a.d(inputStream, bArr2, 0, jA);
                    jVar.h(i17, iA2, jA, bArr2);
                }
            } catch (EOFException unused) {
                jVar.a();
                return;
            }
        }
    }

    public final void b(int i16, int i17, long j16, j jVar) throws IOException {
        long j17;
        int iC;
        long j18;
        long j19;
        int i18;
        int i19;
        int i26;
        long j26;
        int iC2;
        long j27 = j16;
        h hVarC = jVar.c(i16, i17, j27);
        InputStream inputStream = this.f229426a;
        if (hVarC == null) {
            hi.a.g(inputStream, j27);
            return;
        }
        while (j27 > 0) {
            int i27 = inputStream.read();
            long j28 = j27 - 1;
            if (i27 == 144) {
                j17 = j28;
                hVarC.b(i27, hi.a.e(inputStream, this.f229427b));
                iC = this.f229427b;
            } else if (i27 != 195) {
                if (i27 == 254) {
                    j17 = j28;
                    hVarC.d(hi.a.a(inputStream), hi.a.e(inputStream, this.f229427b));
                    i18 = this.f229427b;
                } else if (i27 != 255) {
                    switch (i27) {
                        case 1:
                            j17 = j28;
                            hVarC.b(i27, hi.a.e(inputStream, this.f229427b));
                            hi.a.g(inputStream, this.f229427b);
                            iC = this.f229427b << 1;
                            break;
                        case 2:
                            j17 = j28;
                            hVarC.g(hi.a.e(inputStream, this.f229427b), hi.a.a(inputStream), hi.a.a(inputStream));
                            i19 = this.f229427b;
                            i18 = i19 + 4;
                            break;
                        case 3:
                            j17 = j28;
                            hVarC.f(hi.a.e(inputStream, this.f229427b), hi.a.a(inputStream), hi.a.a(inputStream));
                            i19 = this.f229427b;
                            i18 = i19 + 4;
                            break;
                        case 4:
                            j17 = j28;
                            hVarC.i(hi.a.e(inputStream, this.f229427b), hi.a.a(inputStream));
                            i18 = this.f229427b;
                            break;
                        case 5:
                            j17 = j28;
                            hVarC.b(i27, hi.a.e(inputStream, this.f229427b));
                            iC = this.f229427b;
                            break;
                        case 6:
                            j17 = j28;
                            hVarC.l(hi.a.e(inputStream, this.f229427b), hi.a.a(inputStream));
                            i18 = this.f229427b;
                            break;
                        case 7:
                            j17 = j28;
                            hVarC.b(i27, hi.a.e(inputStream, this.f229427b));
                            iC = this.f229427b;
                            break;
                        case 8:
                            j17 = j28;
                            hVarC.m(hi.a.e(inputStream, this.f229427b), hi.a.a(inputStream), hi.a.a(inputStream));
                            i19 = this.f229427b;
                            i18 = i19 + 4;
                            break;
                        default:
                            switch (i27) {
                                case 32:
                                    gi.b bVarE = hi.a.e(inputStream, this.f229427b);
                                    int iA = hi.a.a(inputStream);
                                    gi.b bVarE2 = hi.a.e(inputStream, this.f229427b);
                                    gi.b bVarE3 = hi.a.e(inputStream, this.f229427b);
                                    hi.a.g(inputStream, this.f229427b << 2);
                                    int iA2 = hi.a.a(inputStream);
                                    int i28 = (this.f229427b * 7) + 4 + 4;
                                    short sC = hi.a.c(inputStream);
                                    int i29 = i28 + 2;
                                    int i36 = 0;
                                    while (i36 < sC) {
                                        hi.a.g(inputStream, 2L);
                                        int i37 = inputStream.read();
                                        gi.c cVarA = gi.c.a(i37);
                                        if (cVarA == null) {
                                            throw new IllegalStateException("failure to skip type, cannot find type def of typeid: " + i37);
                                        }
                                        int i38 = this.f229427b;
                                        int i39 = cVarA.f247235e;
                                        gi.b bVar = bVarE;
                                        if (i39 != 0) {
                                            i38 = i39;
                                        }
                                        hi.a.g(inputStream, i38);
                                        i29 += i38 + 1 + 2;
                                        i36++;
                                        bVarE = bVar;
                                    }
                                    gi.b bVar2 = bVarE;
                                    int iC3 = hi.a.c(inputStream);
                                    gi.a[] aVarArr = new gi.a[iC3];
                                    int i46 = i29 + 2;
                                    int i47 = 0;
                                    while (i47 < iC3) {
                                        gi.b bVarE4 = hi.a.e(inputStream, this.f229427b);
                                        int i48 = inputStream.read();
                                        gi.c cVarA2 = gi.c.a(i48);
                                        if (cVarA2 == null) {
                                            throw new IllegalStateException("accept class failed, lost type def of typeId: " + i48);
                                        }
                                        int i49 = iC3;
                                        long j29 = j28;
                                        aVarArr[i47] = new gi.a(i48, bVarE4, hi.a.f(inputStream, cVarA2, this.f229427b));
                                        int i56 = this.f229427b;
                                        int i57 = i56 + 1;
                                        int i58 = cVarA2.f247235e;
                                        if (i58 != 0) {
                                            i56 = i58;
                                        }
                                        i46 += i57 + i56;
                                        i47++;
                                        iC3 = i49;
                                        j28 = j29;
                                    }
                                    long j36 = j28;
                                    int iC4 = hi.a.c(inputStream);
                                    gi.a[] aVarArr2 = new gi.a[iC4];
                                    int i59 = i46 + 2;
                                    for (int i66 = 0; i66 < iC4; i66++) {
                                        aVarArr2[i66] = new gi.a(inputStream.read(), hi.a.e(inputStream, this.f229427b), null);
                                        i59 += this.f229427b + 1;
                                    }
                                    hVarC.c(bVar2, iA, bVarE2, bVarE3, iA2, aVarArr, aVarArr2);
                                    j18 = i59;
                                    j17 = j36;
                                    j19 = j17 - j18;
                                    j27 = j19;
                                case 33:
                                    gi.b bVarE5 = hi.a.e(inputStream, this.f229427b);
                                    int iA3 = hi.a.a(inputStream);
                                    gi.b bVarE6 = hi.a.e(inputStream, this.f229427b);
                                    int iA4 = hi.a.a(inputStream);
                                    byte[] bArr = new byte[iA4];
                                    hi.a.d(inputStream, bArr, 0, iA4);
                                    hVarC.e(bVarE5, iA3, bVarE6, bArr);
                                    int i67 = this.f229427b;
                                    i26 = i67 + 4 + i67 + 4 + iA4;
                                    j26 = i26;
                                    j19 = j28 - j26;
                                    j27 = j19;
                                case 34:
                                    gi.b bVarE7 = hi.a.e(inputStream, this.f229427b);
                                    int iA5 = hi.a.a(inputStream);
                                    int iA6 = hi.a.a(inputStream);
                                    gi.b bVarE8 = hi.a.e(inputStream, this.f229427b);
                                    int i68 = this.f229427b * iA6;
                                    byte[] bArr2 = new byte[i68];
                                    hi.a.d(inputStream, bArr2, 0, i68);
                                    hVarC.j(bVarE7, iA5, iA6, bVarE8, bArr2);
                                    int i69 = this.f229427b;
                                    i26 = i69 + 4 + 4 + i69 + i68;
                                    j26 = i26;
                                    j19 = j28 - j26;
                                    j27 = j19;
                                case 35:
                                    iC2 = c(i27, hVarC);
                                    j26 = iC2;
                                    j19 = j28 - j26;
                                    j27 = j19;
                                default:
                                    switch (i27) {
                                        case 137:
                                            hVarC.b(i27, hi.a.e(inputStream, this.f229427b));
                                            iC2 = this.f229427b;
                                            break;
                                        case 138:
                                            hVarC.b(i27, hi.a.e(inputStream, this.f229427b));
                                            iC2 = this.f229427b;
                                            break;
                                        case 139:
                                            hVarC.b(i27, hi.a.e(inputStream, this.f229427b));
                                            iC2 = this.f229427b;
                                            break;
                                        case 140:
                                            hVarC.b(i27, hi.a.e(inputStream, this.f229427b));
                                            iC2 = this.f229427b;
                                            break;
                                        case 141:
                                            hVarC.b(i27, hi.a.e(inputStream, this.f229427b));
                                            iC2 = this.f229427b;
                                            break;
                                        case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                                            hVarC.h(hi.a.e(inputStream, this.f229427b), hi.a.a(inputStream), hi.a.a(inputStream));
                                            iC2 = this.f229427b + 4 + 4;
                                            break;
                                        default:
                                            throw new IllegalArgumentException("acceptHeapDumpRecord loop with unknown tag " + i27 + " with " + inputStream.available() + " bytes possibly remaining");
                                    }
                                    j26 = iC2;
                                    j19 = j28 - j26;
                                    j27 = j19;
                            }
                    }
                } else {
                    j17 = j28;
                    hVarC.b(i27, hi.a.e(inputStream, this.f229427b));
                    iC = this.f229427b;
                }
                iC = i18 + 4;
            } else {
                j17 = j28;
                iC = c(i27, hVarC);
            }
            j18 = iC;
            j19 = j17 - j18;
            j27 = j19;
        }
        hVarC.a();
    }

    public final int c(int i16, h hVar) throws IOException {
        int i17 = this.f229427b;
        InputStream inputStream = this.f229426a;
        gi.b bVarE = hi.a.e(inputStream, i17);
        int iA = hi.a.a(inputStream);
        int iA2 = hi.a.a(inputStream);
        int i18 = inputStream.read();
        gi.c cVarA = gi.c.a(i18);
        if (cVarA == null) {
            throw new IllegalStateException("accept primitive array failed, lost type def of typeId: " + i18);
        }
        int i19 = this.f229427b;
        int i26 = cVarA.f247235e;
        if (i26 != 0) {
            i19 = i26;
        }
        int i27 = iA2 * i19;
        byte[] bArr = new byte[i27];
        hi.a.d(inputStream, bArr, 0, i27);
        hVar.k(i16, bVarE, iA, iA2, i18, bArr);
        return this.f229427b + 4 + 4 + 1 + i27;
    }
}
