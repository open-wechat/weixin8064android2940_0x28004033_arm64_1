package com.tencent.mm.plugin.luckymoney.f2f.ui;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.luckymoney.model.i5;
import com.tencent.mm.plugin.luckymoney.model.u4;
import com.tencent.mm.plugin.luckymoney.model.z0;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.HorizontalListViewV2;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.wallet_core.ui.r1;
import fy0.f;
import ie0.a;
import iw1.c0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import nt0.bc;
import nt0.cc;
import r53.q3;
import rg0.j1;
import tw4.e1;
import tw4.o4;
import tw4.t4;
import u13.b;
import u13.c;
import vr.b2;
import w13.d;
import w13.e;
import w13.g;
import w13.i;
import w13.j;
import w13.k;
import w13.l;
import w13.m;
import w13.n;
import w13.o;
import w13.p;
import w13.q;
import w13.r;
import w13.t;
import w13.v0;

/* loaded from: classes13.dex */
public class LuckyMoneyF2FQRCodeUI extends LuckyMoneyBaseUI implements i7 {
    public static final /* synthetic */ int A1 = 0;
    public ShuffleView A;
    public List B;
    public i1 C;
    public ViewGroup D;
    public ViewGroup E;
    public View F;
    public String G;
    public e4 H;
    public c I;

    /* renamed from: J */
    public String f136401J;
    public int K;
    public long L;
    public String M;
    public ValueAnimator N;
    public float P;
    public float Q;
    public DisplayMetrics R;
    public String S;
    public String T;
    public SensorManager U;
    public float V;
    public int[] W;

    /* renamed from: h */
    public View f136402h;

    /* renamed from: i */
    public View f136403i;

    /* renamed from: l1 */
    public Bitmap f136404l1;

    /* renamed from: m */
    public View f136405m;

    /* renamed from: n */
    public ImageView f136406n;

    /* renamed from: o */
    public TextView f136407o;

    /* renamed from: p */
    public TextView f136408p;

    /* renamed from: p0 */
    public Bitmap f136409p0;

    /* renamed from: p1 */
    public Bitmap f136410p1;

    /* renamed from: q */
    public ImageView f136411q;

    /* renamed from: q1 */
    public Bitmap f136412q1;

    /* renamed from: r */
    public TextView f136413r;

    /* renamed from: r1 */
    public Bitmap f136414r1;

    /* renamed from: s */
    public TextView f136415s;

    /* renamed from: s1 */
    public Bitmap f136416s1;

    /* renamed from: t */
    public HorizontalListViewV2 f136417t;

    /* renamed from: t1 */
    public Bitmap f136418t1;

    /* renamed from: u */
    public List f136419u;

    /* renamed from: u1 */
    public Bitmap f136420u1;

    /* renamed from: v */
    public Map f136421v;

    /* renamed from: v1 */
    public Bitmap f136422v1;

    /* renamed from: w */
    public Queue f136423w;

    /* renamed from: w1 */
    public Bitmap f136424w1;

    /* renamed from: x */
    public t f136425x;

    /* renamed from: x0 */
    public Bitmap f136426x0;

    /* renamed from: y */
    public TextView f136428y;

    /* renamed from: y0 */
    public Bitmap f136429y0;

    /* renamed from: z */
    public Button f136431z;
    public final bc X = new j(this);
    public final o4 Y = new k(this);
    public final t4 Z = new l(this);

    /* renamed from: x1 */
    public final f f136427x1 = new m(this);

    /* renamed from: y1 */
    public final f f136430y1 = new n(this);

    /* renamed from: z1 */
    public final SensorEventListener f136432z1 = new i(this);

    public static Bitmap M6(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI, int i16, int i17) {
        Resources resources = luckyMoneyF2FQRCodeUI.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI", "createBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI", "createBitmap", "(II)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return Bitmap.createScaledBitmap(bitmapDecodeResource, i17, i17, false);
    }

    public final void N6() {
        int width = this.f136417t.getWidth() - (((ArrayList) this.f136419u).size() * getResources().getDimensionPixelSize(R.dimen.g));
        if (width <= 0) {
            this.f136417t.setPadding(0, 0, 0, 0);
        } else {
            int i16 = width / 2;
            this.f136417t.setPadding(i16, 0, i16, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O6() {
        /*
            Method dump skipped, instructions count: 1124
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI.O6():void");
    }

    public final void P6() {
        if (((ArrayList) this.B).size() != this.K) {
            m2.j("LuckyMoneyF2FQRCodeUI", "shuffle cards: %d", Integer.valueOf(((ArrayList) this.B).size()), Integer.valueOf(this.K));
            ((ArrayList) this.B).clear();
            for (int i16 = 0; i16 < this.K; i16++) {
                View viewInflate = LayoutInflater.from(this).inflate(R.layout.bue, (ViewGroup) this.A, false);
                ((FrameLayout.LayoutParams) viewInflate.getLayoutParams()).gravity = 81;
                ((ArrayList) this.B).add(viewInflate);
            }
            this.A.setAllShuffleCards(this.B);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.buf;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.R = getResources().getDisplayMetrics();
        this.f136419u = new ArrayList();
        this.f136421v = new HashMap();
        this.f136423w = new LinkedList();
        this.B = new ArrayList();
        int[] iArr = new int[6];
        this.W = iArr;
        iArr[0] = iArr[0] + 1;
        this.H = new e4(new o(this), true);
        this.f136403i = findViewById(R.id.j1v);
        this.f136402h = findViewById(R.id.plt);
        this.f136415s = (TextView) findViewById(R.id.j1r);
        this.f136413r = (TextView) findViewById(R.id.j1s);
        this.V = this.f136415s.getAlpha();
        this.f136411q = (ImageView) this.f136403i.findViewById(R.id.j1q);
        this.f136417t = (HorizontalListViewV2) findViewById(R.id.j1t);
        t tVar = new t(this, null);
        this.f136425x = tVar;
        this.f136417t.setAdapter((ListAdapter) tVar);
        this.f136417t.setOnItemClickListener(new p(this));
        this.f136417t.setOnScrollStateChangedListener(new q(this));
        Button button = (Button) findViewById(R.id.j1p);
        this.f136431z = button;
        button.setOnClickListener(new r(this));
        this.f136428y = (TextView) findViewById(R.id.j1x);
        this.f136405m = findViewById(R.id.j1w);
        setBackBtn(new w13.c(this));
        setMMTitle(getString(R.string.gl3));
        addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new d(this));
        setActionbarColor(getResources().getColor(R.color.wx));
        hideActionbarLine();
        this.D = (ViewGroup) findViewById(R.id.j1k);
        this.E = (ViewGroup) findViewById(R.id.j1j);
        View viewFindViewById = findViewById(R.id.j1m);
        this.F = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI", "initQRCodeView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FQRCodeUI", "initQRCodeView", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        SensorManager sensorManager = (SensorManager) a3.f181960a.getSystemService("sensor");
        this.U = sensorManager;
        sensorManager.registerListener(this.f136432z1, sensorManager.getDefaultSensor(1), 3);
        this.I = new c(2, 3);
        ShuffleView shuffleView = (ShuffleView) findViewById(R.id.j1y);
        this.A = shuffleView;
        v0 v0Var = new v0();
        v0Var.f388396c = 4;
        v0Var.f388394a = 2;
        v0Var.f388395b = 4;
        v0Var.f388398e = 300;
        v0Var.f388397d = 0.0f;
        shuffleView.setShuffleSetting(v0Var);
        ShuffleView.E = this.R;
        this.A.setExitAnimator(ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L));
        this.A.setExitAnimatorListener(new e(this));
        this.A.setCardListener(new w13.f(this));
        HashSet hashSet = new HashSet();
        hashSet.add("touch_card.m4a");
        hashSet.add("select_card.m4a");
        for (int i16 = 1; i16 <= 8; i16++) {
            hashSet.add("music" + i16 + ".m4a");
        }
        hashSet.add("packet_received.m4a");
        hashSet.add("most_lucky.m4a");
        hashSet.add("whistle.m4a");
        c cVar = this.I;
        cVar.getClass();
        j1.e().j(new u13.a(cVar, hashSet, new WeakReference(this)));
        cVar.f368957a.setOnLoadCompleteListener(new b(cVar));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        this.N.setStartDelay(3000L);
        this.N.addUpdateListener(new g(this));
        O6();
        getWindow().addFlags(128);
        if (r1.S()) {
            getWindow().addFlags(8192);
            if (((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_revert_overlay_hidden, false) || Build.VERSION.SDK_INT < 31) {
                return;
            }
            try {
                if (u3.j.a(getContext(), "android.permission.HIDE_OVERLAY_WINDOWS") == 0) {
                    getWindow().setHideOverlayWindows(true);
                } else {
                    m2.j("LuckyMoneyF2FQRCodeUI", "no permission", null);
                    ql3.f.INSTANCE.kvStat(28867, "100");
                }
            } catch (Exception e16) {
                m2.n("LuckyMoneyF2FQRCodeUI", e16, "", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        g0.INSTANCE.c(14007, Integer.valueOf(this.W[0]), Integer.valueOf(this.W[1]), Integer.valueOf(this.W[2]), Integer.valueOf(this.W[3]), Integer.valueOf(this.W[4]), Integer.valueOf(this.W[5]));
        c cVar = this.I;
        cVar.f368960d = true;
        cVar.f368957a.release();
        getWindow().clearFlags(128);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        SensorManager sensorManager = this.U;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.f136432z1);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        doSceneProgress(new v13.e(), true);
        this.H.c(60000L, 60000L);
        ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).getClass();
        cc.f314154a.b("ffopenwxhb", this.X, true);
        addSceneEndListener(1990);
        addSceneEndListener(1987);
        addSceneEndListener(1971);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (attributes.screenBrightness < 0.85f) {
            attributes.screenBrightness = 0.85f;
            getWindow().setAttributes(attributes);
        }
        ((a15.c0) ((b2) n0.c(b2.class))).aa(this, this);
        SensorManager sensorManager = this.U;
        if (sensorManager != null) {
            sensorManager.registerListener(this.f136432z1, sensorManager.getDefaultSensor(1), 3);
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("LuckyMoneyF2FQRCodeUI", "errType: %d,errCode: %d,errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            if (x8.K0(str)) {
                return true;
            }
            e1.r(this, str, getString(R.string.yv));
            return true;
        }
        if (n1Var instanceof v13.e) {
            v13.e eVar = (v13.e) n1Var;
            if (!x8.N0(this.G, eVar.f377838f) && !this.G.equals(eVar.f377838f)) {
                ((ArrayList) this.f136419u).clear();
                ((HashMap) this.f136421v).clear();
                ((LinkedList) this.f136423w).clear();
                this.f136425x.notifyDataSetChanged();
                this.M = "";
            }
            if (!x8.K0(eVar.f377838f)) {
                this.G = eVar.f377838f;
            }
            this.f136401J = eVar.f377839g;
            this.K = eVar.f377842m;
            this.S = eVar.f377841i;
            this.T = eVar.f377840h;
            O6();
            P6();
            if (this.K == 0) {
                this.H.d();
            }
            if (((ArrayList) this.f136419u).size() != 0 || x8.K0(this.G)) {
                return true;
            }
            doSceneProgress(new i5(this.G, 5, 0, null, "v1.0"), false);
            return true;
        }
        if (n1Var instanceof v13.a) {
            this.G = "";
            this.f136401J = "";
            this.K = 0;
            ((ArrayList) this.f136419u).clear();
            this.M = "";
            this.f136425x.notifyDataSetChanged();
            O6();
            P6();
            this.H.d();
            if (!x8.K0(this.S)) {
                e1.S(this, this.S);
            }
            this.T = "";
            return true;
        }
        if (!(n1Var instanceof i5)) {
            if (!(n1Var instanceof v13.b)) {
                return true;
            }
            m2.j("LuckyMoneyF2FQRCodeUI", "onSceneEnd NetSceneF2FLuckyMoneyInvalid", null);
            v13.b bVar = (v13.b) n1Var;
            int i18 = bVar.f377810f;
            String str2 = bVar.f377811g;
            m2.j("LuckyMoneyF2FQRCodeUI", "retcode:%d", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return true;
        }
        z0 z0Var = ((i5) n1Var).f136698h;
        this.L = z0Var.f137032r;
        LinkedList linkedList = z0Var.M;
        if (linkedList == null || linkedList.size() <= 0) {
            return true;
        }
        for (int i19 = 0; i19 < linkedList.size(); i19++) {
            u4 u4Var = (u4) linkedList.get(i19);
            if (!x8.K0(u4Var.f136930i)) {
                if (!((ArrayList) this.f136419u).contains(u4Var.f136930i)) {
                    ((ArrayList) this.f136419u).add(u4Var.f136930i);
                    String str3 = u4Var.f136932n;
                    if (!x8.K0(u4Var.f136931m)) {
                        this.M = str3;
                    }
                    ((HashMap) this.f136421v).put(u4Var.f136930i, str3);
                }
            }
        }
        N6();
        this.f136425x.notifyDataSetChanged();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.H.d();
        ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).getClass();
        cc.f314154a.n("ffopenwxhb", this.X, true);
        removeSceneEndListener(1990);
        removeSceneEndListener(1987);
        removeSceneEndListener(1971);
        ((a15.c0) ((b2) n0.c(b2.class))).fa(this, this);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        m2.j("LuckyMoneyF2FQRCodeUI", "screenShot", null);
        if (this.K > 0) {
            String str2 = this.f136401J;
            m2.j("LuckyMoneyF2FQRCodeUI", "invalidQRCode", null);
            doSceneProgress(new v13.b(str2), false);
            m2.j("LuckyMoneyF2FQRCodeUI", "getQRCode", null);
            doSceneProgress(new v13.e(), false);
            O6();
            int[] iArr = this.W;
            iArr[1] = iArr[1] + 1;
            e1.r(this, getString(R.string.gl2), null);
        }
    }
}
