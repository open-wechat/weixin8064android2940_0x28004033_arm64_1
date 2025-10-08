package ke5;

import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import he5.z;

/* loaded from: classes15.dex */
public final class c extends e {

    /* renamed from: b, reason: collision with root package name */
    public final me5.b f288962b;

    /* renamed from: c, reason: collision with root package name */
    public int f288963c;

    public c() {
        super(null);
        this.f288962b = new me5.b();
        this.f288963c = 0;
    }

    @Override // ke5.e
    public void a(int i16, int i17, Object obj, int i18, int i19) {
        n(i16);
        int i26 = this.f288963c + 4;
        this.f288963c = i26;
        if (i19 == 1) {
            int length = ((byte[]) obj).length;
            this.f288963c = i26 + (length >> 1) + (length & 1);
        } else if (i19 == 2) {
            this.f288963c = i26 + (((short[]) obj).length * 1);
        } else if (i19 == 4) {
            this.f288963c = i26 + (((int[]) obj).length * 2);
        } else {
            if (i19 != 8) {
                throw new z("bogus element_width: ".concat(le5.a.b(i19)));
            }
            this.f288963c = i26 + (((long[]) obj).length * 4);
        }
    }

    @Override // ke5.e
    public void b(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29, int i36, int i37) {
        n(i16);
        if (i17 != 36 && i17 != 252) {
            switch (i17) {
                case 110:
                case 111:
                case 112:
                case 113:
                case 114:
                    break;
                default:
                    throw new IllegalStateException("unexpected opcode: ".concat(le5.a.c(i17)));
            }
        }
        this.f288963c += 3;
    }

    @Override // ke5.e
    public void c(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29, int i36) {
        n(i16);
        if (i17 != 36) {
            switch (i17) {
                case 110:
                case 111:
                case 112:
                case 113:
                case 114:
                    break;
                default:
                    throw new IllegalStateException("unexpected opcode: ".concat(le5.a.c(i17)));
            }
        }
        this.f288963c += 3;
    }

    @Override // ke5.e
    public void d(int i16, int i17, int i18, int i19, int i26, int[] iArr) {
        if (i17 != 250) {
            throw new IllegalStateException("unexpected opcode: ".concat(le5.a.c(i17)));
        }
        this.f288963c += 4;
    }

    @Override // ke5.e
    public void e(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        if (i17 != 251) {
            throw new IllegalStateException("unexpected opcode: ".concat(le5.a.c(i17)));
        }
        this.f288963c += 4;
    }

    @Override // ke5.e
    public void f(int i16, int i17, int i18, int i19, int i26, long j16, int i27) {
        n(i16);
        if (i17 != 34) {
            if (i17 != 36 && i17 != 38) {
                if (i17 != 39) {
                    if (i17 != 43 && i17 != 44) {
                        if (i17 != 254 && i17 != 255) {
                            switch (i17) {
                                default:
                                    switch (i17) {
                                        case 15:
                                        case 16:
                                        case 17:
                                        case 18:
                                        case 29:
                                        case 30:
                                            break;
                                        case 19:
                                        case 21:
                                        case 22:
                                        case 25:
                                        case 28:
                                        case 31:
                                            break;
                                        case 20:
                                        case 23:
                                            break;
                                        case 24:
                                            this.f288963c += 5;
                                            return;
                                        case 26:
                                            if (i18 > 65535) {
                                                this.f288963c += 3;
                                                return;
                                            } else {
                                                this.f288963c += 2;
                                                return;
                                            }
                                        case 27:
                                            this.f288963c += 3;
                                            return;
                                        default:
                                            switch (i17) {
                                                default:
                                                    switch (i17) {
                                                        case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                                                        case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
                                                        case 98:
                                                        case 99:
                                                        case 100:
                                                        case 101:
                                                        case 102:
                                                        case 103:
                                                        case 104:
                                                        case 105:
                                                        case 106:
                                                        case 107:
                                                        case 108:
                                                        case 109:
                                                            break;
                                                        case 110:
                                                        case 111:
                                                        case 112:
                                                        case 113:
                                                        case 114:
                                                            break;
                                                        default:
                                                            throw new IllegalStateException("unexpected opcode: ".concat(le5.a.c(i17)));
                                                    }
                                                case 56:
                                                case s1.CTRL_INDEX /* 57 */:
                                                case 58:
                                                case a9.CTRL_INDEX /* 59 */:
                                                case 60:
                                                case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                                                    this.f288963c += 2;
                                            }
                                    }
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                    this.f288963c++;
                                    return;
                            }
                        }
                    }
                }
                this.f288963c++;
                return;
            }
            this.f288963c += 3;
            return;
        }
        this.f288963c += 2;
    }

    @Override // ke5.e
    public void g(int i16, int i17, int i18, int[] iArr) {
        n(i16);
        int i19 = this.f288963c + 4;
        this.f288963c = i19;
        this.f288963c = i19 + (iArr.length * 2);
    }

    @Override // ke5.e
    public void h(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28) {
        n(i16);
        if (i17 != 37 && i17 != 253) {
            switch (i17) {
                case 116:
                case 117:
                case 118:
                case 119:
                case 120:
                    break;
                default:
                    throw new IllegalStateException("unexpected opcode: ".concat(le5.a.c(i17)));
            }
        }
        this.f288963c += 3;
    }

    @Override // ke5.e
    public void i(int i16, int i17, int[] iArr, int[] iArr2) {
        n(i16);
        int i18 = this.f288963c + 2;
        this.f288963c = i18;
        int length = i18 + (iArr.length * 2);
        this.f288963c = length;
        this.f288963c = length + (iArr2.length * 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[FALL_THROUGH] */
    @Override // ke5.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(int r1, int r2, int r3, int r4, int r5, long r6, int r8, int r9, int r10) {
        /*
            r0 = this;
            r0.n(r1)
            r1 = 36
            if (r2 == r1) goto L2b
            switch(r2) {
                case 45: goto L24;
                case 46: goto L24;
                case 47: goto L24;
                case 48: goto L24;
                case 49: goto L24;
                default: goto La;
            }
        La:
            switch(r2) {
                case 68: goto L24;
                case 69: goto L24;
                case 70: goto L24;
                case 71: goto L24;
                case 72: goto L24;
                case 73: goto L24;
                case 74: goto L24;
                case 75: goto L24;
                case 76: goto L24;
                case 77: goto L24;
                case 78: goto L24;
                case 79: goto L24;
                case 80: goto L24;
                case 81: goto L24;
                default: goto Ld;
            }
        Ld:
            switch(r2) {
                case 110: goto L2b;
                case 111: goto L2b;
                case 112: goto L2b;
                case 113: goto L2b;
                case 114: goto L2b;
                default: goto L10;
            }
        L10:
            switch(r2) {
                case 144: goto L24;
                case 145: goto L24;
                case 146: goto L24;
                case 147: goto L24;
                case 148: goto L24;
                case 149: goto L24;
                case 150: goto L24;
                case 151: goto L24;
                case 152: goto L24;
                case 153: goto L24;
                case 154: goto L24;
                case 155: goto L24;
                case 156: goto L24;
                case 157: goto L24;
                case 158: goto L24;
                case 159: goto L24;
                case 160: goto L24;
                case 161: goto L24;
                case 162: goto L24;
                case 163: goto L24;
                case 164: goto L24;
                case 165: goto L24;
                case 166: goto L24;
                case 167: goto L24;
                case 168: goto L24;
                case 169: goto L24;
                case 170: goto L24;
                case 171: goto L24;
                case 172: goto L24;
                case 173: goto L24;
                case 174: goto L24;
                case 175: goto L24;
                default: goto L13;
            }
        L13:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = le5.a.c(r2)
            java.lang.String r3 = "unexpected opcode: "
            java.lang.String r2 = r3.concat(r2)
            r1.<init>(r2)
            throw r1
        L24:
            int r1 = r0.f288963c
            int r1 = r1 + 2
            r0.f288963c = r1
            goto L31
        L2b:
            int r1 = r0.f288963c
            int r1 = r1 + 3
            r0.f288963c = r1
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ke5.c.j(int, int, int, int, int, long, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[FALL_THROUGH] */
    @Override // ke5.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(int r1, int r2, int r3, int r4, int r5, long r6, int r8, int r9) {
        /*
            r0 = this;
            r0.n(r1)
            r1 = 32
            if (r2 == r1) goto L4b
            r1 = 33
            if (r2 == r1) goto L44
            r1 = 35
            if (r2 == r1) goto L4b
            r1 = 36
            if (r2 == r1) goto L3d
            switch(r2) {
                case 1: goto L44;
                case 2: goto L36;
                case 3: goto L3d;
                case 4: goto L44;
                case 5: goto L36;
                case 6: goto L3d;
                case 7: goto L44;
                case 8: goto L36;
                case 9: goto L3d;
                default: goto L16;
            }
        L16:
            switch(r2) {
                case 50: goto L4b;
                case 51: goto L4b;
                case 52: goto L4b;
                case 53: goto L4b;
                case 54: goto L4b;
                case 55: goto L4b;
                default: goto L19;
            }
        L19:
            switch(r2) {
                case 82: goto L4b;
                case 83: goto L4b;
                case 84: goto L4b;
                case 85: goto L4b;
                case 86: goto L4b;
                case 87: goto L4b;
                case 88: goto L4b;
                case 89: goto L4b;
                case 90: goto L4b;
                case 91: goto L4b;
                case 92: goto L4b;
                case 93: goto L4b;
                case 94: goto L4b;
                case 95: goto L4b;
                default: goto L1c;
            }
        L1c:
            switch(r2) {
                case 110: goto L3d;
                case 111: goto L3d;
                case 112: goto L3d;
                case 113: goto L3d;
                case 114: goto L3d;
                default: goto L1f;
            }
        L1f:
            switch(r2) {
                case 123: goto L44;
                case 124: goto L44;
                case 125: goto L44;
                case 126: goto L44;
                case 127: goto L44;
                case 128: goto L44;
                case 129: goto L44;
                case 130: goto L44;
                case 131: goto L44;
                case 132: goto L44;
                case 133: goto L44;
                case 134: goto L44;
                case 135: goto L44;
                case 136: goto L44;
                case 137: goto L44;
                case 138: goto L44;
                case 139: goto L44;
                case 140: goto L44;
                case 141: goto L44;
                case 142: goto L44;
                case 143: goto L44;
                default: goto L22;
            }
        L22:
            switch(r2) {
                case 176: goto L44;
                case 177: goto L44;
                case 178: goto L44;
                case 179: goto L44;
                case 180: goto L44;
                case 181: goto L44;
                case 182: goto L44;
                case 183: goto L44;
                case 184: goto L44;
                case 185: goto L44;
                case 186: goto L44;
                case 187: goto L44;
                case 188: goto L44;
                case 189: goto L44;
                case 190: goto L44;
                case 191: goto L44;
                case 192: goto L44;
                case 193: goto L44;
                case 194: goto L44;
                case 195: goto L44;
                case 196: goto L44;
                case 197: goto L44;
                case 198: goto L44;
                case 199: goto L44;
                case 200: goto L44;
                case 201: goto L44;
                case 202: goto L44;
                case 203: goto L44;
                case 204: goto L44;
                case 205: goto L44;
                case 206: goto L44;
                case 207: goto L44;
                case 208: goto L4b;
                case 209: goto L4b;
                case 210: goto L4b;
                case 211: goto L4b;
                case 212: goto L4b;
                case 213: goto L4b;
                case 214: goto L4b;
                case 215: goto L4b;
                case 216: goto L4b;
                case 217: goto L4b;
                case 218: goto L4b;
                case 219: goto L4b;
                case 220: goto L4b;
                case 221: goto L4b;
                case 222: goto L4b;
                case 223: goto L4b;
                case 224: goto L4b;
                case 225: goto L4b;
                case 226: goto L4b;
                default: goto L25;
            }
        L25:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = le5.a.c(r2)
            java.lang.String r3 = "unexpected opcode: "
            java.lang.String r2 = r3.concat(r2)
            r1.<init>(r2)
            throw r1
        L36:
            int r1 = r0.f288963c
            int r1 = r1 + 2
            r0.f288963c = r1
            goto L51
        L3d:
            int r1 = r0.f288963c
            int r1 = r1 + 3
            r0.f288963c = r1
            goto L51
        L44:
            int r1 = r0.f288963c
            int r1 = r1 + 1
            r0.f288963c = r1
            goto L51
        L4b:
            int r1 = r0.f288963c
            int r1 = r1 + 2
            r0.f288963c = r1
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ke5.c.k(int, int, int, int, int, long, int, int):void");
    }

    @Override // ke5.e
    public void l(int i16, int i17, int i18, int i19, int i26, long j16) {
        n(i16);
        if (i17 == -1 || i17 == 0 || i17 == 14) {
            this.f288963c++;
            return;
        }
        if (i17 != 36) {
            switch (i17) {
                case 40:
                    int i27 = this.f288963c;
                    int i28 = i26 - i27;
                    if (i28 == ((byte) i28)) {
                        this.f288963c = i27 + 1;
                        return;
                    } else if (i28 != ((short) i28)) {
                        this.f288963c = i27 + 3;
                        return;
                    } else {
                        this.f288963c = i27 + 2;
                        return;
                    }
                case 41:
                    int i29 = this.f288963c;
                    int i36 = i26 - i29;
                    if (i36 != ((short) i36)) {
                        this.f288963c = i29 + 3;
                        return;
                    } else {
                        this.f288963c = i29 + 2;
                        return;
                    }
                case 42:
                    this.f288963c += 3;
                    return;
                default:
                    switch (i17) {
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                            break;
                        default:
                            throw new IllegalStateException("unexpected opcode: ".concat(le5.a.c(i17)));
                    }
            }
        }
        this.f288963c += 3;
    }

    public int m(int i16) {
        me5.b bVar = this.f288962b;
        int iE = bVar.e(i16);
        return iE < 0 ? i16 : bVar.f304618e[iE];
    }

    public final void n(int i16) {
        int i17 = this.f288963c;
        if (i16 != i17) {
            this.f288962b.a(i16, i17);
        }
    }
}
