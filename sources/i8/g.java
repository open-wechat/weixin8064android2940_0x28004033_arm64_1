package i8;

import c8.x;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import g8.n;
import j9.p;
import java.util.Arrays;
import x61.z0;

/* loaded from: classes15.dex */
public final class g implements e {

    /* renamed from: a */
    public final /* synthetic */ i f268149a;

    public g(i iVar, f fVar) {
        this.f268149a = iVar;
    }

    public void a(int i16, int i17, g8.f fVar) {
        int i18;
        char c16;
        long j16;
        int i19;
        int i26;
        int i27;
        i iVar = this.f268149a;
        iVar.getClass();
        int i28 = 0;
        int i29 = 1;
        if (i16 != 161 && i16 != 163) {
            if (i16 == 16981) {
                h hVar = iVar.f268203t;
                byte[] bArr = new byte[i17];
                hVar.f268156f = bArr;
                ((g8.b) fVar).e(bArr, 0, i17, false);
                return;
            }
            if (i16 == 18402) {
                byte[] bArr2 = new byte[i17];
                ((g8.b) fVar).e(bArr2, 0, i17, false);
                iVar.f268203t.f268157g = new n(1, bArr2, 0, 0);
                return;
            }
            if (i16 == 21419) {
                p pVar = iVar.f268192i;
                Arrays.fill(pVar.f278621a, (byte) 0);
                ((g8.b) fVar).e(pVar.f278621a, 4 - i17, i17, false);
                pVar.w(0);
                iVar.f268205v = (int) pVar.n();
                return;
            }
            if (i16 == 25506) {
                h hVar2 = iVar.f268203t;
                byte[] bArr3 = new byte[i17];
                hVar2.f268158h = bArr3;
                ((g8.b) fVar).e(bArr3, 0, i17, false);
                return;
            }
            if (i16 != 30322) {
                throw new x("Unexpected id: " + i16);
            }
            h hVar3 = iVar.f268203t;
            byte[] bArr4 = new byte[i17];
            hVar3.f268165o = bArr4;
            ((g8.b) fVar).e(bArr4, 0, i17, false);
            return;
        }
        int i36 = iVar.E;
        p pVar2 = iVar.f268190g;
        if (i36 == 0) {
            k kVar = iVar.f268185b;
            iVar.K = (int) kVar.b(fVar, false, true, 8);
            iVar.L = kVar.f268215c;
            iVar.G = -9223372036854775807L;
            iVar.E = 1;
            pVar2.s();
        }
        h hVar4 = (h) iVar.f268186c.get(iVar.K);
        if (hVar4 == null) {
            ((g8.b) fVar).f(i17 - iVar.L);
            iVar.E = 0;
            return;
        }
        if (iVar.E == 1) {
            iVar.f(fVar, 3);
            int i37 = (pVar2.f278621a[2] & 6) >> 1;
            if (i37 == 0) {
                iVar.I = 1;
                int[] iArr = iVar.f268183J;
                if (iArr == null) {
                    iArr = new int[1];
                } else if (iArr.length < 1) {
                    iArr = new int[Math.max(iArr.length * 2, 1)];
                }
                iVar.f268183J = iArr;
                iArr[0] = (i17 - iVar.L) - 3;
            } else {
                if (i16 != 163) {
                    throw new x("Lacing only supported in SimpleBlocks.");
                }
                int i38 = 4;
                iVar.f(fVar, 4);
                int i39 = (pVar2.f278621a[3] & 255) + 1;
                iVar.I = i39;
                int[] iArr2 = iVar.f268183J;
                if (iArr2 == null) {
                    iArr2 = new int[i39];
                } else if (iArr2.length < i39) {
                    iArr2 = new int[Math.max(iArr2.length * 2, i39)];
                }
                iVar.f268183J = iArr2;
                if (i37 == 2) {
                    int i46 = (i17 - iVar.L) - 4;
                    int i47 = iVar.I;
                    Arrays.fill(iArr2, 0, i47, i46 / i47);
                } else {
                    if (i37 != 1) {
                        if (i37 != 3) {
                            throw new x("Unexpected lacing value: " + i37);
                        }
                        int i48 = 0;
                        int i49 = 0;
                        while (true) {
                            int i56 = iVar.I;
                            if (i48 >= i56 - 1) {
                                c16 = 1;
                                iVar.f268183J[i56 - 1] = ((i17 - iVar.L) - i38) - i49;
                                break;
                            }
                            iVar.f268183J[i48] = i28;
                            i38++;
                            iVar.f(fVar, i38);
                            int i57 = i38 - 1;
                            if (pVar2.f278621a[i57] == 0) {
                                throw new x("No valid varint length mask found");
                            }
                            int i58 = i28;
                            while (true) {
                                if (i58 >= 8) {
                                    j16 = 0;
                                    break;
                                }
                                int i59 = i29 << (7 - i58);
                                if ((pVar2.f278621a[i57] & i59) != 0) {
                                    i38 += i58;
                                    iVar.f(fVar, i38);
                                    int i66 = i57 + 1;
                                    j16 = pVar2.f278621a[i57] & 255 & (~i59);
                                    for (int i67 = i66; i67 < i38; i67++) {
                                        j16 = (j16 << 8) | (pVar2.f278621a[i67] & 255);
                                    }
                                    if (i48 > 0) {
                                        j16 -= (1 << ((i58 * 7) + 6)) - 1;
                                    }
                                } else {
                                    i58++;
                                    i29 = 1;
                                }
                            }
                            if (j16 < -2147483648L || j16 > 2147483647L) {
                                break;
                            }
                            int i68 = (int) j16;
                            int[] iArr3 = iVar.f268183J;
                            if (i48 != 0) {
                                i68 += iArr3[i48 - 1];
                            }
                            iArr3[i48] = i68;
                            i49 += i68;
                            i48++;
                            i28 = 0;
                            i29 = 1;
                        }
                        throw new x("EBML lacing sample size out of range.");
                    }
                    int i69 = 0;
                    int i76 = 0;
                    while (true) {
                        i19 = iVar.I;
                        if (i69 >= i19 - 1) {
                            break;
                        }
                        iVar.f268183J[i69] = 0;
                        do {
                            i38++;
                            iVar.f(fVar, i38);
                            i26 = pVar2.f278621a[i38 - 1] & 255;
                            int[] iArr4 = iVar.f268183J;
                            i27 = iArr4[i69] + i26;
                            iArr4[i69] = i27;
                        } while (i26 == 255);
                        i76 += i27;
                        i69++;
                    }
                    iVar.f268183J[i19 - 1] = ((i17 - iVar.L) - i38) - i76;
                }
            }
            c16 = 1;
            byte[] bArr5 = pVar2.f278621a;
            iVar.F = iVar.A + iVar.h((bArr5[c16] & 255) | (bArr5[0] << 8));
            byte b16 = pVar2.f278621a[2];
            iVar.M = ((hVar4.f268153c == 2 || (i16 == 163 && (b16 & 128) == 128)) ? 1 : 0) | ((b16 & 8) == 8 ? Integer.MIN_VALUE : 0);
            iVar.E = 2;
            iVar.H = 0;
            i18 = 163;
        } else {
            i18 = 163;
        }
        if (i16 != i18) {
            iVar.i(fVar, hVar4, iVar.f268183J[0]);
            return;
        }
        while (true) {
            int i77 = iVar.H;
            if (i77 >= iVar.I) {
                iVar.E = 0;
                return;
            } else {
                iVar.i(fVar, hVar4, iVar.f268183J[i77]);
                iVar.b(hVar4, iVar.F + ((iVar.H * hVar4.f268154d) / 1000));
                iVar.H++;
            }
        }
    }

    public void b(int i16, double d16) {
        i iVar = this.f268149a;
        if (i16 == 181) {
            iVar.f268203t.I = (int) d16;
        }
        if (i16 == 17545) {
            iVar.f268201r = (long) d16;
            return;
        }
        switch (i16) {
            case 21969:
                iVar.f268203t.f268173w = (float) d16;
                break;
            case 21970:
                iVar.f268203t.f268174x = (float) d16;
                break;
            case 21971:
                iVar.f268203t.f268175y = (float) d16;
                break;
            case 21972:
                iVar.f268203t.f268176z = (float) d16;
                break;
            case 21973:
                iVar.f268203t.A = (float) d16;
                break;
            case 21974:
                iVar.f268203t.B = (float) d16;
                break;
            case 21975:
                iVar.f268203t.C = (float) d16;
                break;
            case 21976:
                iVar.f268203t.D = (float) d16;
                break;
            case 21977:
                iVar.f268203t.E = (float) d16;
                break;
            case 21978:
                iVar.f268203t.F = (float) d16;
                break;
            default:
                iVar.getClass();
                break;
        }
    }

    public void c(int i16, long j16) {
        i iVar = this.f268149a;
        iVar.getClass();
        if (i16 == 20529) {
            if (j16 == 0) {
                return;
            }
            throw new x("ContentEncodingOrder " + j16 + " not supported");
        }
        if (i16 == 20530) {
            if (j16 == 1) {
                return;
            }
            throw new x("ContentEncodingScope " + j16 + " not supported");
        }
        switch (i16) {
            case 131:
                iVar.f268203t.f268153c = (int) j16;
                return;
            case 136:
                iVar.f268203t.L = j16 == 1;
                return;
            case 155:
                iVar.G = iVar.h(j16);
                return;
            case e0.CTRL_INDEX /* 159 */:
                iVar.f268203t.G = (int) j16;
                return;
            case 176:
                iVar.f268203t.f268160j = (int) j16;
                return;
            case 179:
                j9.i iVar2 = iVar.B;
                long jH = iVar.h(j16);
                int i17 = iVar2.f278598a;
                long[] jArr = iVar2.f278599b;
                if (i17 == jArr.length) {
                    iVar2.f278599b = Arrays.copyOf(jArr, i17 * 2);
                }
                long[] jArr2 = iVar2.f278599b;
                int i18 = iVar2.f278598a;
                iVar2.f278598a = i18 + 1;
                jArr2[i18] = jH;
                return;
            case 186:
                iVar.f268203t.f268161k = (int) j16;
                return;
            case 215:
                iVar.f268203t.f268152b = (int) j16;
                return;
            case z0.CTRL_INDEX /* 231 */:
                iVar.A = iVar.h(j16);
                return;
            case 241:
                if (iVar.D) {
                    return;
                }
                j9.i iVar3 = iVar.C;
                int i19 = iVar3.f278598a;
                long[] jArr3 = iVar3.f278599b;
                if (i19 == jArr3.length) {
                    iVar3.f278599b = Arrays.copyOf(jArr3, i19 * 2);
                }
                long[] jArr4 = iVar3.f278599b;
                int i26 = iVar3.f278598a;
                iVar3.f278598a = i26 + 1;
                jArr4[i26] = j16;
                iVar.D = true;
                return;
            case 251:
                iVar.X = true;
                return;
            case 16980:
                if (j16 == 3) {
                    return;
                }
                throw new x("ContentCompAlgo " + j16 + " not supported");
            case 17029:
                if (j16 < 1 || j16 > 2) {
                    throw new x("DocTypeReadVersion " + j16 + " not supported");
                }
                return;
            case 17143:
                if (j16 == 1) {
                    return;
                }
                throw new x("EBMLReadVersion " + j16 + " not supported");
            case 18401:
                if (j16 == 5) {
                    return;
                }
                throw new x("ContentEncAlgo " + j16 + " not supported");
            case 18408:
                if (j16 == 1) {
                    return;
                }
                throw new x("AESSettingsCipherMode " + j16 + " not supported");
            case 21420:
                iVar.f268206w = j16 + iVar.f268199p;
                return;
            case 21432:
                int i27 = (int) j16;
                if (i27 == 0) {
                    iVar.f268203t.f268166p = 0;
                    return;
                }
                if (i27 == 1) {
                    iVar.f268203t.f268166p = 2;
                    return;
                } else if (i27 == 3) {
                    iVar.f268203t.f268166p = 1;
                    return;
                } else {
                    if (i27 != 15) {
                        return;
                    }
                    iVar.f268203t.f268166p = 3;
                    return;
                }
            case 21680:
                iVar.f268203t.f268162l = (int) j16;
                return;
            case 21682:
                iVar.f268203t.f268164n = (int) j16;
                return;
            case 21690:
                iVar.f268203t.f268163m = (int) j16;
                return;
            case 21930:
                iVar.f268203t.M = j16 == 1;
                return;
            case 22186:
                iVar.f268203t.f268150J = j16;
                return;
            case 22203:
                iVar.f268203t.K = j16;
                return;
            case 25188:
                iVar.f268203t.H = (int) j16;
                return;
            case 2352003:
                iVar.f268203t.f268154d = (int) j16;
                return;
            case 2807729:
                iVar.f268200q = j16;
                return;
            default:
                switch (i16) {
                    case 21945:
                        int i28 = (int) j16;
                        if (i28 == 1) {
                            iVar.f268203t.f268170t = 2;
                            return;
                        } else {
                            if (i28 != 2) {
                                return;
                            }
                            iVar.f268203t.f268170t = 1;
                            return;
                        }
                    case 21946:
                        int i29 = (int) j16;
                        if (i29 != 1) {
                            if (i29 == 16) {
                                iVar.f268203t.f268169s = 6;
                                return;
                            } else if (i29 == 18) {
                                iVar.f268203t.f268169s = 7;
                                return;
                            } else if (i29 != 6 && i29 != 7) {
                                return;
                            }
                        }
                        iVar.f268203t.f268169s = 3;
                        return;
                    case 21947:
                        h hVar = iVar.f268203t;
                        hVar.f268167q = true;
                        int i36 = (int) j16;
                        if (i36 == 1) {
                            hVar.f268168r = 1;
                            return;
                        }
                        if (i36 == 9) {
                            hVar.f268168r = 6;
                            return;
                        } else {
                            if (i36 == 4 || i36 == 5 || i36 == 6 || i36 == 7) {
                                hVar.f268168r = 2;
                                return;
                            }
                            return;
                        }
                    case 21948:
                        iVar.f268203t.f268171u = (int) j16;
                        return;
                    case 21949:
                        iVar.f268203t.f268172v = (int) j16;
                        return;
                    default:
                        return;
                }
        }
    }

    public void d(int i16, String str) {
        i iVar = this.f268149a;
        iVar.getClass();
        if (i16 == 134) {
            iVar.f268203t.f268151a = str;
            return;
        }
        if (i16 != 17026) {
            if (i16 != 2274716) {
                return;
            }
            iVar.f268203t.N = str;
        } else {
            if ("webm".equals(str) || "matroska".equals(str)) {
                return;
            }
            throw new x("DocType " + str + " not supported");
        }
    }
}
