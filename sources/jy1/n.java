package jy1;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f284653a = new n();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f284654b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f284655c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static int f284656d = -1;

    /* renamed from: e, reason: collision with root package name */
    public static int f284657e = -1;

    /* renamed from: f, reason: collision with root package name */
    public static int f284658f;

    /* renamed from: g, reason: collision with root package name */
    public static int f284659g;

    /* renamed from: h, reason: collision with root package name */
    public static int f284660h;

    /* renamed from: i, reason: collision with root package name */
    public static int f284661i;

    /* renamed from: j, reason: collision with root package name */
    public static int f284662j;

    /* renamed from: k, reason: collision with root package name */
    public static final Field f284663k;

    /* renamed from: l, reason: collision with root package name */
    public static final Method f284664l;

    /* renamed from: m, reason: collision with root package name */
    public static final Method f284665m;

    /* renamed from: n, reason: collision with root package name */
    public static final Field f284666n;

    /* renamed from: o, reason: collision with root package name */
    public static final Field f284667o;

    /* renamed from: p, reason: collision with root package name */
    public static final Field f284668p;

    /* renamed from: q, reason: collision with root package name */
    public static final Method f284669q;

    /* renamed from: r, reason: collision with root package name */
    public static final Field f284670r;

    /* renamed from: s, reason: collision with root package name */
    public static final Field f284671s;

    /* renamed from: t, reason: collision with root package name */
    public static final Field f284672t;

    /* renamed from: u, reason: collision with root package name */
    public static final Field f284673u;

    static {
        try {
            Field declaredField = pz3.a.class.getDeclaredField("info");
            f284663k = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            int i16 = nz3.p.P1;
            Method declaredMethod = nz3.p.class.getDeclaredMethod("getSnsInfo", new Class[0]);
            f284664l = declaredMethod;
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
            String str = SnsInfo.TABLEINDEXUSERNAME;
            Method declaredMethod2 = SnsInfo.class.getDeclaredMethod("getTimeLine", new Class[0]);
            f284665m = declaredMethod2;
            if (declaredMethod2 != null) {
                declaredMethod2.setAccessible(true);
            }
            Field declaredField2 = TimeLineObject.class.getDeclaredField("Id");
            f284666n = declaredField2;
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Field declaredField3 = TimeLineObject.class.getDeclaredField("UserName");
            f284667o = declaredField3;
            if (declaredField3 != null) {
                declaredField3.setAccessible(true);
            }
            Field declaredField4 = SnsInfo.class.getDeclaredField("adsnsinfo");
            f284668p = declaredField4;
            if (declaredField4 != null) {
                declaredField4.setAccessible(true);
            }
            String str2 = AdSnsInfo.TAG;
            Method declaredMethod3 = AdSnsInfo.class.getDeclaredMethod("getAdXml", new Class[0]);
            f284669q = declaredMethod3;
            if (declaredMethod3 != null) {
                declaredMethod3.setAccessible(true);
            }
            String str3 = ADXml.TAG;
            Field declaredField5 = ADXml.class.getDeclaredField("adCardActionBtnInfo");
            f284670r = declaredField5;
            if (declaredField5 != null) {
                declaredField5.setAccessible(true);
            }
            Field declaredField6 = ADXml.AdCardActionBtnInfo.class.getDeclaredField("finderUsername");
            f284671s = declaredField6;
            if (declaredField6 != null) {
                declaredField6.setAccessible(true);
            }
            Field declaredField7 = ADXml.AdCardActionBtnInfo.class.getDeclaredField("finderLiveId");
            f284672t = declaredField7;
            if (declaredField7 != null) {
                declaredField7.setAccessible(true);
            }
            Field declaredField8 = ADXml.AdCardActionBtnInfo.class.getDeclaredField("finderLiveFeedExportId");
            f284673u = declaredField8;
            if (declaredField8 == null) {
                return;
            }
            declaredField8.setAccessible(true);
        } catch (Exception e16) {
            m2.e("HABBYGE-MALI.SnsFeedMonitor", "SnsFeedMonitor, init-1, crash: " + e16.getMessage(), null);
        }
    }

    public final h65.b a(View view) {
        int[] iArr = new int[2];
        for (int i16 = 0; i16 < 2; i16++) {
            iArr[i16] = -1;
        }
        view.getLocationOnScreen(iArr);
        return h65.j.c(Integer.valueOf(Math.min(iArr[1], (int) view.getY())), Integer.valueOf(view.getHeight()));
    }

    public final void b(AppCompatActivity appCompatActivity) throws Resources.NotFoundException {
        Display defaultDisplay;
        WindowManager windowManager;
        if (appCompatActivity != null) {
            Resources resources = appCompatActivity.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", Platform.ANDROID));
            f284660h = dimensionPixelSize;
            if (dimensionPixelSize <= 0) {
                f284660h = resources.getDimensionPixelSize(R.dimen.f37211wp);
            }
        }
        if (appCompatActivity != null) {
            try {
                androidx.appcompat.app.b supportActionBar = appCompatActivity.getSupportActionBar();
                View viewJ = supportActionBar != null ? supportActionBar.j() : null;
                f284661i = viewJ != null ? viewJ.getHeight() : -1;
            } catch (Exception e16) {
                m2.n("HABBYGE-MALI.SnsFeedMonitor", e16, "initBarHeight", new Object[0]);
            }
        }
        if (appCompatActivity != null) {
            try {
                Object systemService = a3.f181960a.getSystemService("window");
                windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            } catch (Exception unused) {
                WindowManager windowManager2 = appCompatActivity.getWindowManager();
                if (windowManager2 != null) {
                    defaultDisplay = windowManager2.getDefaultDisplay();
                }
            }
            defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
            if (defaultDisplay != null) {
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i16 = point.y;
                f284659g = i16;
                int i17 = point2.y;
                f284658f = i17;
                int i18 = i17 - i16;
                f284662j = i18 > 0 ? i18 : 0;
            }
        }
        m2.j("HABBYGE-MALI.SnsFeedMonitor", "init: mScreenRealHeight=" + f284658f + ", mScreenHeight=" + f284659g + ", mStatusBarHeight=" + f284660h + ", mActionBarHeight=" + f284661i + ", virtualKeyHeight=" + f284662j, null);
    }
}
