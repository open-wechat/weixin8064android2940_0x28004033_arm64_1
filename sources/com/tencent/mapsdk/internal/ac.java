package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass162;
import com.tencent.mapsdk.internal.tk.AnonymousClass165;
import com.tencent.mapsdk.internal.tk.AnonymousClass171;
import com.tencent.mapsdk.internal.tk.AnonymousClass50;
import com.tencent.mapsdk.internal.v;
import com.tencent.mapsdk.vector.VectorMap;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorLevel;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes11.dex */
public final class ac implements fm, ox, v.a {

    /* renamed from: a */
    public mv f30211a;

    /* renamed from: b */
    public fx f30212b;

    /* renamed from: d */
    public VectorMap f30214d;

    /* renamed from: e */
    public ne f30215e;

    /* renamed from: h */
    float f30218h;

    /* renamed from: i */
    float f30219i;

    /* renamed from: k */
    private boolean f30221k;

    /* renamed from: l */
    private tr f30222l;

    /* renamed from: m */
    private TencentMap.OnIndoorStateChangeListener f30223m;

    /* renamed from: c */
    public int f30213c = a.f30234a;

    /* renamed from: f */
    public boolean f30216f = false;

    /* renamed from: g */
    public IndoorBuilding f30217g = null;

    /* renamed from: n */
    private boolean f30224n = false;

    /* renamed from: j */
    public TencentMap.OnScaleViewChangedListener f30220j = new TencentMap.OnScaleViewChangedListener() { // from class: com.tencent.mapsdk.internal.ac.1
        public AnonymousClass1() {
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnScaleViewChangedListener
        public final void onScaleViewChanged(float f16) {
            IndoorBuilding indoorBuilding;
            ac acVar = ac.this;
            float f17 = acVar.f30219i;
            acVar.f30218h = f17;
            acVar.f30219i = f16;
            if (f17 <= 20.0d || f16 > 20.0d || !acVar.f30216f || (indoorBuilding = acVar.f30217g) == null) {
                return;
            }
            String buidlingId = indoorBuilding.getBuidlingId();
            hg hgVar = ac.this.f30215e.f30440e;
            if (hgVar == null || TextUtils.isEmpty(buidlingId)) {
                return;
            }
            hgVar.d().a(buidlingId).c();
        }
    };

    /* renamed from: com.tencent.mapsdk.internal.ac$1 */
    public class AnonymousClass1 implements TencentMap.OnScaleViewChangedListener {
        public AnonymousClass1() {
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.TencentMap.OnScaleViewChangedListener
        public final void onScaleViewChanged(float f16) {
            IndoorBuilding indoorBuilding;
            ac acVar = ac.this;
            float f17 = acVar.f30219i;
            acVar.f30218h = f17;
            acVar.f30219i = f16;
            if (f17 <= 20.0d || f16 > 20.0d || !acVar.f30216f || (indoorBuilding = acVar.f30217g) == null) {
                return;
            }
            String buidlingId = indoorBuilding.getBuidlingId();
            hg hgVar = ac.this.f30215e.f30440e;
            if (hgVar == null || TextUtils.isEmpty(buidlingId)) {
                return;
            }
            hgVar.d().a(buidlingId).c();
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ac$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ac acVar = ac.this;
            int i16 = acVar.f30213c;
            if (i16 == a.f30234a) {
                acVar.a(acVar.f30212b.a());
            } else {
                acVar.a(i16);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ac$3 */
    public class AnonymousClass3 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f30227a;

        /* renamed from: b */
        final /* synthetic */ String f30228b;

        /* renamed from: c */
        final /* synthetic */ LatLng f30229c;

        /* renamed from: d */
        final /* synthetic */ String[] f30230d;

        /* renamed from: e */
        final /* synthetic */ int f30231e;

        public AnonymousClass3(String str, String str2, LatLng latLng, String[] strArr, int i16) {
            str = str;
            str = str2;
            latLng = latLng;
            strArr = strArr;
            i = i16;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ac.this.a(str, str, latLng, strArr, i);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ac$4 */
    public static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a */
        static final /* synthetic */ int[] f30233a;

        static {
            int[] iArr = new int[a.a().length];
            f30233a = iArr;
            try {
                iArr[a.f30235b - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30233a[a.f30234a - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30233a[a.f30236c - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class a extends Enum<a> {

        /* renamed from: a */
        public static final int f30234a = 1;

        /* renamed from: b */
        public static final int f30235b = 2;

        /* renamed from: c */
        public static final int f30236c = 3;

        /* renamed from: d */
        private static final /* synthetic */ int[] f30237d = {1, 2, 3};

        private a(String str, int i16) {
            super(str, i16);
        }

        public static int[] a() {
            return (int[]) f30237d.clone();
        }
    }

    public ac(tr trVar, String str) {
        JSONArray jSONArray = null;
        this.f30223m = null;
        this.f30214d = null;
        this.f30222l = trVar;
        if (trVar != null) {
            if (str == null) {
                this.f30211a = my.a(trVar.I());
            } else {
                this.f30211a = mx.a(trVar.I(), str);
            }
            tr trVar2 = this.f30222l;
            this.f30214d = (VectorMap) trVar2.e_;
            ne neVar = trVar2.f33689as;
            this.f30215e = neVar;
            v vVar = neVar.f31961w;
            if (vVar != null) {
                vVar.a(this);
            }
            int iB = this.f30211a.b(er.B);
            int iB2 = this.f30211a.b(er.C);
            String strA = this.f30211a.a(er.D);
            try {
                if (!TextUtils.isEmpty(strA)) {
                    jSONArray = new JSONArray(strA);
                }
            } catch (Exception e16) {
                LogUtil.a(kx.f31652o, "indoor auth init failed", e16);
            }
            if (iB != -1 && iB2 != -1 && jSONArray != null) {
                this.f30212b = new fx(iB, iB2, jSONArray);
            }
            VectorMap vectorMap = this.f30214d;
            if (vectorMap != null) {
                vectorMap.a(c());
                if (iB2 == 1) {
                    this.f30214d.a(d());
                }
            }
            a(false);
        }
        VectorMap vectorMap2 = this.f30214d;
        if (vectorMap2 != null) {
            vectorMap2.a((fm) this);
            this.f30214d.f33928o.a(this);
            this.f30223m = new to(this.f30222l);
        }
    }

    private void g() {
        int iB = this.f30211a.b(er.B);
        int iB2 = this.f30211a.b(er.C);
        String strA = this.f30211a.a(er.D);
        JSONArray jSONArray = null;
        try {
            if (!TextUtils.isEmpty(strA)) {
                jSONArray = new JSONArray(strA);
            }
        } catch (Exception e16) {
            LogUtil.a(kx.f31652o, "indoor auth init failed", e16);
        }
        if (iB != -1 && iB2 != -1 && jSONArray != null) {
            this.f30212b = new fx(iB, iB2, jSONArray);
        }
        VectorMap vectorMap = this.f30214d;
        if (vectorMap != null) {
            vectorMap.a(c());
            if (iB2 == 1) {
                this.f30214d.a(d());
            }
        }
    }

    private boolean h() {
        fx fxVar = this.f30212b;
        return fxVar != null && fxVar.a();
    }

    private boolean i() {
        return this.f30216f;
    }

    private void j() {
        ne neVar = this.f30215e;
        if (neVar == null) {
            return;
        }
        int i16 = neVar.N()[0];
        ne neVar2 = this.f30215e;
        if (neVar2.f31961w.f33825b.f33860m >= i16) {
            this.f30224n = true;
        } else {
            neVar2.d(i16);
            this.f30224n = false;
        }
    }

    private void k() {
        IndoorBuilding indoorBuilding = this.f30217g;
        if (indoorBuilding != null) {
            String buidlingId = indoorBuilding.getBuidlingId();
            int activeLevelIndex = this.f30217g.getActiveLevelIndex();
            List<IndoorLevel> levels = this.f30217g.getLevels();
            if (levels == null || activeLevelIndex >= levels.size()) {
                return;
            }
            String name = levels.get(activeLevelIndex).getName();
            if (hr.a(buidlingId) || hr.a(name)) {
                return;
            }
            this.f30215e.a(buidlingId, name);
        }
    }

    private IndoorBuilding l() {
        return this.f30217g;
    }

    private String m() {
        IndoorBuilding indoorBuilding = this.f30217g;
        if (indoorBuilding == null) {
            return null;
        }
        return indoorBuilding.getBuidlingId();
    }

    private int n() {
        IndoorBuilding indoorBuilding = this.f30217g;
        if (indoorBuilding == null) {
            return -1;
        }
        return indoorBuilding.getActiveLevelIndex();
    }

    private String[] o() {
        IndoorBuilding indoorBuilding = this.f30217g;
        if (indoorBuilding == null || indoorBuilding.getLevels() == null || this.f30217g.getLevels().isEmpty()) {
            return null;
        }
        List<IndoorLevel> levels = this.f30217g.getLevels();
        String[] strArr = new String[levels.size()];
        for (int i16 = 0; i16 < levels.size(); i16++) {
            strArr[i16] = levels.get(i16).getName();
        }
        return strArr;
    }

    private String p() {
        IndoorBuilding indoorBuilding = this.f30217g;
        return indoorBuilding == null ? "" : indoorBuilding.getBuildingName();
    }

    private IndoorBuilding q() {
        return this.f30217g;
    }

    private TencentMap.OnScaleViewChangedListener f() {
        return this.f30220j;
    }

    public final int c() {
        fx fxVar = this.f30212b;
        return (fxVar == null || !fxVar.b()) ? 0 : 1;
    }

    public final String[] d() {
        fx fxVar = this.f30212b;
        if (fxVar != null) {
            return fxVar.f30937f;
        }
        return null;
    }

    @Override // com.tencent.mapsdk.internal.ox
    public final void e() {
        tr trVar;
        M m16;
        if (!this.f30221k || (trVar = this.f30222l) == null || (m16 = trVar.e_) == 0) {
            return;
        }
        GeoPoint geoPoint = new GeoPoint();
        tk tkVar = ((VectorMap) m16).f33928o.f31947i;
        qr qrVar = (qr) tkVar.a(tkVar.new AnonymousClass165(geoPoint), (tk.AnonymousClass165) null);
        if (qrVar == null) {
            return;
        }
        ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.ac.3

            /* renamed from: a */
            final /* synthetic */ String f30227a;

            /* renamed from: b */
            final /* synthetic */ String f30228b;

            /* renamed from: c */
            final /* synthetic */ LatLng f30229c;

            /* renamed from: d */
            final /* synthetic */ String[] f30230d;

            /* renamed from: e */
            final /* synthetic */ int f30231e;

            public AnonymousClass3(String str, String str2, LatLng latLng, String[] strArr, int i16) {
                str = str;
                str = str2;
                latLng = latLng;
                strArr = strArr;
                i = i16;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ac.this.a(str, str, latLng, strArr, i);
            }
        });
    }

    private void b(boolean z16) {
        int i16 = z16 ? a.f30235b : a.f30236c;
        this.f30213c = i16;
        a(i16);
    }

    private void c(int i16) {
        ne neVar = this.f30215e;
        if (neVar == null) {
            return;
        }
        hg hgVar = neVar.f30440e;
        IndoorBuilding indoorBuilding = this.f30217g;
        if (indoorBuilding != null) {
            String buidlingId = indoorBuilding.getBuidlingId();
            if (hgVar != null && !TextUtils.isEmpty(buidlingId)) {
                hgVar.d().a(buidlingId).b();
            }
        }
        tk tkVar = this.f30215e.f31947i;
        if (tkVar != null) {
            tkVar.a(tkVar.new AnonymousClass162(i16));
        }
        e();
    }

    private void a(fx fxVar) {
        if (fxVar != null) {
            this.f30212b = fxVar;
            LogUtil.b(kx.f31644g, "IndoorAuth:".concat(String.valueOf(fxVar)));
            this.f30211a.a(er.B, fxVar.f30934c);
            this.f30211a.a(er.C, fxVar.f30935d);
            JSONArray jSONArray = fxVar.f30936e;
            if (jSONArray != null) {
                this.f30211a.a(er.D, jSONArray.toString());
            }
            VectorMap vectorMap = this.f30214d;
            if (vectorMap != null) {
                vectorMap.a(c());
                if (c() == 1) {
                    this.f30214d.a(d());
                }
            }
        } else {
            this.f30211a.a(new String[]{er.B, er.C, er.D});
        }
        if (this.f30212b == null) {
            this.f30212b = new fx();
        }
        ko.a(new AnonymousClass2());
    }

    @Override // com.tencent.mapsdk.internal.v.a
    public final boolean b() {
        int i16 = this.f30215e.N()[0];
        ne neVar = this.f30215e;
        if (neVar.f31961w.f33825b.f33860m < i16 && this.f30224n) {
            this.f30224n = false;
            neVar.d(i16);
        }
        return false;
    }

    private void c(boolean z16) {
        tk tkVar;
        VectorMap vectorMap = this.f30214d;
        if (vectorMap == null || (tkVar = vectorMap.f33928o.f31947i) == null || tkVar.f33082e == 0) {
            return;
        }
        tkVar.a(tkVar.new AnonymousClass171(z16));
    }

    @Override // com.tencent.mapsdk.internal.fm
    public final void b(int i16) {
        tr trVar;
        if (!this.f30221k || (trVar = this.f30222l) == null || trVar.e_ == 0) {
            return;
        }
        qs qsVar = trVar.f33614m;
    }

    public final void a(int i16) {
        int i17 = AnonymousClass4.f30233a[i16 - 1];
        if (i17 == 1) {
            a(true);
        } else if (i17 == 2 || i17 == 3) {
            a(false);
        }
    }

    public final void a(boolean z16) {
        this.f30221k = z16;
        if (this.f30215e == null) {
            return;
        }
        if (!h()) {
            this.f30215e.d(false);
            return;
        }
        this.f30215e.d(z16);
        if (z16 || !this.f30216f) {
            return;
        }
        a(null, null, null, null, -1);
    }

    public final void a(String str, String str2, LatLng latLng, String[] strArr, int i16) {
        M m16;
        qs qsVar;
        hg hgVar;
        qs qsVar2;
        hg hgVar2;
        tr trVar = this.f30222l;
        if (trVar == null || (m16 = trVar.e_) == 0) {
            return;
        }
        int iQ = ((VectorMap) m16).q();
        if (str != null && strArr != null && strArr.length > 0 && i16 >= 0 && iQ >= 16) {
            if (!TextUtils.isEmpty(str) && this.f30219i <= 20.0d && !this.f30216f && (hgVar2 = this.f30215e.f30440e) != null) {
                hgVar2.d().a(str).c();
            }
            TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener = this.f30223m;
            if (onIndoorStateChangeListener != null && !this.f30216f) {
                this.f30216f = true;
                onIndoorStateChangeListener.onIndoorBuildingFocused();
            }
            j();
            if (this.f30223m != null) {
                ArrayList arrayList = new ArrayList();
                for (String str3 : strArr) {
                    arrayList.add(new IndoorLevel(str3));
                }
                try {
                    IndoorBuilding indoorBuilding = this.f30217g;
                    if (indoorBuilding != null && indoorBuilding.getBuidlingId().equals(str)) {
                        if (this.f30217g.getActiveLevelIndex() == i16) {
                            return;
                        }
                    }
                } catch (Exception unused) {
                }
                IndoorBuilding indoorBuilding2 = this.f30217g;
                if ((indoorBuilding2 == null || !str.equals(indoorBuilding2.getBuidlingId())) && (hgVar = this.f30215e.f30440e) != null) {
                    hgVar.d().f31145a.a();
                    if (!TextUtils.isEmpty(str)) {
                        hgVar.d().a(str).a();
                    }
                }
                IndoorBuilding indoorBuilding3 = new IndoorBuilding(str, str2, latLng, arrayList, i16);
                this.f30217g = indoorBuilding3;
                tr trVar2 = this.f30222l;
                if (trVar2 != null && (qsVar2 = trVar2.f33614m) != null && qsVar2.f32481b) {
                    qsVar2.a(indoorBuilding3);
                }
                this.f30223m.onIndoorLevelActivated(this.f30217g);
                return;
            }
            return;
        }
        if (this.f30216f) {
            this.f30216f = false;
            this.f30217g = null;
            tr trVar3 = this.f30222l;
            if (trVar3 != null && (qsVar = trVar3.f33614m) != null) {
                qsVar.a((IndoorBuilding) null);
            }
            TencentMap.OnIndoorStateChangeListener onIndoorStateChangeListener2 = this.f30223m;
            if (onIndoorStateChangeListener2 != null) {
                onIndoorStateChangeListener2.onIndoorBuildingDeactivated();
            }
            j();
        }
    }

    @Override // com.tencent.mapsdk.internal.v.a
    public final boolean a(float f16, float f17) {
        if (this.f30224n) {
            int i16 = this.f30215e.N()[0];
            if (f17 <= v.b.a(i16)) {
                this.f30224n = false;
                this.f30215e.d(i16);
            }
            if (f16 > f17) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.v.a
    public final boolean a() {
        return this.f30224n;
    }

    private void a(String str, String str2) {
        ne neVar = this.f30215e;
        if (neVar == null) {
            return;
        }
        neVar.a(str, str2);
    }

    private int a(String str) {
        ne neVar;
        tk tkVar;
        VectorMap vectorMap = this.f30214d;
        if (vectorMap == null || (neVar = vectorMap.f33928o) == null || (tkVar = neVar.f31947i) == null) {
            return -1;
        }
        return ((Integer) tkVar.a((CallbackRunnable<tk.AnonymousClass50>) tkVar.new AnonymousClass50(str), (tk.AnonymousClass50) (-1))).intValue();
    }
}
