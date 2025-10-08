package com.tencent.mm.xwebutil;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.q1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y9;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.TPPlayerFactory;
import com.tencent.xweb.r1;
import gg5.w3;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class i extends j {

    /* renamed from: a */
    public static boolean f201468a;

    /* renamed from: b */
    public static oc0.q f201469b;

    public static void a(Context context, String str, String str2) {
        String strB = b(str2);
        q.a(str, strB);
        r1.a(str, strB);
    }

    public static String b(String str) {
        if (x8.K0(str)) {
            m2.e("XFilesReaderLogic", "getSafeRealPath filePath is empty", null);
            return str;
        }
        try {
            String strI = w6.i(str, false);
            if (x8.K0(strI)) {
                m2.e("XFilesReaderLogic", "getSafeRealPath real path is empty, use old path %s", str);
                return str;
            }
            if (strI.equals(str)) {
                m2.j("XFilesReaderLogic", "getSafeRealPath real path is the same %s", strI);
                return strI;
            }
            m2.j("XFilesReaderLogic", "getSafeRealPath from %s to %s", str, strI);
            return strI;
        } catch (Exception e16) {
            m2.e("XFilesReaderLogic", "getSafeRealPath error: %s", e16.getMessage());
            return str;
        }
    }

    public static ViewGroup c(MMActivity mMActivity, String str, ValueCallback valueCallback, boolean z16, boolean z17) throws Resources.NotFoundException {
        oc0.q qVar;
        WeakReference weakReference;
        View view;
        View viewInflate = ad.b(mMActivity.getContext()).inflate(R.layout.da2, (ViewGroup) new LinearLayout(mMActivity.getContext()), false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.pt3);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.pt5);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.pt6);
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.pt7);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.pt1);
        ImageButton imageButton2 = (ImageButton) viewInflate.findViewById(R.id.pt0);
        if (textView == null || linearLayout == null || linearLayout2 == null || imageButton == null || linearLayout3 == null || imageButton2 == null) {
            m2.e("XFilesReaderLogic", "initView can not find view", null);
            return null;
        }
        linearLayout2.setVisibility(0);
        imageButton.setVisibility(0);
        imageButton.setOnClickListener(new e(valueCallback));
        linearLayout3.setVisibility(0);
        if (z16) {
            imageButton2.setVisibility(0);
            imageButton2.setOnClickListener(new f(valueCallback));
        } else {
            imageButton2.setVisibility(8);
        }
        linearLayout.setVisibility(0);
        textView.setVisibility(0);
        textView.setText(str);
        FrameLayout frameLayout = new FrameLayout(mMActivity);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(mMActivity);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.setTag("view_tag_relative_layout");
        frameLayout.addView(relativeLayout);
        Toolbar toolbar = new Toolbar(mMActivity, null);
        toolbar.setLayoutParams(new Toolbar.LayoutParams(-1, -2));
        if (toolbar.f5356z == null) {
            toolbar.f5356z = new q1();
        }
        q1 q1Var = toolbar.f5356z;
        q1Var.f5550h = false;
        q1Var.f5547e = 0;
        q1Var.f5543a = 0;
        q1Var.f5548f = 0;
        q1Var.f5544b = 0;
        toolbar.setTag("view_tag_toolbar");
        frameLayout.addView(toolbar);
        int color = mMActivity.getResources().getColor(R.color.a07);
        if (z17) {
            linearLayout.setVisibility(8);
            textView.setVisibility(8);
            frameLayout.setBackgroundColor(-13421773);
            toolbar.setBackgroundColor(3355443);
            h(mMActivity, -13421773);
            imageButton.setImageResource(R.drawable.bub);
            imageButton2.setImageResource(R.drawable.bud);
        } else if (oj.C()) {
            frameLayout.setBackgroundColor(-15132391);
            toolbar.setBackgroundColor(color);
            h(mMActivity, color);
            imageButton.setImageResource(R.drawable.bub);
            imageButton2.setImageResource(R.drawable.bud);
        } else {
            frameLayout.setBackgroundColor(-3355444);
            toolbar.setBackgroundColor(color);
            imageButton.setImageResource(R.drawable.bu7);
            imageButton2.setImageResource(R.drawable.bu_);
        }
        if (!z17 && (qVar = f201469b) != null && (weakReference = qVar.f317775a) != null && (view = (View) weakReference.get()) != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 81;
            view.setLayoutParams(layoutParams);
            view.setTag("view_tag_bottom_bar");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/xwebutil/FileReaderLogic", "initView", "(Lcom/tencent/mm/ui/MMActivity;Ljava/lang/String;Landroid/webkit/ValueCallback;ZZ)Landroid/view/ViewGroup;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/xwebutil/FileReaderLogic", "initView", "(Lcom/tencent/mm/ui/MMActivity;Ljava/lang/String;Landroid/webkit/ValueCallback;ZZ)Landroid/view/ViewGroup;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            frameLayout.addView(view);
        }
        try {
            mMActivity.setSupportActionBar(toolbar);
        } catch (Exception e16) {
            m2.n("XFilesReaderLogic", e16, "setSupportActionBar", new Object[0]);
        }
        mMActivity.setContentView(frameLayout);
        androidx.appcompat.app.b bVarN = y45.g0.N(mMActivity.getSupportActionBar());
        if (bVarN == null) {
            return null;
        }
        bVarN.F(false);
        bVarN.B(false);
        bVarN.E(false);
        bVarN.D(true);
        bVarN.y(viewInflate);
        return frameLayout;
    }

    public static void d(Context context, String str, String str2, String str3, String str4, boolean z16, HashMap map, ValueCallback valueCallback, ValueCallback valueCallback2, boolean z17) throws Resources.NotFoundException {
        boolean z18;
        oc0.q qVar;
        String str5;
        WeakReference weakReference;
        int iApplyDimension;
        Resources resources;
        DisplayMetrics displayMetrics;
        String strG;
        Object[] objArr;
        RelativeLayout relativeLayout;
        MMActivity mMActivity;
        String str6;
        com.tencent.xweb.j jVar;
        String str7;
        ValueCallback valueCallback3;
        Object[] objArr2;
        long j16;
        String str8;
        if (map != null) {
            map.put("hide_title_bar_right_button", String.valueOf(!z17));
        }
        String strB = b(str);
        String lowerCase = str3 != null ? str3.toLowerCase() : str3;
        if (z16) {
            e(40, context, strB, str2, lowerCase, str4, false, true, map, valueCallback, valueCallback2, z17);
            return;
        }
        Intent intent = new Intent();
        com.tencent.xweb.k kVarH = com.tencent.xweb.n.h(lowerCase, true, intent);
        int intExtra = intent.getIntExtra("open_x5_from_scene", 40);
        if (kVarH.ordinal() != 1) {
            e(intExtra, context, strB, str2, lowerCase, str4, false, false, map, valueCallback, valueCallback2, z17);
            return;
        }
        if (!com.tencent.xweb.n.k(lowerCase)) {
            String str9 = lowerCase;
            boolean zV = com.tencent.xweb.c.z().v(true);
            if (!(context instanceof MMActivity)) {
                m2.e("XFilesReaderLogic", "readFileByXWeb not mmactivity, return", null);
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(-102);
                    return;
                }
                return;
            }
            MMActivity mMActivity2 = (MMActivity) context;
            ViewGroup viewGroupC = c(mMActivity2, str2, valueCallback, z17, false);
            if (viewGroupC == null) {
                m2.e("XFilesReaderLogic", "readFileByXWeb contentView is null, return", null);
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(-102);
                    return;
                }
                return;
            }
            HashMap map2 = new HashMap();
            com.tencent.xweb.c cVarZ = com.tencent.xweb.c.z();
            cVarZ.getClass();
            try {
                strG = cVarZ.g("download_when_plugin_error", cVarZ.A());
            } catch (Throwable th6) {
                w3.c("CommandCfgPlugin", "canDownloadWhenPluginError error, return defValue = true, errorMsg = " + th6.getMessage());
            }
            if (strG != null && !strG.isEmpty()) {
                z18 = Boolean.parseBoolean(strG);
                map2.put("extra_param_can_download_when_plugin_error", String.valueOf(z18));
                map2.put("extra_param_open_file_from", String.valueOf(intExtra));
                map2.put("extra_param_is_qb_installed", String.valueOf(f201468a));
                qVar = f201469b;
                if (qVar != null && (weakReference = qVar.f317775a) != null && weakReference.get() != null) {
                    oc0.q qVar2 = f201469b;
                    iApplyDimension = qVar2.f317776b + qVar2.f317777c + qVar2.f317778d;
                    resources = mMActivity2.getResources();
                    if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                        iApplyDimension = (int) TypedValue.applyDimension(1, iApplyDimension, displayMetrics);
                    }
                    map2.put("extra_param_bottom_bar_total_height_px", String.valueOf(iApplyDimension));
                }
                if (map != null && (str5 = (String) map.get("extra_param_open_file_scene")) != null && !str5.isEmpty()) {
                    map2.put("extra_param_open_file_scene", str5);
                }
                r1.c(strB, str9, str4, zV, map2, com.tencent.xweb.q1.ListView, mMActivity2, viewGroupC, new c(valueCallback), new d(valueCallback2));
                return;
            }
            w3.f("CommandCfgPlugin", "canDownloadWhenPluginError cmd is empty, return defValue = true");
            z18 = true;
            map2.put("extra_param_can_download_when_plugin_error", String.valueOf(z18));
            map2.put("extra_param_open_file_from", String.valueOf(intExtra));
            map2.put("extra_param_is_qb_installed", String.valueOf(f201468a));
            qVar = f201469b;
            if (qVar != null) {
                oc0.q qVar22 = f201469b;
                iApplyDimension = qVar22.f317776b + qVar22.f317777c + qVar22.f317778d;
                resources = mMActivity2.getResources();
                if (resources != null) {
                    iApplyDimension = (int) TypedValue.applyDimension(1, iApplyDimension, displayMetrics);
                }
                map2.put("extra_param_bottom_bar_total_height_px", String.valueOf(iApplyDimension));
            }
            if (map != null) {
                map2.put("extra_param_open_file_scene", str5);
            }
            r1.c(strB, str9, str4, zV, map2, com.tencent.xweb.q1.ListView, mMActivity2, viewGroupC, new c(valueCallback), new d(valueCallback2));
            return;
        }
        if (!(context instanceof MMActivity)) {
            m2.e("XFilesReaderLogic", "playAudioFileByXWeb not mmactivity", null);
            q.c(lowerCase, valueCallback2, -4, context, null);
            return;
        }
        MMActivity mMActivity3 = (MMActivity) context;
        ViewGroup viewGroupC2 = c(mMActivity3, str2, valueCallback, z17, true);
        if (viewGroupC2 == null) {
            m2.e("XFilesReaderLogic", "playAudioFileByXWeb contentView is null", null);
            q.c(lowerCase, valueCallback2, -4, context, null);
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("extra_param_open_file_from", String.valueOf(intExtra));
        map3.put("extra_param_is_qb_installed", String.valueOf(f201468a));
        if (map != null && (str8 = (String) map.get("extra_param_open_file_scene")) != null && !str8.isEmpty()) {
            map3.put("extra_param_open_file_scene", str8);
        }
        StringBuilder sb6 = new StringBuilder("startPlay, version: 1, token: ");
        sb6.append(str4 != null ? str4 : "null");
        sb6.append(", fileExt: ");
        sb6.append(lowerCase != null ? lowerCase : "null");
        m2.j("XFilesAudioPlayerLogic", sb6.toString(), null);
        long jM = com.tencent.xweb.n.m(strB, lowerCase);
        com.tencent.xweb.n.q(lowerCase, "XWEB");
        com.tencent.xweb.j jVar2 = new com.tencent.xweb.j(com.tencent.xweb.n.f(map3), lowerCase, jM, "XFilesAudioPlayer", -1, com.tencent.xweb.n.b(com.tencent.xweb.n.e(map3)));
        long jD = com.tencent.xweb.n.d(mMActivity3);
        long jCurrentTimeMillis = System.currentTimeMillis();
        jVar2.f204295h = jD;
        jVar2.f204302o = jCurrentTimeMillis;
        com.tencent.xweb.n.o(jVar2);
        if (q.f201492a != null) {
            m2.j("XFilesAudioPlayerLogic", "startPlay need finish pre player", null);
            r rVar = q.f201492a;
            if (rVar != null) {
                q.a(rVar.f201500f, rVar.f201498d);
            }
        }
        if (!com.tencent.xweb.n.k(lowerCase)) {
            m2.e("XFilesAudioPlayerLogic", "startPlay failed, file not support", null);
            q.c(lowerCase, valueCallback2, -7, mMActivity3, jVar2);
            return;
        }
        if (!new File(strB).exists()) {
            m2.e("XFilesAudioPlayerLogic", "startPlay failed, file not exist", null);
            q.c(lowerCase, valueCallback2, -6, mMActivity3, jVar2);
            return;
        }
        int i16 = 0;
        RelativeLayout relativeLayout2 = null;
        View view = null;
        while (i16 < viewGroupC2.getChildCount()) {
            View childAt = viewGroupC2.getChildAt(i16);
            if (childAt == null) {
                j16 = jD;
            } else {
                Object tag = childAt.getTag();
                j16 = jD;
                if (tag instanceof String) {
                    String str10 = (String) tag;
                    if ("view_tag_toolbar".equalsIgnoreCase(str10)) {
                        view = childAt;
                    } else if ("view_tag_relative_layout".equalsIgnoreCase(str10)) {
                        relativeLayout2 = (RelativeLayout) childAt;
                    }
                }
            }
            i16++;
            jD = j16;
        }
        long j17 = jD;
        if (relativeLayout2 != null) {
            objArr = null;
            relativeLayout = relativeLayout2;
        } else if (!(viewGroupC2 instanceof RelativeLayout)) {
            m2.e("XFilesAudioPlayerLogic", "startPlay failed, can not find layout", null);
            q.c(lowerCase, valueCallback2, -4, mMActivity3, jVar2);
            return;
        } else {
            relativeLayout = (RelativeLayout) viewGroupC2;
            objArr = null;
        }
        if (view == null) {
            m2.j("XFilesAudioPlayerLogic", "startPlay not set toolbar", objArr);
        }
        try {
            Context context2 = a3.f181960a;
            RelativeLayout relativeLayout3 = (RelativeLayout) ad.b(mMActivity3.getContext()).inflate(R.layout.d_x, (ViewGroup) new LinearLayout(mMActivity3.getContext()), false);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10, -1);
            layoutParams.addRule(9, -1);
            relativeLayout3.setLayoutParams(layoutParams);
            relativeLayout.addView(relativeLayout3);
            ((TextView) relativeLayout3.findViewById(R.id.ol1)).setText(str2);
            WeImageView weImageView = (WeImageView) relativeLayout3.findViewById(R.id.hka);
            weImageView.setOnClickListener(new k(str4));
            XWebAudioPlayerProgress xWebAudioPlayerProgress = (XWebAudioPlayerProgress) relativeLayout3.findViewById(R.id.p18);
            xWebAudioPlayerProgress.setProgressCallback(new l(str4));
            m mVar = new m(str4);
            eo.e eVar = new eo.e(context2);
            try {
                eo.d dVar = eVar.f222288b;
                if (dVar != null) {
                    ((eo.g) dVar).f222309c = mVar;
                }
                n nVar = new n(str4);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
                intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
                Object[] objArr3 = null;
                try {
                    m2.j("XFilesAudioPlayerLogic", "startPlay registerReceiver, activity = " + mMActivity3.hashCode() + ", receiver = " + nVar.hashCode(), null);
                    mMActivity3.registerReceiver(nVar, intentFilter);
                    com.tencent.xweb.i iVarW = com.tencent.xweb.c.z().w(lowerCase);
                    objArr3 = null;
                    m2.j("XFilesAudioPlayerLogic", "startPlay get playerStrategy = " + iVarW.name(), null);
                    ITPPlayer iTPPlayerCreateTPPlayer = TPPlayerFactory.createTPPlayer(context2);
                    p pVar = new p(str4, jVar2);
                    String str11 = lowerCase;
                    try {
                        q.f201492a = new r(mMActivity3, relativeLayout, view, relativeLayout3, weImageView, xWebAudioPlayerProgress, strB, str2, lowerCase, str4, jM, jCurrentTimeMillis, j17, iVarW, iTPPlayerCreateTPPlayer, pVar, eVar, mVar, nVar, valueCallback2);
                        str6 = "XFilesAudioPlayerLogic";
                        objArr2 = null;
                        try {
                            m2.j(str6, "startPlay tryPlayInner", null);
                            if (q.e(iTPPlayerCreateTPPlayer, strB, str11, pVar, iVarW, -1)) {
                                return;
                            }
                            m2.e(str6, "startPlay failed, tryPlayInner failed", null);
                            valueCallback3 = valueCallback2;
                            str7 = str11;
                            mMActivity = mMActivity3;
                            jVar = jVar2;
                            try {
                                q.c(str7, valueCallback3, -10, mMActivity, jVar);
                            } catch (Throwable th7) {
                                th = th7;
                                m2.e(str6, "startPlay error: " + th.getMessage(), objArr2);
                                q.d("startPlay error ", th);
                                q.c(str7, valueCallback3, -9, mMActivity, jVar);
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            valueCallback3 = valueCallback2;
                            str7 = str11;
                            mMActivity = mMActivity3;
                            jVar = jVar2;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        valueCallback3 = valueCallback2;
                        str7 = str11;
                        mMActivity = mMActivity3;
                        jVar = jVar2;
                        str6 = "XFilesAudioPlayerLogic";
                        objArr2 = null;
                        m2.e(str6, "startPlay error: " + th.getMessage(), objArr2);
                        q.d("startPlay error ", th);
                        q.c(str7, valueCallback3, -9, mMActivity, jVar);
                    }
                } catch (Throwable th10) {
                    th = th10;
                    mMActivity = mMActivity3;
                    objArr2 = objArr3;
                    str6 = "XFilesAudioPlayerLogic";
                    jVar = jVar2;
                    str7 = lowerCase;
                    valueCallback3 = valueCallback2;
                    m2.e(str6, "startPlay error: " + th.getMessage(), objArr2);
                    q.d("startPlay error ", th);
                    q.c(str7, valueCallback3, -9, mMActivity, jVar);
                }
            } catch (Throwable th11) {
                th = th11;
                mMActivity = mMActivity3;
                str6 = "XFilesAudioPlayerLogic";
                jVar = jVar2;
                str7 = lowerCase;
                objArr2 = null;
            }
        } catch (Throwable th12) {
            th = th12;
            mMActivity = mMActivity3;
            str6 = "XFilesAudioPlayerLogic";
            jVar = jVar2;
            str7 = lowerCase;
            valueCallback3 = valueCallback2;
        }
    }

    public static void e(int i16, Context context, String str, String str2, String str3, String str4, boolean z16, boolean z17, HashMap map, ValueCallback valueCallback, ValueCallback valueCallback2, boolean z18) {
        w3.f("FileReaderX5", "readFile by x5, fileExt: ".concat(str3 != null ? str3 : "null"));
        long jM = com.tencent.xweb.n.m(str, str3);
        com.tencent.xweb.n.q(str3, "X5");
        if (str3 == null || str3.isEmpty()) {
            w3.c("XFilesReaderHelper", "reportReadByX5Scene param is null");
        } else {
            String lowerCase = str3.toLowerCase();
            com.tencent.xweb.l lVarI = com.tencent.xweb.n.i(lowerCase);
            if (lVarI == null) {
                w3.b("XFilesReaderHelper", "reportReadByX5Scene idkey skip " + lowerCase);
            } else {
                String str5 = lowerCase + "," + i16;
                w3.b("XFilesReaderHelper", "reportReadByX5Scene kv key:17563, val:" + str5);
                gg5.t0.t(17563, str5);
                StringBuilder sb6 = new StringBuilder("reportReadByX5Scene idkey id:");
                int i17 = lVarI.f204312a;
                sb6.append(i17);
                sb6.append(", key:");
                sb6.append(i16);
                w3.b("XFilesReaderHelper", sb6.toString());
                gg5.t0.e(i17, i16, 1L);
            }
        }
        com.tencent.xweb.j jVar = new com.tencent.xweb.j(com.tencent.xweb.n.f(map), str3, jM, "miniqb", -1, com.tencent.xweb.n.b(i16));
        long jD = com.tencent.xweb.n.d(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        jVar.f204295h = jD;
        jVar.f204302o = jCurrentTimeMillis;
        com.tencent.xweb.n.o(jVar);
        w3.f("FileReaderX5", "readFile by x5, disable x5, fileExt: ".concat(str3 != null ? str3 : "null"));
        jVar.a(com.tencent.xweb.n.d(context), System.currentTimeMillis(), -100005, "miniqb_init_error_disable");
        com.tencent.xweb.n.p(jVar);
        if (str3 == null || str3.isEmpty()) {
            w3.c("XFilesReaderHelper", "reportX5ErrorCode param is null");
        } else {
            String lowerCase2 = str3.toLowerCase();
            com.tencent.xweb.l lVarI2 = com.tencent.xweb.n.i(lowerCase2);
            if (lVarI2 == null) {
                w3.b("XFilesReaderHelper", "reportX5ErrorCode skip " + lowerCase2);
            } else {
                String str6 = "-1," + lowerCase2 + ",-100005,x5init";
                w3.b("XFilesReaderHelper", "reportX5ErrorCode kv key:17566, val:" + str6);
                gg5.t0.t(17566, str6);
                boolean z19 = lVarI2.f204313b;
                int i18 = z19 ? 15 : 14;
                StringBuilder sb7 = new StringBuilder("reportX5ErrorCode idkey id:");
                int i19 = lVarI2.f204312a;
                sb7.append(i19);
                sb7.append(", key:");
                sb7.append(i18);
                w3.b("XFilesReaderHelper", sb7.toString());
                long j16 = i19;
                gg5.t0.e(j16, i18, 1L);
                if (i16 == 49) {
                    int i26 = z19 ? 39 : 38;
                    w3.b("XFilesReaderHelper", "reportX5ErrorCode XWeb and X5 All failed id:" + i19 + ", key:" + i26);
                    gg5.t0.e(j16, (long) i26, 1L);
                }
            }
        }
        m2.j("XFilesReaderLogic", "readFileByX5 onReceiveValue: " + ((Object) (-102)), null);
        valueCallback2.onReceiveValue(-102);
    }

    public static void f(MMActivity mMActivity, String filePath, String str, String str2, long j16, String str3, boolean z16) {
        long jL;
        m2.j("XFilesReaderLogic", "sendFileToFriend, start filePath: " + filePath, null);
        h hVar = new h(z16, j16, str3, filePath, str, str2, mMActivity);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        tx4.a aVar = new tx4.a();
        aVar.o(filePath);
        kotlin.jvm.internal.o.g(filePath, "filePath");
        if (z16) {
            i8 i8VarK = sn0.g0.U0.k(str3, j16);
            bn4.b bVar = new bn4.b();
            String strJ = i8VarK != null ? i8VarK.j() : null;
            if (strJ == null) {
                strJ = "";
            }
            bVar.fromXml(strJ);
            jL = w6.l(filePath);
            if (jL <= 0) {
                bn4.a aVar2 = (bn4.a) bVar.getCustom(bVar.f17155e + 8);
                jL = aVar2 != null ? aVar2.getLong(aVar2.f437857d + 0) : 0L;
            }
        } else {
            jL = w6.l(filePath);
        }
        bn4.b bVar2 = new bn4.b();
        String str4 = str == null ? "" : str;
        int i16 = bVar2.f437858d;
        bVar2.set(i16 + 2, str4);
        bn4.a aVar3 = new bn4.a();
        aVar3.M(str2 != null ? str2 : "");
        aVar3.set(aVar3.f437857d + 0, Long.valueOf(jL));
        bVar2.set(bVar2.f17155e + 8, aVar3);
        bVar2.set(i16 + 6, 6);
        qn4.c cVar = new qn4.c();
        cVar.r(bVar2);
        aVar.m(cVar);
        ds2.r rVarA = ds2.r.a(1);
        rVarA.f215818c = hVar;
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(mMActivity, aVar, rVarA);
    }

    public static void g(Context context, String str, String str2, int i16) {
        if (context == null || str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            m2.e("XFilesReaderLogic", "sendResult wrong param", null);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("MINIQB_OPEN_RET");
        intent.putExtra("op_type", "NOTIFY_RET");
        intent.putExtra("file_path", str);
        intent.putExtra("file_ext", str2);
        intent.putExtra("MINIQB_OPEN_RET_VAL", i16 == 0);
        intent.setPackage(a3.f181961b);
        context.sendBroadcast(intent, y9.a());
    }

    public static void h(MMActivity mMActivity, int i16) {
        try {
            Window window = mMActivity.getWindow();
            if (window == null) {
                return;
            }
            window.clearFlags(201326592);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i16);
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } catch (Exception e16) {
            m2.e("XFilesReaderLogic", "updateStatusBarToDarkMode error ", e16);
        }
    }
}
