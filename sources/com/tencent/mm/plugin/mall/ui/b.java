package com.tencent.mm.plugin.mall.ui;

import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.util.Iterator;
import wq4.nw2;

/* loaded from: classes10.dex */
public abstract class b {

    /* renamed from: a */
    public static final int f139557a = is4.a.b(a3.f181960a, 8);

    /* renamed from: b */
    public static final int f139558b = is4.a.b(a3.f181960a, 140);

    /* renamed from: c */
    public static int f139559c;

    /* renamed from: d */
    public static int f139560d;

    /* renamed from: e */
    public static int f139561e;

    /* renamed from: f */
    public static int f139562f;

    /* renamed from: g */
    public static final int f139563g;

    /* renamed from: h */
    public static float f139564h;

    static {
        is4.a.b(a3.f181960a, 85);
        f139559c = is4.a.b(a3.f181960a, 39);
        f139560d = 0;
        f139561e = 0;
        f139562f = 0;
        f139563g = 38;
        f139564h = 1.0f;
    }

    public static void a(MMActivity mMActivity, boolean z16) throws Resources.NotFoundException {
        int iL;
        Point pointH = oj.h(mMActivity);
        int i16 = pointH.x;
        int i17 = pointH.y;
        int iJ = oj.k(mMActivity) ? i17 - oj.j(mMActivity) : i17;
        if (mMActivity.getSupportActionBar() != null) {
            iL = mMActivity.getSupportActionBar().l();
            if (iL <= 0) {
                iL = mMActivity.getResources().getDimensionPixelSize(R.dimen.ay);
            }
        } else {
            iL = 0;
        }
        int iP = (iJ - iL) - oj.p(mMActivity);
        double d16 = (i17 / i16) * 1.0d;
        int i18 = f139557a;
        int i19 = d16 > 2.0d ? (iP - (i18 * 3)) / 20 : (iP - (i18 * 3)) / 17;
        f139562f = Math.max(i19 * 4, f139558b);
        f139559c = (int) (i19 * 1.5d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionGridSizeCalculator", "baseA: %s, top height: %s", Integer.valueOf(i19), Integer.valueOf(f139562f));
        f139561e = (i16 - (i18 * 2)) / 3;
        rg0.j1.i();
        Iterator it = d43.r.aa().da(((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, null)).intValue()).iterator();
        int i26 = 0;
        while (it.hasNext()) {
            MallFunction mallFunction = (MallFunction) it.next();
            if (mallFunction != null) {
                TextPaint textPaint = new TextPaint(1);
                float fQ = is4.a.q(a3.f181960a);
                f139564h = fQ;
                if (oj.M(fQ, is4.a.u(a3.f181960a)) || oj.M(f139564h, is4.a.v(a3.f181960a))) {
                    f139564h = is4.a.t(a3.f181960a);
                }
                textPaint.setTextSize(is4.a.b(a3.f181960a, 14) * f139564h);
                int height = new StaticLayout(mallFunction.f169790e, textPaint, f139561e - is4.a.h(a3.f181960a, R.dimen.cn), Layout.Alignment.ALIGN_NORMAL, 1.0f, is4.a.b(a3.f181960a, 0), true).getHeight();
                if (i26 < height) {
                    i26 = height;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionGridSizeCalculator", "maxTextHeight: %s", Integer.valueOf(i26));
        int iB = is4.a.b(a3.f181960a, 24) + is4.a.b(a3.f181960a, 35) + is4.a.b(a3.f181960a, 5) + i26 + is4.a.b(a3.f181960a, 12);
        f139560d = iB;
        int i27 = f139561e;
        if (iB < i27) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionGridSizeCalculator", "GRID_HEIGHT_SIZE_PX < GRID_Width_SIZE_PX,use GRID_Width_SIZE_PX: %s", Integer.valueOf(i27));
            f139560d = f139561e;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionGridSizeCalculator", "GRID_GAP_SIZE_PX: %s\uff0cGRID_Width_SIZE_PX:%s,MAX_GRID_HEIGHT \uff1a%s", Integer.valueOf(f139559c), Integer.valueOf(f139561e), Integer.valueOf(f139560d));
    }

    public static void b(MMActivity mMActivity, boolean z16, boolean z17) throws Resources.NotFoundException {
        if (z17) {
            a(mMActivity, z16);
            return;
        }
        a(mMActivity, z16);
        if (z16) {
            f139562f = f139562f + is4.a.b(mMActivity, f139563g) + f139557a;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionGridSizeCalculator", "calcGridSize, GRID_HEIGHT_SIZE_PX: %s, TOP_FUNC_LINE_GRID_SIZE_PX: %s", Integer.valueOf(f139560d), Integer.valueOf(f139562f));
    }

    public static void c(MMActivity mMActivity) {
        Rect rect = new Rect();
        mMActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i16 = rect.right - rect.left;
        int i17 = f139557a;
        int i18 = i17 * 11;
        int i19 = (i16 - (i18 * 4)) / 5;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionGridSizeCalculator", "screenWidth\uff0c\uff1a%s , defaultGapWidth: %s", Integer.valueOf(i16), Integer.valueOf(i18));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionGridSizeCalculator", "baseA\uff1a%s , tempGridGapSize: %s", Integer.valueOf(i17), Integer.valueOf(i19));
        if (i19 >= i17) {
            f139559c = i19;
            f139561e = i18;
        } else {
            f139559c = i17;
            f139561e = (i16 - (i17 * 5)) / 4;
        }
        rg0.j1.i();
        int i26 = 0;
        Iterator it = sf4.d.b(((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue()).iterator();
        while (it.hasNext()) {
            nw2 nw2Var = (nw2) it.next();
            if (nw2Var != null) {
                TextPaint textPaint = new TextPaint(1);
                float fQ = is4.a.q(a3.f181960a);
                f139564h = fQ;
                if (oj.M(fQ, is4.a.u(a3.f181960a)) || oj.M(f139564h, is4.a.v(a3.f181960a))) {
                    f139564h = is4.a.t(a3.f181960a);
                }
                textPaint.setTextSize(is4.a.b(a3.f181960a, 14) * f139564h);
                int height = new StaticLayout(nw2Var.f406084d.f404402e, textPaint, f139561e, Layout.Alignment.ALIGN_NORMAL, 1.0f, is4.a.b(a3.f181960a, 6), true).getHeight();
                if (!x8.K0(nw2Var.f406090m)) {
                    textPaint.setTextSize(is4.a.b(a3.f181960a, 10) * f139564h);
                    height = height + new StaticLayout(nw2Var.f406090m, textPaint, f139561e, Layout.Alignment.ALIGN_NORMAL, 1.0f, is4.a.b(a3.f181960a, 6), true).getHeight() + is4.a.b(a3.f181960a, 1);
                }
                if (i26 < height) {
                    i26 = height;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionGridSizeCalculator", "maxTextHeight: %s", Integer.valueOf(i26));
        int iB = is4.a.b(a3.f181960a, 12);
        int iB2 = is4.a.b(a3.f181960a, 32) + iB + is4.a.b(a3.f181960a, 10) + i26 + iB;
        f139560d = iB2;
        int i27 = f139561e;
        if (iB2 < i27) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionGridSizeCalculator", "GRID_HEIGHT_SIZE_PX < GRID_Width_SIZE_PX,use GRID_Width_SIZE_PX: %s", Integer.valueOf(i27));
            f139560d = f139561e;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FunctionGridSizeCalculator", "GRID_GAP_SIZE_PX: %s\uff0cGRID_Width_SIZE_PX:%s,MAX_GRID_HEIGHT \uff1a%s", Integer.valueOf(f139559c), Integer.valueOf(f139561e), Integer.valueOf(f139560d));
    }
}
