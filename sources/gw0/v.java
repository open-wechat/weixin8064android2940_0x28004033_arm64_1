package gw0;

import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.z2;
import ho4.j0;
import java.util.HashMap;
import rg0.j1;
import wk.h0;

/* loaded from: classes13.dex */
public class v implements u0, d {
    public static final String C = z2.f184811a + "voice_temp.silk";
    public static int D = 5000;
    public final wk.v A;
    public byte[] B;
    public boolean E;
    public boolean F;
    public boolean G;

    /* renamed from: d */
    public int f256580d;

    /* renamed from: e */
    public int f256581e;

    /* renamed from: f */
    public boolean f256582f;

    /* renamed from: g */
    public boolean f256583g;

    /* renamed from: h */
    public int f256584h;

    /* renamed from: i */
    public final int f256585i;

    /* renamed from: m */
    public int f256586m;

    /* renamed from: n */
    public final String f256587n;

    /* renamed from: o */
    public String f256588o;

    /* renamed from: p */
    public boolean f256589p;

    /* renamed from: q */
    public int f256590q;

    /* renamed from: r */
    public b f256591r;

    /* renamed from: s */
    public wk.w f256592s;

    /* renamed from: t */
    public j0 f256593t;

    /* renamed from: u */
    public bl.b f256594u;

    /* renamed from: v */
    public bl.b f256595v;

    /* renamed from: w */
    public hw0.d f256596w;

    /* renamed from: x */
    public a f256597x;

    /* renamed from: y */
    public f0 f256598y;

    /* renamed from: z */
    public String f256599z;

    public v() {
        this.f256580d = 0;
        this.f256581e = 0;
        this.f256582f = false;
        this.f256583g = false;
        this.f256584h = 0;
        this.f256585i = 0;
        this.f256586m = 0;
        this.f256587n = "";
        this.f256588o = "";
        this.f256589p = false;
        this.f256590q = 1;
        this.f256591r = null;
        this.f256597x = null;
        this.f256599z = "0";
        this.E = false;
        this.F = false;
        this.G = false;
        this.A = new q(this);
    }

    public static void a(v vVar, short[] sArr, int i16) {
        byte[] bArr = vVar.B;
        if (bArr == null || bArr.length < i16 * 2) {
            vVar.B = new byte[i16 * 2];
        }
        for (int i17 = 0; i17 < i16; i17++) {
            byte[] bArr2 = vVar.B;
            int i18 = i17 * 2;
            short s16 = sArr[i17];
            bArr2[i18] = (byte) (s16 & 255);
            bArr2[i18 + 1] = (byte) ((65280 & s16) >> 8);
        }
        bl.b bVar = vVar.f256594u;
        int iE = bVar != null ? bVar.e(new h0(vVar.B, i16 * 2), 0, true) : -1;
        if (-1 == iE) {
            vVar.b(4, -1, -1);
            m2.e("MicroMsg.SceneVoiceInputAddr", "write to file failed", null);
            return;
        }
        int i19 = vVar.f256581e + iE;
        vVar.f256581e = i19;
        if (vVar.f256583g || i19 <= 200 || vVar.f256582f) {
            return;
        }
        if (vVar.E && vVar.F) {
            f0 f0Var = vVar.f256598y;
            if (f0Var != null) {
                if (f0Var.d()) {
                    vVar.f256598y.f();
                } else {
                    vVar.b(13, 131, -1);
                }
            }
        } else {
            j1.e().j(new r(vVar));
        }
        vVar.f256582f = true;
    }

    public void b(int i16, int i17, int i18) {
        m2.j("MicroMsg.SceneVoiceInputAddr", "error localCode = %s,errType = %s,errCode = %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        b bVar = this.f256591r;
        if (bVar != null) {
            bVar.f(i16, i17, i18, -1L);
        }
        f(false, true);
    }

    @Override // gw0.d
    public void cancel(boolean z16) {
        m2.j("MicroMsg.SceneVoiceInputAddr", "cancel fromUI = %s", Boolean.valueOf(z16));
        this.f256591r = null;
        f(false, z16);
    }

    public final void e() {
        String str;
        String str2;
        if (this.G) {
            int length = 0;
            if (this.E && this.F) {
                f0 f0Var = this.f256598y;
                if (f0Var != null && (str2 = f0Var.f256496j) != null) {
                    length = str2.length();
                }
            } else {
                a aVar = this.f256597x;
                if (aVar instanceof g) {
                    try {
                        String[] strArr = ((g) aVar).C;
                        if (strArr != null && strArr.length > 0 && (str = strArr[0]) != null) {
                            length = str.length();
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.SceneVoiceInputAddr", e16, "getResUser failed", new Object[0]);
                    }
                }
            }
            wk.w wVar = this.f256592s;
            long j16 = wVar != null ? wVar.f392688p : 0L;
            jw0.j jVar = jw0.j.f284401a;
            String voiceId = this.f256599z;
            int i16 = this.f256586m;
            String userName = this.f256587n;
            kotlin.jvm.internal.o.g(userName, "userName");
            kotlin.jvm.internal.o.g(voiceId, "voiceId");
            int i17 = this.f256585i;
            m2.j("MicroMsg.VoiceInputReporter", "reportStopVoiceInput startScene:%s, userName:%s, voiceId:%s, textCount:%s, recordLength:%s, stopType:%s", Integer.valueOf(i17), userName, voiceId, Integer.valueOf(length), Long.valueOf(j16), Integer.valueOf(i16));
            jw0.j.f284404d = userName;
            jw0.j.f284402b.add(voiceId);
            jw0.j.f284403c.add(Integer.valueOf(i17));
            HashMap map = new HashMap();
            map.put("view_id", "speech_to_text_button");
            map.put("stt_trig_scenes", Integer.valueOf(i17));
            map.put("stt_text_cnt", Integer.valueOf(length));
            map.put("chat_username", userName);
            map.put("voiceid", voiceId);
            map.put("stt_stop_type", Integer.valueOf(i16));
            map.put("stt_enter_ms", Long.valueOf(j16));
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).lc("stt_inputbox_success", map, 35268);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00a7 A[Catch: Exception -> 0x00ad, all -> 0x0135, TryCatch #0 {Exception -> 0x00ad, blocks: (B:128:0x009b, B:130:0x00a7, B:133:0x00af, B:134:0x00b4), top: B:170:0x009b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00af A[Catch: Exception -> 0x00ad, all -> 0x0135, TryCatch #0 {Exception -> 0x00ad, blocks: (B:128:0x009b, B:130:0x00a7, B:133:0x00af, B:134:0x00b4), top: B:170:0x009b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00c4 A[Catch: all -> 0x0135, TryCatch #1 {, blocks: (B:93:0x0016, B:95:0x001d, B:97:0x002b, B:98:0x003a, B:99:0x003d, B:101:0x0041, B:102:0x0046, B:104:0x004a, B:105:0x004f, B:108:0x0054, B:112:0x0064, B:114:0x0073, B:116:0x0077, B:118:0x007b, B:119:0x007d, B:122:0x0082, B:137:0x00c4, B:140:0x00c9, B:142:0x00cd, B:144:0x00d1, B:147:0x00e7, B:162:0x0129, B:163:0x0131, B:148:0x00eb, B:150:0x00ef, B:152:0x00f3, B:155:0x0109, B:157:0x0119, B:161:0x0126, B:156:0x0111, B:165:0x0133, B:123:0x0090, B:125:0x0094, B:127:0x0098, B:128:0x009b, B:130:0x00a7, B:133:0x00af, B:134:0x00b4, B:135:0x00b5, B:111:0x005b), top: B:171:0x0016, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00eb A[Catch: all -> 0x0135, TryCatch #1 {, blocks: (B:93:0x0016, B:95:0x001d, B:97:0x002b, B:98:0x003a, B:99:0x003d, B:101:0x0041, B:102:0x0046, B:104:0x004a, B:105:0x004f, B:108:0x0054, B:112:0x0064, B:114:0x0073, B:116:0x0077, B:118:0x007b, B:119:0x007d, B:122:0x0082, B:137:0x00c4, B:140:0x00c9, B:142:0x00cd, B:144:0x00d1, B:147:0x00e7, B:162:0x0129, B:163:0x0131, B:148:0x00eb, B:150:0x00ef, B:152:0x00f3, B:155:0x0109, B:157:0x0119, B:161:0x0126, B:156:0x0111, B:165:0x0133, B:123:0x0090, B:125:0x0094, B:127:0x0098, B:128:0x009b, B:130:0x00a7, B:133:0x00af, B:134:0x00b4, B:135:0x00b5, B:111:0x005b), top: B:171:0x0016, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0111 A[Catch: all -> 0x0135, TryCatch #1 {, blocks: (B:93:0x0016, B:95:0x001d, B:97:0x002b, B:98:0x003a, B:99:0x003d, B:101:0x0041, B:102:0x0046, B:104:0x004a, B:105:0x004f, B:108:0x0054, B:112:0x0064, B:114:0x0073, B:116:0x0077, B:118:0x007b, B:119:0x007d, B:122:0x0082, B:137:0x00c4, B:140:0x00c9, B:142:0x00cd, B:144:0x00d1, B:147:0x00e7, B:162:0x0129, B:163:0x0131, B:148:0x00eb, B:150:0x00ef, B:152:0x00f3, B:155:0x0109, B:157:0x0119, B:161:0x0126, B:156:0x0111, B:165:0x0133, B:123:0x0090, B:125:0x0094, B:127:0x0098, B:128:0x009b, B:130:0x00a7, B:133:0x00af, B:134:0x00b4, B:135:0x00b5, B:111:0x005b), top: B:171:0x0016, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gw0.v.f(boolean, boolean):void");
    }

    public void g(int i16) {
        m2.j("MicroMsg.SceneVoiceInputAddr", "setStopType stopType = %s", Integer.valueOf(i16));
        this.f256586m = i16;
    }

    @Override // gw0.d
    public int getMaxAmplitudeRate() {
        int i16 = this.f256580d;
        this.f256580d = 0;
        if (i16 > D) {
            D = i16;
        }
        return (i16 * 100) / D;
    }

    @Override // gw0.d
    public void init(int i16, int i17, b bVar) {
        this.f256590q = i16;
        this.f256591r = bVar;
        this.f256584h = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e9  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r16, int r17, java.lang.String r18, com.tencent.mm.modelbase.n1 r19) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gw0.v.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // gw0.d
    public void setVadSAndNRation(float f16) {
    }

    @Override // gw0.d
    public void start(String str) {
        this.f256588o = str;
        start();
    }

    @Override // gw0.d
    public void stop(boolean z16) {
        b bVar;
        m2.j("MicroMsg.SceneVoiceInputAddr", "stop fromUI = %s", Boolean.valueOf(z16));
        if (!z16 && (bVar = this.f256591r) != null) {
            bVar.g();
        }
        f(true, true);
    }

    @Override // gw0.d
    public void start() {
        m2.j("MicroMsg.SceneVoiceInputAddr", "start record", null);
        ot4.d.c(new t(this, null), "SceneVoiceInputAddr_record", 10);
    }

    @Override // gw0.d
    public void init(boolean z16, boolean z17, int i16, int i17, b bVar) {
        this.f256589p = z16;
        this.f256590q = i16;
        this.f256591r = bVar;
        this.f256584h = i17;
    }

    public v(int i16, int i17, b bVar) {
        this.f256580d = 0;
        this.f256581e = 0;
        this.f256582f = false;
        this.f256583g = false;
        this.f256585i = 0;
        this.f256586m = 0;
        this.f256587n = "";
        this.f256588o = "";
        this.f256589p = false;
        this.f256597x = null;
        this.f256599z = "0";
        this.E = false;
        this.F = false;
        this.G = false;
        this.A = new q(this);
        this.f256590q = i16;
        this.f256591r = bVar;
        this.f256584h = i17;
    }

    public v(int i16, int i17, String str, b bVar) {
        this.f256580d = 0;
        this.f256581e = 0;
        this.f256582f = false;
        this.f256583g = false;
        this.f256585i = 0;
        this.f256586m = 0;
        this.f256587n = "";
        this.f256588o = "";
        this.f256589p = false;
        this.f256590q = 1;
        this.f256597x = null;
        this.f256599z = "0";
        this.E = false;
        this.F = false;
        this.G = false;
        this.A = new q(this);
        this.f256591r = bVar;
        this.f256584h = i16;
        this.f256585i = i17;
        this.f256587n = str;
    }
}
