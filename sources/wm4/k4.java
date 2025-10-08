package wm4;

import android.opengl.GLES20;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.autogen.mmdata.rpt.WeVisionBaseDataStruct;
import com.tencent.mm.autogen.mmdata.rpt.WevisionSwitchResStruct;
import com.tencent.mm.plugin.xlabeffect.XEffectConfig;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.xeffect.IWeEffectCallback;
import com.tencent.mm.xeffect.IWeJsonMessageCallback;
import com.tencent.mm.xeffect.WeEffectCallbackMgr;
import com.tencent.mm.xeffect.WeEffectRender;
import com.tencent.mm.xeffect.WeVisReportWrapper;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes13.dex */
public final class k4 implements lc0.y, lc0.z {
    public static final y3 R;
    public static final String[] S;
    public static final String[] T;
    public final int[] A;
    public final long[] B;
    public final int[] C;
    public lc0.w D;
    public boolean E;
    public final WeVisionBaseDataStruct F;
    public final o4 G;
    public boolean H;
    public final LinkedList I;

    /* renamed from: J */
    public final Map f393815J;
    public final Map K;
    public final Map L;
    public int M;
    public int N;
    public int O;
    public int P;
    public rm0.c Q;

    /* renamed from: a */
    public final int f393816a;

    /* renamed from: b */
    public final boolean f393817b;

    /* renamed from: c */
    public final lc0.u f393818c;

    /* renamed from: d */
    public final Map f393819d;

    /* renamed from: e */
    public final boolean f393820e;

    /* renamed from: f */
    public long f393821f;

    /* renamed from: g */
    public int f393822g;

    /* renamed from: h */
    public int f393823h;

    /* renamed from: i */
    public int f393824i;

    /* renamed from: j */
    public long f393825j;

    /* renamed from: k */
    public long f393826k;

    /* renamed from: l */
    public long f393827l;

    /* renamed from: m */
    public final ArrayList f393828m;

    /* renamed from: n */
    public long f393829n;

    /* renamed from: o */
    public int f393830o;

    /* renamed from: p */
    public long f393831p;

    /* renamed from: q */
    public final int[] f393832q;

    /* renamed from: r */
    public final rm0.a f393833r;

    /* renamed from: s */
    public int f393834s;

    /* renamed from: t */
    public final lm0.a f393835t;

    /* renamed from: u */
    public int f393836u;

    /* renamed from: v */
    public int f393837v;

    /* renamed from: w */
    public boolean f393838w;

    /* renamed from: x */
    public int f393839x;

    /* renamed from: y */
    public long f393840y;

    /* renamed from: z */
    public final long[] f393841z;

    static {
        y3 y3Var = new y3(null);
        R = y3Var;
        S = new String[]{"/Slimer/natureslim", "/smallhead/smallhead", "/shouquangu/shouquangu", "/shouxiagu/shouxiagu", "/shoubiyi/shoubiyi", "/chin/chin", "/chin/chin1", "/hairline/hairline", "/hairline/hairline1", "/bigeye/bigeye", "/Slimer/boyslim", "/Slimer/girlslim", "/zhailian/zhailian1"};
        T = new String[]{"/contour"};
        boolean z16 = d5.f393737a;
        boolean z17 = qa5.k.f334117a;
        qa5.k.f334118b = b5.f393710d;
        y3Var.b();
        WeVisReportWrapper.INSTANCE.setImpl(new x3());
    }

    public k4(int i16) {
        this(i16, false, false, false, false, false, null, null, false, x41.g.CTRL_INDEX, null);
    }

    public static int z(k4 k4Var, lm0.c cVar, lm0.c cVar2, long j16, int i16, boolean z16, boolean z17, int i17, Object obj) {
        long j17 = (i17 & 4) != 0 ? 0L : j16;
        int i18 = (i17 & 8) != 0 ? 0 : i16;
        boolean z18 = (i17 & 16) != 0 ? false : z16;
        boolean z19 = (i17 & 32) != 0 ? true : z17;
        k4Var.getClass();
        if (cVar == null || cVar2 == null) {
            return -1;
        }
        return lc0.y.c(k4Var, cVar.f298746e, cVar2.f298746e, j17, i18, z18, z19, false, 64, null);
    }

    public void A(long j16, IWeEffectCallback iWeEffectCallback) {
        long j17 = this.f393821f;
        if (j17 == 0) {
            return;
        }
        WeEffectRender.a(j17, j16, iWeEffectCallback);
    }

    public void B(int i16, int i17, int i18, int i19, int i26) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "setBeautyConfig: skinSmooth " + i16 + ", eyeMorph " + i17 + ", faceMorph " + i18 + ", skinBright " + i19 + ", eyeBright " + i26, null);
        if (i16 < 0) {
            p4 p4Var = p4.f393894a;
            i16 = p4.f393895b;
        }
        int[] iArr = this.f393832q;
        iArr[0] = i16;
        if (i17 < 0) {
            p4 p4Var2 = p4.f393894a;
            i17 = p4.f393896c;
        }
        iArr[1] = i17;
        if (i18 < 0) {
            p4 p4Var3 = p4.f393894a;
            i18 = p4.f393897d;
        }
        iArr[2] = i18;
        if (i19 < 0) {
            p4 p4Var4 = p4.f393894a;
            i19 = p4.f393898e;
        }
        iArr[3] = i19;
        if (i26 < 0) {
            p4 p4Var5 = p4.f393894a;
            i26 = p4.f393899f;
        }
        iArr[4] = i26;
    }

    public void C(boolean z16, int i16) {
        if (!z16) {
            h(null, 1.0f);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        a3 a3Var = a3.f393682a;
        sb6.append(a3.f393684c);
        sb6.append("/LutFilters/DefaultLut");
        h(sb6.toString(), i16 / 100.0f);
    }

    public void D(boolean z16) {
        if (!z16) {
            E(0, 0);
            E(1, 0);
            E(2, 0);
            E(3, 0);
            E(4, 0);
            return;
        }
        int[] iArr = this.f393832q;
        E(0, iArr[0]);
        E(1, iArr[1]);
        E(2, iArr[2]);
        E(3, iArr[3]);
        E(4, iArr[4]);
        p4 p4Var = p4.f393894a;
        p4.f393902i = new a4(this);
    }

    public void E(int i16, int i17) {
        if (this.f393821f == 0) {
            return;
        }
        if (i16 != 5) {
            if (i16 != 8) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "setEffectLevel: " + i16 + ", " + i17, null);
                WeEffectRender.nSetEffectLevel(this.f393821f, i16, ((float) i17) / 100.0f, this.f393818c.f297420d);
            } else {
                M(lc0.x.f297425d, i17);
            }
        } else if (this.f393830o != i17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "setRosy: " + i17, null);
            long j16 = this.f393829n;
            if (j16 > 0 && i17 <= 0) {
                WeEffectRender.nRemoveFilter(this.f393821f, j16);
                this.f393829n = 0L;
            }
            if (this.f393829n <= 0 && i17 > 0) {
                StringBuilder sb6 = new StringBuilder();
                a3 a3Var = a3.f393682a;
                sb6.append(a3.f393684c);
                sb6.append("/LutFilters/WechatRosy/");
                this.f393829n = WeEffectRender.nCreateFilterWithConfig(this.f393821f, sb6.toString());
            }
            long j17 = this.f393829n;
            if (j17 > 0 && i17 > 0) {
                WeEffectRender.nSetFilterColorWeight(this.f393821f, j17, i17 / 100.0f);
            }
            this.f393830o = i17;
        }
        t(i16, i17 > 0);
    }

    public void F(IWeJsonMessageCallback iWeJsonMessageCallback) {
        long j16 = this.f393821f;
        if (j16 == 0) {
            return;
        }
        WeEffectRender.b(j16, iWeJsonMessageCallback);
    }

    public void G(XEffectConfig config) {
        kotlin.jvm.internal.o.g(config, "config");
        boolean z16 = false;
        E(0, config.f178383g);
        E(1, config.f178384h);
        E(8, config.f178385i);
        E(3, config.f178386m);
        E(4, config.f178387n);
        E(5, config.f178388o);
        int i16 = config.E;
        long j16 = this.f393821f;
        if (j16 != 0) {
            WeEffectRender.nSetMouthMorph(j16, i16 / 100.0f);
        }
        int i17 = config.f178389p;
        int i18 = config.f178390q;
        long j17 = this.f393821f;
        if (j17 != 0) {
            WeEffectRender.nSetBeautyDeFaceWrinkle(j17, i17 / 100.0f, i18 / 100.0f);
        }
        int i19 = config.f178391r;
        long j18 = this.f393821f;
        if (j18 != 0) {
            WeEffectRender.nSetBeautySharpenFilter(j18, i19 / 100.0f);
        }
        int i26 = config.f178392s;
        long j19 = this.f393821f;
        if (j19 != 0) {
            WeEffectRender.nSetTeethBright(j19, i26 / 100.0f);
        }
        M(lc0.x.f297426e, config.f178393t);
        M(lc0.x.f297427f, config.f178394u);
        M(lc0.x.f297428g, config.f178395v);
        M(lc0.x.f297429h, config.f178396w);
        M(lc0.x.f297430i, config.f178397x);
        M(lc0.x.f297431m, config.f178398y);
        M(lc0.x.f297432n, config.f178399z);
        M(lc0.x.f297433o, config.A);
        M(lc0.x.f297434p, config.B);
        M(lc0.x.f297435q, config.C);
        M(lc0.x.f297436r, config.D);
        M(lc0.x.f297437s, config.F);
        lc0.v[] vVarArr = lc0.v.f297421d;
        int i27 = config.G;
        long j26 = this.f393821f;
        if (j26 != 0) {
            long[] jArr = this.B;
            long j27 = jArr[0];
            if (j27 >= 0 || i27 > 0) {
                float f16 = i27 / 100.0f;
                int[] iArr = this.C;
                if (i27 > 0) {
                    if (j27 < 0) {
                        jArr[0] = WeEffectRender.nCreateSticker(this.f393821f, 0, a3.f393688g + T[0]);
                    }
                    if (iArr[0] != i27) {
                        WeEffectRender.nSetMakeUpAlpha(this.f393821f, jArr[0], f16);
                    }
                } else if (j27 >= 0) {
                    WeEffectRender.nRemoveResource(j26, j27);
                    jArr[0] = -1;
                }
                iArr[0] = i27;
                int length = jArr.length;
                int i28 = 0;
                while (true) {
                    if (i28 >= length) {
                        break;
                    }
                    if (jArr[i28] >= 0) {
                        z16 = true;
                        break;
                    }
                    i28++;
                }
                if (z16) {
                    this.f393824i = this.f393824i | 128 | 2048;
                }
            }
        }
        if (config.f178392s > 40 || config.G > 40 || config.f178389p > 40 || config.f178390q > 40) {
            this.f393824i |= 32768;
        } else {
            this.f393824i &= -32769;
        }
    }

    public void H(long j16, String message, int i16) {
        kotlin.jvm.internal.o.g(message, "message");
        long j17 = this.f393821f;
        if (j17 == 0) {
            return;
        }
        WeEffectRender.nReceiveJsonMessage(j17, j16, message, message.length(), i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I(boolean r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = 1024(0x400, float:1.435E-42)
            r2 = 1
            if (r5 == 0) goto L10
            int r3 = r4.f393839x
            r3 = r3 & r1
            if (r3 == 0) goto Ld
            r3 = r2
            goto Le
        Ld:
            r3 = r0
        Le:
            if (r3 == 0) goto L1a
        L10:
            if (r5 != 0) goto L22
            int r3 = r4.f393839x
            r1 = r1 & r3
            if (r1 == 0) goto L18
            r0 = r2
        L18:
            if (r0 == 0) goto L22
        L1a:
            r0 = 10
            r4.t(r0, r5)
            r4.N()
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wm4.k4.I(boolean):void");
    }

    public void J(boolean z16, float f16, lc0.w mode) {
        kotlin.jvm.internal.o.g(mode, "mode");
        long j16 = this.f393821f;
        if (j16 == 0) {
            return;
        }
        if (z16 == this.E && mode == this.D) {
            return;
        }
        this.E = z16;
        this.D = mode;
        WeEffectRender.nSetSegmentBgBlur(j16, z16, f16, mode.ordinal());
    }

    public void K(int i16, int i17) {
        if (this.f393823h == i16 && this.f393822g == i17) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "setSize: " + i16 + ", " + i17, null);
        this.f393823h = i16;
        this.f393822g = i17;
        this.f393833r.w(i16, i17);
    }

    public void L(boolean z16) {
        if (z16) {
            E(0, this.f393832q[0]);
        } else {
            E(0, 0);
        }
    }

    public void M(lc0.x type, int i16) {
        kotlin.jvm.internal.o.g(type, "type");
        if (this.f393821f == 0) {
            return;
        }
        int iOrdinal = type.ordinal();
        long[] jArr = this.f393841z;
        long j16 = jArr[iOrdinal];
        if (j16 >= 0 || i16 > 0) {
            float f16 = i16 / 100.0f;
            if (i16 > 0 && j16 < 0) {
                StringBuilder sb6 = new StringBuilder();
                a3 a3Var = a3.f393682a;
                sb6.append(a3.f393688g);
                sb6.append("/slimer_temp");
                sb6.append(S[iOrdinal]);
                jArr[iOrdinal] = WeEffectRender.nAddFaceAutoSlimer(this.f393821f, sb6.toString());
                WeEffectRender.nSetRenderTextureCropSize(this.f393821f, 0.95f);
            }
            int[] iArr = this.A;
            if (iArr[iOrdinal] != i16) {
                WeEffectRender.nSetSlimerRate(this.f393821f, jArr[iOrdinal], f16);
            }
            iArr[iOrdinal] = i16;
            int length = jArr.length;
            boolean z16 = false;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    break;
                }
                if (jArr[i17] >= 0) {
                    z16 = true;
                    break;
                }
                i17++;
            }
            if (z16) {
                this.f393824i = this.f393824i | 2048 | 4096;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N() {
        /*
            r10 = this;
            long r0 = r10.f393821f
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L9
            return
        L9:
            int r0 = r10.f393839x
            r1 = 1024(0x400, float:1.435E-42)
            r1 = r1 & r0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L14
            r1 = r3
            goto L15
        L14:
            r1 = r2
        L15:
            if (r1 == 0) goto L23
            r1 = 4096(0x1000, float:5.74E-42)
            r0 = r0 & r1
            if (r0 == 0) goto L1e
            r0 = r3
            goto L1f
        L1e:
            r0 = r2
        L1f:
            if (r0 != 0) goto L23
            r6 = r3
            goto L24
        L23:
            r6 = r2
        L24:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setSegment:"
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r1 = ", "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r3 = "MicroMsg.XLabEffect"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r1)
            long r4 = r10.f393821f
            r7 = 0
            if (r6 == 0) goto L47
            r2 = 4
        L47:
            r8 = r2
            r9 = -1
            com.tencent.mm.xeffect.WeEffectRender.nSetSegment(r4, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wm4.k4.N():void");
    }

    public long d(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        long j16 = this.f393821f;
        if (j16 == 0) {
            return -1L;
        }
        return WeEffectRender.nCreateSticker(j16, 0, path);
    }

    public final void e(n4 n4Var, Map map, di5.l lVar, di5.l lVar2, di5.p pVar) {
        if (this.f393821f == 0) {
            return;
        }
        if (n4Var.f393868a.length() == 0) {
            return;
        }
        String str = n4Var.f393868a;
        z3 z3Var = (z3) map.get(str);
        String str2 = n4Var.f393871d;
        if (z3Var != null && !kotlin.jvm.internal.o.b(z3Var.f393982a, str2)) {
            lVar2.invoke(Long.valueOf(z3Var.f393983b));
            map.remove(str);
        }
        if (str2.length() == 0) {
            return;
        }
        if (map.get(str) == null) {
            long jLongValue = ((Number) lVar.invoke(str2)).longValue();
            if (jLongValue != -1) {
                map.put(str, new z3(str2, jLongValue, 0));
            }
        }
        z3 z3Var2 = (z3) map.get(str);
        if (z3Var2 != null) {
            int i16 = z3Var2.f393984c;
            int i17 = n4Var.f393870c;
            if (i16 != i17) {
                pVar.invoke(Long.valueOf(z3Var2.f393983b), Float.valueOf(i17 / 100.0f));
                z3Var2.f393984c = i17;
            }
        }
    }

    public void f(e2 e2Var) {
        if (e2Var != null) {
            LinkedList linkedList = this.I;
            if (linkedList.contains(e2Var)) {
                return;
            }
            linkedList.add(e2Var);
        }
    }

    public void g(String str, float f16) {
        if (this.f393821f == 0) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            WeEffectRender.nRemoveFilter(this.f393821f, this.f393840y);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "changeFilter: remove filter " + this.f393840y, null);
            t(9, false);
            return;
        }
        long j16 = this.f393821f;
        kotlin.jvm.internal.o.d(str);
        this.f393840y = WeEffectRender.nCreateFilter(j16, str, f16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "changeFilter: create filter " + this.f393840y, null);
        t(9, true);
    }

    public void h(String str, float f16) {
        if (this.f393821f == 0) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            WeEffectRender.nRemoveFilter(this.f393821f, this.f393840y);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "changeFilter: remove filter " + this.f393840y, null);
            t(9, false);
            return;
        }
        long j16 = this.f393821f;
        kotlin.jvm.internal.o.d(str);
        long jNCreateFilterWithConfig = WeEffectRender.nCreateFilterWithConfig(j16, str);
        this.f393840y = jNCreateFilterWithConfig;
        WeEffectRender.nSetFilterColorWeight(this.f393821f, jNCreateFilterWithConfig, f16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "changeFilter: create filter " + this.f393840y, null);
        t(9, true);
    }

    public void i(ou4.j jVar) {
        long j16 = this.f393821f;
        if (j16 == 0) {
            return;
        }
        WeEffectRender.nRemoveResource(j16, this.f393825j);
        WeEffectRender.nRemoveResource(this.f393821f, this.f393826k);
        WeEffectRender.nRemoveResource(this.f393821f, this.f393827l);
        ArrayList arrayList = this.f393828m;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            WeEffectRender.nRemoveResource(this.f393821f, ((Number) it.next()).longValue());
        }
        this.f393825j = 0L;
        this.f393826k = 0L;
        this.f393827l = 0L;
        arrayList.clear();
        boolean z16 = false;
        t(11, false);
        t(12, false);
        t(13, false);
        if (jVar != null && jVar.a()) {
            z16 = true;
        }
        if (z16) {
            ou4.f fVar = jVar.f322575h;
            if (fVar != null) {
                this.f393825j = n(fVar);
                t(11, true);
            }
            ou4.f fVar2 = jVar.f322576i;
            if (fVar2 != null) {
                this.f393826k = n(fVar2);
                t(12, true);
            }
            ou4.f fVar3 = jVar.f322577j;
            if (fVar3 != null) {
                this.f393827l = n(fVar3);
                t(13, true);
            }
            ArrayList arrayList2 = jVar.f322578k;
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                arrayList3.add(Long.valueOf(n((ou4.f) it5.next())));
            }
            arrayList.addAll(arrayList3);
        } else {
            this.f393824i &= -51;
        }
        N();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "change sticker " + this.f393825j + ", " + this.f393827l + ", " + arrayList, null);
    }

    public final void j() {
        if (this.f393821f == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f393831p < jElapsedRealtime) {
            WeEffectRender.nUpdateSticker(this.f393821f);
            long j16 = this.f393831p + 83;
            this.f393831p = j16;
            if (j16 < jElapsedRealtime) {
                this.f393831p = jElapsedRealtime;
            }
        }
    }

    public final int k(int i16) {
        if (i16 == 90) {
            return 1;
        }
        if (i16 != 180) {
            return i16 != 270 ? 0 : 3;
        }
        return 2;
    }

    public final void l(int i16, int i17, boolean z16, int i18, boolean z17) {
        lm0.a aVar = this.f393835t;
        if (!z16) {
            GLES20.glBindFramebuffer(36160, aVar != null ? aVar.f298738e : -1);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i16, 0);
            GLES20.glBindTexture(3553, i17);
            GLES20.glCopyTexImage2D(3553, 0, 32856, 0, 0, this.f393823h, this.f393822g, 0);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glBindTexture(3553, 0);
            return;
        }
        if (this.Q == null) {
            this.Q = new rm0.c(this.f393823h, this.f393822g, 0, 0, 2, 0, 44, null);
        }
        rm0.c cVar = this.Q;
        if (cVar != null) {
            cVar.H = i16;
        }
        if (z17) {
            if (cVar != null) {
                cVar.s(360 - i18);
            }
        } else if (cVar != null) {
            cVar.s(i18);
        }
        rm0.c cVar2 = this.Q;
        if (cVar2 != null) {
            cVar2.f346946p = !z17;
        }
        if (cVar2 != null) {
            cVar2.o();
        }
        GLES20.glBindFramebuffer(36160, aVar != null ? aVar.f298738e : -1);
        rm0.c cVar3 = this.Q;
        lm0.c cVar4 = cVar3 != null ? cVar3.f346939i : null;
        kotlin.jvm.internal.o.d(cVar4);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, cVar4.f298746e, 0);
        GLES20.glBindTexture(3553, i17);
        GLES20.glCopyTexImage2D(3553, 0, 32856, 0, 0, this.f393823h, this.f393822g, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindTexture(3553, 0);
    }

    public long m(int i16, String path) {
        kotlin.jvm.internal.o.g(path, "path");
        long j16 = this.f393821f;
        if (j16 == 0) {
            return -1L;
        }
        return i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? WeEffectRender.nCreateMakeUp(j16, 4, path) : WeEffectRender.nCreateMakeUp(j16, 3, path) : WeEffectRender.nCreateMakeUp(j16, 2, path) : WeEffectRender.nCreateMakeUp(j16, 1, path) : WeEffectRender.nCreateMakeUp(j16, 0, path);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public long n(ou4.f sticker) {
        boolean z16;
        boolean z17;
        kotlin.jvm.internal.o.g(sticker, "sticker");
        if (this.f393821f == 0) {
            return -1L;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "create sticker: " + sticker.f322562d + ' ' + sticker.f322561c, null);
        this.f393824i = this.f393824i | 2 | 4;
        Collection collectionValues = sticker.f322564f.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Collection collection = collectionValues;
        if (collection.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                int i16 = ((ou4.e) it.next()).f322554b;
                if (10 <= i16 && i16 < 18) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        if (z16) {
            this.f393824i |= 32;
        }
        Collection collectionValues2 = sticker.f322564f.values();
        kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
        Collection collection2 = collectionValues2;
        if (collection2.isEmpty()) {
            z17 = false;
        } else {
            Iterator it5 = collection2.iterator();
            while (it5.hasNext()) {
                int i17 = ((ou4.e) it5.next()).f322554b;
                if (100 <= i17 && i17 < 200) {
                    z17 = true;
                    break;
                }
            }
            z17 = false;
        }
        if (z17) {
            this.f393824i |= 16;
        }
        String str = sticker.f322561c;
        switch (str.hashCode()) {
            case -2052467665:
                if (str.equals("Sticker2D")) {
                    return WeEffectRender.nCreateSticker(this.f393821f, 0, sticker.f322562d);
                }
                break;
            case -1890090921:
                if (str.equals("StickerFixed")) {
                    return WeEffectRender.nCreateSticker(this.f393821f, 2, sticker.f322562d);
                }
                break;
            case -964830573:
                if (str.equals("FaceDeformation")) {
                    return WeEffectRender.nCreateSticker(this.f393821f, 3, sticker.f322562d);
                }
                break;
            case -656591085:
                if (str.equals("Segment")) {
                    return WeEffectRender.nCreateSticker(this.f393821f, 1, sticker.f322562d);
                }
                break;
        }
        return WeEffectRender.nCreateSticker(this.f393821f, 0, sticker.f322562d);
    }

    public void o() {
        StringBuilder sb6 = new StringBuilder("destroy: ");
        sb6.append(this.f393821f);
        sb6.append(' ');
        boolean z16 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", sb6.toString(), null);
        p4.f393902i = null;
        rm0.c cVar = this.Q;
        if (cVar != null) {
            cVar.n();
        }
        this.f393833r.n();
        if (this.f393821f != 0) {
            int i16 = 0;
            for (Object obj : ((LinkedHashMap) this.f393815J).entrySet()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                WeEffectRender.nRemoveResource(this.f393821f, ((z3) ((Map.Entry) obj).getValue()).f393983b);
                i16 = i17;
            }
            int i18 = 0;
            for (Object obj2 : ((LinkedHashMap) this.K).entrySet()) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                WeEffectRender.nRemoveFilter(this.f393821f, ((z3) ((Map.Entry) obj2).getValue()).f393983b);
                i18 = i19;
            }
            int i26 = 0;
            for (Object obj3 : ((LinkedHashMap) this.L).entrySet()) {
                int i27 = i26 + 1;
                if (i26 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                WeEffectRender.nRemoveResource(this.f393821f, ((z3) ((Map.Entry) obj3).getValue()).f393983b);
                i26 = i27;
            }
            WeEffectRender.nRemoveResource(this.f393821f, this.f393825j);
            WeEffectRender.nRemoveResource(this.f393821f, this.f393826k);
            WeEffectRender.nRemoveResource(this.f393821f, this.f393827l);
            Iterator it = this.f393828m.iterator();
            while (it.hasNext()) {
                WeEffectRender.nRemoveResource(this.f393821f, ((Number) it.next()).longValue());
            }
            WeEffectRender.b(this.f393821f, null);
            WeEffectRender.nDestroy(this.f393821f);
            WeEffectCallbackMgr.INSTANCE.clearCallback(this.f393821f);
            this.f393821f = 0L;
        } else {
            lm0.a aVar = this.f393835t;
            if (aVar != null) {
                aVar.close();
            }
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_wevision_data_report, false)) {
            this.F.k();
        }
    }

    public int p(Buffer dataBuffer, int i16, int i17) {
        Object obj;
        int i18;
        kotlin.jvm.internal.o.g(dataBuffer, "dataBuffer");
        long j16 = this.f393821f;
        if (j16 == 0) {
            return -1;
        }
        if (!(j16 != 0 ? WeEffectRender.nNeedFaceTrack(j16) : false)) {
            this.f393838w = true;
            return 0;
        }
        if (this.f393836u != i16 || this.f393837v != i17) {
            this.f393836u = i16;
            this.f393837v = i17;
        }
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        o4 o4Var = this.G;
        o4Var.getClass();
        o4Var.f393884h = SystemClock.elapsedRealtime();
        LinkedList linkedList = this.I;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((e2) it.next()).b()));
        }
        Iterator it5 = arrayList.iterator();
        if (it5.hasNext()) {
            Object next = it5.next();
            while (it5.hasNext()) {
                next = Integer.valueOf(((Number) next).intValue() | ((Number) it5.next()).intValue());
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        int iIntValue = (num != null ? num.intValue() : 0) | this.f393824i;
        lc0.s sVar = (lc0.s) bv4.n0.c(lc0.s.class);
        lc0.u uVar = lc0.u.f297412g;
        String strAa = ((v2) sVar).aa(uVar, "FaceMakeUpLevel");
        boolean z17 = !(strAa == null || strAa.length() == 0) && x8.B1(strAa) == 1.0f;
        lc0.u uVar2 = this.f393818c;
        if ((uVar2 != uVar && uVar2 != lc0.u.f297413h) || !z17) {
            iIntValue &= -32769;
        }
        int i19 = this.H ? iIntValue | 64 : iIntValue & (-65);
        System.nanoTime();
        WeEffectRender.nSetFocalLength(this.f393821f, i16 * 3.0f);
        System.nanoTime();
        System.nanoTime();
        int i26 = this.f393834s;
        if (this.f393820e) {
            i19 &= -2;
            i18 = 0;
        } else {
            i18 = i26;
        }
        int iNFaceTrackWithAngle = WeEffectRender.nFaceTrackWithAngle(this.f393821f, dataBuffer, i16, i17, i19, i18);
        System.nanoTime();
        o4Var.f393879c++;
        long j17 = o4Var.f393878b;
        long j18 = o4Var.f393884h;
        boolean z18 = x8.f182599a;
        o4Var.f393878b = j17 + (SystemClock.elapsedRealtime() - j18);
        this.f393838w = iNFaceTrackWithAngle == 0;
        return iNFaceTrackWithAngle;
    }

    public void q(int i16, boolean z16, int i17, boolean z17) {
        long j16 = this.f393821f;
        if (j16 != 0 ? WeEffectRender.nNeedFaceTrack(j16) : false) {
            this.f393834s = k(0);
            this.f393833r.r(i16);
            if (this.f393820e) {
                this.f393833r.j(false);
                rm0.a aVar = this.f393833r;
                aVar.f346945o = z16;
                aVar.s(0);
            } else {
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XLabEffect", "Upside down is not support on non-rci mode", null);
                }
                this.f393833r.s(i17);
                this.f393833r.j(z17);
            }
            this.f393833r.f346952v = true;
            this.f393833r.o();
        }
    }

    public final void r() {
        String str;
        String str2;
        a3 a3Var = a3.f393682a;
        lc0.u scene = this.f393818c;
        kotlin.jvm.internal.o.g(scene, "scene");
        switch (scene.ordinal()) {
            case 0:
                str = "voip.ini";
                break;
            case 1:
                str = "zpbq.ini";
                break;
            case 2:
                str = "live.ini";
                break;
            case 3:
                str = "live_highrank.ini";
                break;
            case 4:
                str = "voip_highrank.ini";
                break;
            case 5:
                str = "sightcap.ini";
                break;
            case 6:
                str = "livepusher.ini";
                break;
            default:
                str = null;
                break;
        }
        if (str == null) {
            str2 = null;
        } else {
            str2 = a3.f393691j + '/' + str;
            if (!w6.k(str2)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisFileUtil", "getIniFilePath: file not exist " + str2, null);
                str2 = null;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffect", "initSettings: " + str2, null);
        if (this.f393821f == 0 || str2 == null) {
            return;
        }
        Map mapDa = ((v2) ((lc0.s) bv4.n0.c(lc0.s.class))).da(scene);
        Map map = this.f393819d;
        if (map != null) {
            mapDa = ph5.c1.r(mapDa);
            mapDa.putAll(map);
        }
        long j16 = this.f393821f;
        int i16 = WeEffectRender.f201424a;
        String strNInitSettings = WeEffectRender.nInitSettings(j16, str2, qa5.i.f334115b.a(mapDa));
        if (strNInitSettings != null) {
            int i17 = scene.f297420d;
            WevisionSwitchResStruct wevisionSwitchResStruct = new WevisionSwitchResStruct();
            if (qa5.i.f334114a == 0) {
                qa5.i.f334114a = 2014100;
            }
            wevisionSwitchResStruct.f60076d = qa5.i.f334114a;
            wevisionSwitchResStruct.f60078f = 4;
            wevisionSwitchResStruct.f60077e = i17;
            wevisionSwitchResStruct.f60080h = wevisionSwitchResStruct.b("SwitchRes", strNInitSettings, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisConfigReporter", "reportUsage: " + wevisionSwitchResStruct.n(), null);
            wevisionSwitchResStruct.k();
        }
    }

    public boolean s() {
        return this.f393821f != 0;
    }

    public void t(int i16, boolean z16) {
        if (z16) {
            this.f393839x |= 1 << i16;
            if (i16 == 14) {
                this.f393824i |= 8192;
                return;
            } else {
                if (i16 != 17) {
                    return;
                }
                this.f393824i |= 2048;
                return;
            }
        }
        this.f393839x &= ~(1 << i16);
        if (i16 == 14) {
            this.f393824i &= -8193;
        } else {
            if (i16 != 17) {
                return;
            }
            this.f393824i &= -2049;
        }
    }

    public void u(long j16) {
        long j17 = this.f393821f;
        if (j17 == 0) {
            return;
        }
        WeEffectRender.nRemoveResource(j17, j16);
        WeEffectRender.a(this.f393821f, j16, null);
    }

    public void v(e2 e2Var) {
        if (e2Var != null) {
            this.I.remove(e2Var);
        }
    }

    public int w(int i16, int i17, long j16, int i18, int i19, boolean z16, boolean z17, boolean z18, int i26, int i27) {
        if (this.f393821f == 0) {
            l(i16, i17, z16, i18, z18);
            return -1;
        }
        int iK = k(i19);
        int iK2 = k(i18);
        boolean z19 = x8.f182599a;
        SystemClock.elapsedRealtime();
        j();
        o4 o4Var = this.G;
        o4Var.getClass();
        o4Var.f393885i = SystemClock.elapsedRealtime();
        int iNRenderToTextureOutputRotate = WeEffectRender.nRenderToTextureOutputRotate(this.f393821f, i16, i17, i26, i27, iK2, iK, z16, z18);
        o4Var.a();
        if (z17) {
            GLES20.glFinish();
        }
        SystemClock.elapsedRealtime();
        return iNRenderToTextureOutputRotate;
    }

    public int x(int i16, int i17, long j16, int i18, boolean z16, boolean z17, boolean z18) {
        boolean z19;
        int i19;
        if (this.f393823h == 0 || this.f393822g == 0) {
            return -1;
        }
        if (this.f393821f == 0) {
            l(i16, i17, z16, i18, z18);
            return -1;
        }
        int iK = k(i18);
        boolean z26 = x8.f182599a;
        SystemClock.elapsedRealtime();
        System.nanoTime();
        j();
        System.nanoTime();
        o4 o4Var = this.G;
        o4Var.getClass();
        o4Var.f393885i = SystemClock.elapsedRealtime();
        System.nanoTime();
        if (this.f393820e) {
            i19 = 0;
            z19 = false;
        } else {
            z19 = z18;
            i19 = iK;
        }
        int iNRenderToTexture = WeEffectRender.nRenderToTexture(this.f393821f, i16, i17, this.f393823h, this.f393822g, i19, z16, z19);
        System.nanoTime();
        o4Var.a();
        if (z17) {
            System.nanoTime();
            GLES20.glFinish();
            System.nanoTime();
        }
        return iNRenderToTexture;
    }

    public int y(byte[] inputBuffer, int i16, int i17, byte[] outputBuffer, int i18, int i19) {
        kotlin.jvm.internal.o.g(inputBuffer, "inputBuffer");
        kotlin.jvm.internal.o.g(outputBuffer, "outputBuffer");
        if (this.f393821f == 0) {
            return -1;
        }
        o4 o4Var = this.G;
        o4Var.getClass();
        boolean z16 = x8.f182599a;
        o4Var.f393885i = SystemClock.elapsedRealtime();
        int iNRenderToBuffer = WeEffectRender.nRenderToBuffer(this.f393821f, inputBuffer, i16, i17, outputBuffer, i18, 0, false);
        GLES20.glFinish();
        o4Var.a();
        return iNRenderToBuffer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x0145, code lost:
    
        if (wk5.n0.y(r0, "Mali-G77", false) != false) goto L176;
     */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public k4(int r21, boolean r22, boolean r23, boolean r24, boolean r25, boolean r26, lc0.u r27, java.util.Map r28, boolean r29, int r30, kotlin.jvm.internal.i r31) {
        /*
            Method dump skipped, instructions count: 885
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wm4.k4.<init>(int, boolean, boolean, boolean, boolean, boolean, lc0.u, java.util.Map, boolean, int, kotlin.jvm.internal.i):void");
    }
}
