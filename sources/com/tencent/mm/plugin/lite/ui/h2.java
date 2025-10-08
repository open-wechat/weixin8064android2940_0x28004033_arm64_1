package com.tencent.mm.plugin.lite.ui;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class h2 implements c {

    /* renamed from: a */
    public final /* synthetic */ WxaLiteAppSheetUI f135760a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.h0 f135761b;

    public h2(WxaLiteAppSheetUI wxaLiteAppSheetUI, kotlin.jvm.internal.h0 h0Var) {
        this.f135760a = wxaLiteAppSheetUI;
        this.f135761b = h0Var;
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void a() {
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void b(float f16) {
        WxaLiteAppSheetUI wxaLiteAppSheetUI = this.f135760a;
        int i16 = (int) f16;
        int i17 = ((int) wxaLiteAppSheetUI.f135712p) - i16;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        wxaLiteAppSheetUI.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        ((ScrollableFrameLayout) this.f135761b.f292782d).setOutlineProvider(new g2(i17, displayMetrics.heightPixels));
        LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = wxaLiteAppSheetUI.f135710n;
        if (liteAppHalfScreenStatusChangeListener != null) {
            double d16 = wxaLiteAppSheetUI.f135712p;
            int i18 = ((int) d16) - i16;
            int i19 = (int) d16;
            Bundle bundle = new Bundle();
            bundle.putInt("KEY_ACTION", 15);
            bundle.putInt("KEY_CUR_HEIGHT", i18);
            bundle.putInt("BASE_HEIGHT", i19);
            liteAppHalfScreenStatusChangeListener.f134923e.send(0, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void c(a type) throws JSONException {
        String str;
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        WxaLiteAppSheetUI wxaLiteAppSheetUI = this.f135760a;
        if (iOrdinal != 0) {
            kotlin.jvm.internal.h0 h0Var = this.f135761b;
            if (iOrdinal == 1) {
                LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = wxaLiteAppSheetUI.f135710n;
                if (liteAppHalfScreenStatusChangeListener != null) {
                    liteAppHalfScreenStatusChangeListener.a(com.tencent.mm.plugin.lite.api.m.FULL_SCREEN_END);
                }
                ((ScrollableFrameLayout) h0Var.f292782d).setOutlineProvider(new e2());
            } else if (iOrdinal == 2) {
                LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener2 = wxaLiteAppSheetUI.f135710n;
                if (liteAppHalfScreenStatusChangeListener2 != null) {
                    liteAppHalfScreenStatusChangeListener2.a(com.tencent.mm.plugin.lite.api.m.OPEN_END);
                }
            } else if (iOrdinal == 3) {
                LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener3 = wxaLiteAppSheetUI.f135710n;
                if (liteAppHalfScreenStatusChangeListener3 != null) {
                    liteAppHalfScreenStatusChangeListener3.a(com.tencent.mm.plugin.lite.api.m.RESUME_HALF_SCREEN_END);
                }
                DisplayMetrics displayMetrics = new DisplayMetrics();
                wxaLiteAppSheetUI.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                int i16 = displayMetrics.heightPixels;
                double d16 = i16;
                double d17 = wxaLiteAppSheetUI.f135711o * d16;
                if (!wxaLiteAppSheetUI.f135709m) {
                    d16 = d17;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) d16);
                layoutParams.gravity = 48;
                layoutParams.topMargin = i16 - ((int) d17);
                ((ScrollableFrameLayout) h0Var.f292782d).setLayoutParams(layoutParams);
            }
        } else {
            LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener4 = wxaLiteAppSheetUI.f135710n;
            if (liteAppHalfScreenStatusChangeListener4 != null) {
                liteAppHalfScreenStatusChangeListener4.a(com.tencent.mm.plugin.lite.api.m.CLOSE_END);
            }
            wxaLiteAppSheetUI.f135708i = true;
            wxaLiteAppSheetUI.finish();
        }
        int iOrdinal2 = type.ordinal();
        if (iOrdinal2 == 0) {
            str = "onHide";
        } else if (iOrdinal2 == 1) {
            str = "onFullScreen";
        } else if (iOrdinal2 == 2) {
            str = "onShow";
        } else {
            if (iOrdinal2 != 3) {
                throw new oh5.j();
            }
            str = "onResume";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", str);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).xd(wxaLiteAppSheetUI.f135706g.f27586o, 0L, "app.halfScreen.animationEnd", jSONObject);
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void d(a type) throws JSONException {
        String str;
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        WxaLiteAppSheetUI wxaLiteAppSheetUI = this.f135760a;
        if (iOrdinal != 0) {
            kotlin.jvm.internal.h0 h0Var = this.f135761b;
            if (iOrdinal == 1) {
                LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener = wxaLiteAppSheetUI.f135710n;
                if (liteAppHalfScreenStatusChangeListener != null) {
                    liteAppHalfScreenStatusChangeListener.a(com.tencent.mm.plugin.lite.api.m.FULL_SCREEN_START);
                }
                DisplayMetrics displayMetrics = new DisplayMetrics();
                wxaLiteAppSheetUI.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                int i16 = displayMetrics.heightPixels;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, i16);
                layoutParams.gravity = 48;
                layoutParams.topMargin = i16 - ((int) wxaLiteAppSheetUI.f135712p);
                ((ScrollableFrameLayout) h0Var.f292782d).setLayoutParams(layoutParams);
            } else if (iOrdinal == 2) {
                LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener2 = wxaLiteAppSheetUI.f135710n;
                if (liteAppHalfScreenStatusChangeListener2 != null) {
                    liteAppHalfScreenStatusChangeListener2.a(com.tencent.mm.plugin.lite.api.m.OPEN_START);
                }
            } else if (iOrdinal == 3) {
                LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener3 = wxaLiteAppSheetUI.f135710n;
                if (liteAppHalfScreenStatusChangeListener3 != null) {
                    liteAppHalfScreenStatusChangeListener3.a(com.tencent.mm.plugin.lite.api.m.RESUME_HALF_SCREEN_START);
                }
                ((ScrollableFrameLayout) h0Var.f292782d).setOutlineProvider(new f2());
            }
        } else {
            LiteAppHalfScreenStatusChangeListener liteAppHalfScreenStatusChangeListener4 = wxaLiteAppSheetUI.f135710n;
            if (liteAppHalfScreenStatusChangeListener4 != null) {
                liteAppHalfScreenStatusChangeListener4.a(com.tencent.mm.plugin.lite.api.m.CLOSE_START);
            }
        }
        int iOrdinal2 = type.ordinal();
        if (iOrdinal2 == 0) {
            str = "onHide";
        } else if (iOrdinal2 == 1) {
            str = "onFullScreen";
        } else if (iOrdinal2 == 2) {
            str = "onShow";
        } else {
            if (iOrdinal2 != 3) {
                throw new oh5.j();
            }
            str = "onResume";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", str);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).xd(wxaLiteAppSheetUI.f135706g.f27586o, 0L, "app.halfScreen.animationStart", jSONObject);
    }
}
