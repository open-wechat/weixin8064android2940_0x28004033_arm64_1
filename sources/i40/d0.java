package i40;

import android.os.Bundle;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.plugin.lite.api.LiteAppHalfScreenConfig;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d0 {
    public boolean A;
    public int B;

    /* renamed from: a, reason: collision with root package name */
    public String f266620a;

    /* renamed from: b, reason: collision with root package name */
    public String f266621b;

    /* renamed from: c, reason: collision with root package name */
    public String f266622c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f266623d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f266624e;

    /* renamed from: f, reason: collision with root package name */
    public String f266625f;

    /* renamed from: g, reason: collision with root package name */
    public Bundle f266626g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f266627h;

    /* renamed from: i, reason: collision with root package name */
    public int f266628i;

    /* renamed from: j, reason: collision with root package name */
    public double f266629j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f266630k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f266631l;

    /* renamed from: m, reason: collision with root package name */
    public LiteAppHalfScreenConfig f266632m;

    /* renamed from: n, reason: collision with root package name */
    public long f266633n;

    /* renamed from: o, reason: collision with root package name */
    public int f266634o;

    /* renamed from: p, reason: collision with root package name */
    public int f266635p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f266636q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f266637r;

    /* renamed from: s, reason: collision with root package name */
    public String f266638s;

    /* renamed from: t, reason: collision with root package name */
    public String[] f266639t;

    /* renamed from: u, reason: collision with root package name */
    public String[] f266640u;

    /* renamed from: v, reason: collision with root package name */
    public long f266641v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.plugin.lite.s f266642w;

    /* renamed from: x, reason: collision with root package name */
    public JSONObject f266643x;

    /* renamed from: y, reason: collision with root package name */
    public LiteAppReferrerInfo f266644y;

    /* renamed from: z, reason: collision with root package name */
    public int f266645z;

    public d0() {
        Boolean bool = Boolean.FALSE;
        this.f266623d = bool;
        this.f266624e = false;
        this.f266626g = null;
        this.f266627h = bool;
        this.f266628i = 0;
        this.f266629j = 0.0d;
        this.f266630k = false;
        this.f266631l = false;
        this.f266632m = null;
        this.f266633n = 0L;
        this.f266634o = 0;
        this.f266635p = 0;
        this.f266636q = true;
        this.f266637r = false;
        this.f266641v = 0L;
        this.f266642w = null;
        this.f266643x = null;
        this.f266644y = null;
        this.f266645z = 0;
        this.A = false;
        this.B = 0;
        this.f266620a = "";
        this.f266621b = "";
    }

    public d0(String str) {
        String strSubstring;
        String strSubstring2;
        Boolean bool = Boolean.FALSE;
        this.f266623d = bool;
        this.f266624e = false;
        this.f266626g = null;
        this.f266627h = bool;
        this.f266628i = 0;
        this.f266629j = 0.0d;
        this.f266630k = false;
        this.f266631l = false;
        this.f266632m = null;
        this.f266633n = 0L;
        this.f266634o = 0;
        this.f266635p = 0;
        this.f266636q = true;
        this.f266637r = false;
        this.f266641v = 0L;
        this.f266642w = null;
        this.f266643x = null;
        this.f266644y = null;
        this.f266645z = 0;
        this.A = false;
        this.B = 0;
        int i16 = str.startsWith("liteapp://") ? 10 : 0;
        int i17 = i16;
        while (true) {
            if (i17 >= str.length()) {
                i17 = -1;
                break;
            } else if ("/?".indexOf(str.charAt(i17)) != -1) {
                break;
            } else {
                i17++;
            }
        }
        if (i17 == -1) {
            strSubstring2 = str.substring(i16);
            strSubstring = "";
        } else {
            String strSubstring3 = str.substring(i16, i17);
            strSubstring = str.substring(i17 + 1);
            strSubstring2 = strSubstring3;
        }
        this.f266620a = strSubstring2;
        this.f266621b = strSubstring;
    }
}
