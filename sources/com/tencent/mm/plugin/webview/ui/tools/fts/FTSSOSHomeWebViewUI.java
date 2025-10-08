package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.TextKeyListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ChatImageWebSearchActionStruct;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.websearch.widget.SOSEditTextView;
import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import com.tencent.mm.repairer.config.search.RepairerConfigVoiceSearchNewStyle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ok;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.x7;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.w8;

/* loaded from: classes13.dex */
public class FTSSOSHomeWebViewUI extends BaseSOSWebViewUI implements q35.k {

    /* renamed from: y5 */
    public static final /* synthetic */ int f174244y5 = 0;
    public View H4;
    public View I4;
    public View J4;
    public View K4;
    public TextView L4;
    public e5 M4;
    public h5 N4;
    public j5 O4;
    public View R4;
    public View S4;
    public View T4;
    public boolean U4;
    public l3 V4;
    public q2 X4;
    public int Y4;

    /* renamed from: b5 */
    public String f174246b5;

    /* renamed from: c5 */
    public boolean f174247c5;

    /* renamed from: d5 */
    public boolean f174248d5;

    /* renamed from: e5 */
    public boolean f174249e5;

    /* renamed from: f5 */
    public int f174250f5;

    /* renamed from: g5 */
    public View f174251g5;

    /* renamed from: j5 */
    public boolean f174254j5;
    public float P4 = 0.0f;
    public float Q4 = 0.0f;
    public int W4 = 0;
    public int Z4 = 0;

    /* renamed from: a5 */
    public String f174245a5 = "";

    /* renamed from: h5 */
    public int f174252h5 = 0;

    /* renamed from: i5 */
    public String f174253i5 = "";

    /* renamed from: k5 */
    public k2 f174255k5 = k2.None;

    /* renamed from: l5 */
    public k2 f174256l5 = k2.Back;

    /* renamed from: m5 */
    public boolean f174257m5 = false;

    /* renamed from: n5 */
    public boolean f174258n5 = false;

    /* renamed from: o5 */
    public boolean f174259o5 = false;

    /* renamed from: p5 */
    public boolean f174260p5 = true;

    /* renamed from: q5 */
    public final androidx.lifecycle.k0 f174261q5 = new w1(this);

    /* renamed from: r5 */
    public final com.tencent.mm.sdk.platformtools.q3 f174262r5 = new b2(this);

    /* renamed from: s5 */
    public ObjectAnimator f174263s5 = null;

    /* renamed from: t5 */
    public final y4 f174264t5 = new r1(this);

    /* renamed from: u5 */
    public final y4 f174265u5 = new s1(this);

    /* renamed from: v5 */
    public final y4 f174266v5 = new t1(this);

    /* renamed from: w5 */
    public boolean f174267w5 = true;

    /* renamed from: x5 */
    public final View.OnClickListener f174268x5 = new x1(this);

    public static void da(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI, z4 z4Var) {
        fTSSOSHomeWebViewUI.O4.f174334q = z4Var;
        fTSSOSHomeWebViewUI.N4.f174334q = z4Var;
        fTSSOSHomeWebViewUI.M4.f174334q = z4Var;
    }

    public static void ea(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        fTSSOSHomeWebViewUI.getClass();
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zA = pp4.u.a(fTSSOSHomeWebViewUI, "android.permission.RECORD_AUDIO", 80, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "summerper checkPermission checkmicrophone[%s], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), fTSSOSHomeWebViewUI);
        if (zA) {
            Intent intent = new Intent();
            intent.putExtra("sessionId", fTSSOSHomeWebViewUI.f174290r3);
            intent.putExtra("subSessionId", fTSSOSHomeWebViewUI.f174291s3);
            intent.putExtra("key_scene", fTSSOSHomeWebViewUI.K3);
            intent.putExtra("key_is_nav_voice", fTSSOSHomeWebViewUI.E9() ? 1 : 2);
            oq4.l.v(fTSSOSHomeWebViewUI, ".ui.websearch.WebSearchVoiceUI", intent, 1);
            fTSSOSHomeWebViewUI.overridePendingTransition(0, 0);
        }
    }

    public static void fa(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        fTSSOSHomeWebViewUI.Z4--;
        fTSSOSHomeWebViewUI.wa(true);
        boolean z16 = fTSSOSHomeWebViewUI.C4;
        if (!z16) {
            z4 z4Var = fTSSOSHomeWebViewUI.M4.f174334q;
            z4 z4Var2 = z4.Search;
            boolean z17 = z4Var == z4Var2;
            Object[] objArr = new Object[4];
            objArr[0] = Boolean.valueOf(z16);
            objArr[1] = Boolean.valueOf(z17);
            z4 z4Var3 = fTSSOSHomeWebViewUI.M4.f174334q;
            objArr[2] = z4Var3;
            objArr[3] = Boolean.valueOf(z4Var3 == z4Var2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "updateSearchBarStatus, needSosEditTextToBeTouchOnly = %s, isSearchState = %s, state = %s, state = %s.", objArr);
            z4 z4Var4 = z4.Init;
            if (z17) {
                fTSSOSHomeWebViewUI.oa();
            } else if (fTSSOSHomeWebViewUI.f174200z4 && fTSSOSHomeWebViewUI.M4.f174334q == z4Var4) {
                fTSSOSHomeWebViewUI.va(0);
                View view = fTSSOSHomeWebViewUI.f174191q4;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "searchBarShowDefault", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "searchBarShowDefault", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view2 = fTSSOSHomeWebViewUI.f174191q4;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "searchBarShowDefault", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "searchBarShowDefault", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    int i16 = fTSSOSHomeWebViewUI.f174296x3;
                    if (i16 == 1) {
                        fTSSOSHomeWebViewUI.f174191q4.setBackgroundDrawable(fTSSOSHomeWebViewUI.getResources().getDrawable(R.drawable.d3v));
                    } else if (i16 == 2) {
                        fTSSOSHomeWebViewUI.f174191q4.setBackgroundDrawable(fTSSOSHomeWebViewUI.getResources().getDrawable(R.drawable.d3w));
                    } else {
                        fTSSOSHomeWebViewUI.f174191q4.setBackgroundDrawable(fTSSOSHomeWebViewUI.getResources().getDrawable(R.drawable.b3a));
                    }
                }
                fTSSOSHomeWebViewUI.f174193s4.setCommonRightBtnForceHide(false);
                fTSSOSHomeWebViewUI.f174193s4.setCommonRightImageButtonVisibile(0);
                fTSSOSHomeWebViewUI.f174193s4.setSearchIconGone(8);
            }
            if (fTSSOSHomeWebViewUI.M4.f174334q == z4Var4) {
                fTSSOSHomeWebViewUI.f174258n5 = false;
            }
        }
        fTSSOSHomeWebViewUI.ma();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, y45.g2
    public void B3(int i16, int i17, int i18, int i19) {
        super.B3(i16, i17, i18, i19);
        MMWebView mMWebView = this.f173760g;
        if (mMWebView == null) {
            return;
        }
        int iMin = Math.min(i17, Math.max(is4.a.b(this, mMWebView.getContentHeight()) - this.f173760g.getHeight(), 0));
        e5 e5Var = this.M4;
        int i26 = this.f174252h5;
        e5Var.f174332o[0][0] = i26 - iMin;
        this.N4.f174332o[0][0] = i26 - iMin;
        this.O4.f174332o[0][0] = i26 - iMin;
        if (!this.X4.r()) {
            float f16 = -iMin;
            this.H4.setTranslationY(f16);
            this.f174189o4.setTranslationY(f16);
        }
        if (i17 != 0) {
            this.f174193s4.d();
            hideVKB();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void E7(int i16, Bundle bundle) {
        String string;
        View view;
        super.E7(i16, bundle);
        if (i16 == 119) {
            this.X4.k(8);
        }
        if (i16 == 122) {
            this.X4.k(10);
            return;
        }
        if (i16 == 136) {
            bundle.getString("fts_key_new_query", "");
            this.X4.k(13);
            return;
        }
        if (i16 == 161) {
            boolean z16 = bundle.getBoolean("fts_key_interactivepopgesture_enabled", true);
            this.f174260p5 = z16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "set controlBackPressEnable = %s", Boolean.valueOf(z16));
            return;
        }
        switch (i16) {
            case 154:
                String string2 = bundle.getString("fts_key_data", "exit");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "handleFTSAction, action = " + string2, null);
                boolean zEquals = TextUtils.equals("resignControl", string2);
                k2 k2Var = k2.None;
                if (zEquals) {
                    this.f174254j5 = false;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "AC_ON_NAV_CONTROL, forceBackType = " + this.f174255k5, null);
                    if (this.f174255k5 != k2Var) {
                        na();
                    }
                    this.f174255k5 = k2Var;
                } else if (TextUtils.equals("controlExit", string2)) {
                    String string3 = bundle.getString("fts_key_leftBar_button_type", "");
                    this.f174254j5 = true;
                    if (TextUtils.equals("exit", string3)) {
                        k2 k2Var2 = k2.cancel;
                        this.f174255k5 = k2Var2;
                        ra(k2Var2);
                    } else if (TextUtils.equals("back", string3)) {
                        k2 k2Var3 = k2.Back;
                        this.f174255k5 = k2Var3;
                        ra(k2Var3);
                    } else {
                        this.f174255k5 = k2Var;
                    }
                } else if (TextUtils.equals("exit", string2)) {
                    this.f174254j5 = false;
                    this.f174255k5 = k2Var;
                    boolean zK0 = x8.K0(this.O3);
                    HashMap map = this.f174203b4;
                    if (zK0) {
                        map.put("query", N9());
                    } else {
                        map.put("query", this.O3);
                    }
                    map.put("exittype", "3");
                    V9();
                } else if (TextUtils.equals("configNavBar", string2)) {
                    String string4 = bundle.getString("recommendSearchQuery", "");
                    int i17 = bundle.getInt("key_back_btn_type", 0);
                    if (i17 == 1) {
                        if (oj.C()) {
                            this.f174198x4.setImageDrawable(gk.e(this, R.raw.icons_outlined_close, -1));
                        } else {
                            this.f174198x4.setImageDrawable(gk.e(this, R.raw.icons_outlined_close, -16777216));
                        }
                    } else if (i17 == 2) {
                        this.f174198x4.setVisibility(8);
                        this.Y4 = 0;
                    } else if (i17 == 3) {
                        if (oj.C()) {
                            this.f174198x4.setImageDrawable(gk.e(this, R.raw.actionbar_icon_dark_back, -1));
                        } else {
                            this.f174198x4.setImageDrawable(gk.e(this, R.raw.actionbar_icon_dark_back, -16777216));
                        }
                    }
                    if (bundle.getInt("key_share_btn_type", 0) == 1) {
                        this.f174199y4.setVisibility(0);
                        this.f174199y4.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI$$f
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i18 = FTSSOSHomeWebViewUI.f174244y5;
                                final FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174275d;
                                fTSSOSHomeWebViewUI.getClass();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(view2);
                                Object[] array = arrayList.toArray();
                                arrayList.clear();
                                ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", fTSSOSHomeWebViewUI, array);
                                Intent intent = new Intent();
                                try {
                                    if (fTSSOSHomeWebViewUI.f173806x0 != null) {
                                        fTSSOSHomeWebViewUI.b9(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI$$g
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i19 = FTSSOSHomeWebViewUI.f174244y5;
                                                fTSSOSHomeWebViewUI.f173806x0.i0();
                                            }
                                        });
                                    }
                                    intent.putExtra("Retr_Msg_content", fTSSOSHomeWebViewUI.L4.getText().toString());
                                    intent.putExtra("Retr_Msg_Type", 4);
                                    oq4.l.v(fTSSOSHomeWebViewUI, ".ui.transmit.MsgRetransmitUI", intent, 2);
                                } catch (Exception e16) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "share failed for " + e16, null);
                                }
                                ie0.a.h(fTSSOSHomeWebViewUI, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                            }
                        });
                    }
                    String string5 = bundle.getString("key_search_bar_text_color");
                    if ("placeholderColor".equals(string5)) {
                        this.f174193s4.setTextColor(getResources().getColor(R.color.tk));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "handleFTSAction, searchBarTextColor = %s.", string5);
                    if (bundle.getBoolean("key_search_hide_nav_bottom_line") && (view = this.f174192r4) != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    boolean z17 = bundle.getBoolean("ftsneedkeyboard", false);
                    int i18 = bundle.getInt("hideSearchInput", 0);
                    if (i18 != 0) {
                        if (i18 == 1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "first enter, hideSearchBarType = " + i18 + ", isHideSearchInput = " + this.f174247c5, null);
                            this.f174247c5 = true;
                            View view2 = this.f174189o4;
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList2.add(8);
                            Collections.reverse(arrayList2);
                            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            if (!this.f174248d5) {
                                View view3 = this.R4;
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(0);
                                Collections.reverse(arrayList3);
                                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                                ie0.a.f(view3, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                            if (getIntent().hasExtra("customize_status_bar_color")) {
                                this.S4.setBackgroundColor(this.P1);
                                if (getIntent().hasExtra("status_bar_style")) {
                                    C8(this.P1, "black".equals(this.Q1));
                                }
                            }
                            this.L4.setVisibility(0);
                            String stringExtra = getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                            if (x8.K0(stringExtra)) {
                                stringExtra = getString(R.string.cg4);
                            }
                            this.L4.setText(stringExtra);
                            View view4 = this.S4;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(0);
                            Collections.reverse(arrayList4);
                            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                            ie0.a.f(view4, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            getIntent().putExtra("hideSearchInput", this.f174247c5);
                        } else if (i18 == 2 && (this.C4 || !z17)) {
                            this.f174247c5 = false;
                            View view5 = this.f174189o4;
                            ArrayList arrayList5 = new ArrayList();
                            ThreadLocal threadLocal3 = je0.c.f279565a;
                            arrayList5.add(0);
                            Collections.reverse(arrayList5);
                            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                            ie0.a.f(view5, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            this.f174198x4.setVisibility(0);
                            this.L4.setVisibility(8);
                            View view6 = this.S4;
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(8);
                            Collections.reverse(arrayList6);
                            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                            ie0.a.f(view6, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            getIntent().putExtra("hideSearchInput", this.f174247c5);
                        } else if (!this.C4) {
                            this.f174247c5 = false;
                            View view7 = this.f174189o4;
                            ArrayList arrayList7 = new ArrayList();
                            ThreadLocal threadLocal4 = je0.c.f279565a;
                            arrayList7.add(0);
                            Collections.reverse(arrayList7);
                            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                            ie0.a.f(view7, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            this.f174198x4.setVisibility(0);
                            this.L4.setVisibility(8);
                            this.f174193s4.m();
                            this.f174193s4.r();
                            View view8 = this.S4;
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(8);
                            Collections.reverse(arrayList8);
                            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                            ie0.a.f(view8, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "handleFTSAction", "(ILandroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            getIntent().putExtra("hideSearchInput", this.f174247c5);
                        }
                    }
                    if (this.f174247c5) {
                        string = bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        if (!x8.K0(string)) {
                            this.L4.setText(string);
                        }
                    } else {
                        if (z17) {
                            getContentView().postDelayed(new u1(this), 128L);
                        }
                        string = "";
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "backButtonType = " + i17 + ", pageTitle = " + string + ", hideSearchBarType = " + i18 + ", ftsNeedKeyBoard = " + z17, null);
                    if (x8.K0(string4)) {
                        this.f174193s4.setRecommendSearchHint("");
                        this.f174193s4.setHint(M9());
                    } else {
                        this.f174193s4.setRecommendSearchHint(string4);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "AC_ON_NAV_CONTROL mIsExitControl:%b, lastClickType:%s", Boolean.valueOf(this.f174254j5), this.f174256l5);
                break;
            case 155:
                int i19 = bundle.getInt("fts_key_data");
                int i26 = bundle.getInt("fts_key_cache");
                View view9 = this.K4;
                if (view9 != null) {
                    view9.post(new v1(this, i19, i26));
                    break;
                }
                break;
            case 156:
                View view10 = this.K4;
                if (view10 != null) {
                    view10.post(new y1(this));
                    break;
                }
                break;
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public boolean E9() {
        q2 q2Var = this.X4;
        if (q2Var == null) {
            return false;
        }
        return q2Var.r();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, q35.m
    public boolean G0() {
        ArrayList<String> stringArrayListExtra;
        int intExtra = getIntent().getIntExtra(com.tencent.mm.ui.x2.f199145n, 0);
        if (intExtra != 0 && (stringArrayListExtra = getIntent().getStringArrayListExtra(com.tencent.mm.ui.x2.f199146o)) != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(intExtra, stringArrayListExtra);
        }
        ia(true);
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void H9(String str) {
        SOSEditTextView sOSEditTextView = this.f174193s4;
        if (sOSEditTextView != null) {
            sOSEditTextView.o(str, null, q35.n.UserInput, false, true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int J6() {
        boolean z16 = false;
        if (getIntent() != null && getIntent().getBooleanExtra("ftsInitToSearch", false)) {
            z16 = true;
        }
        this.f174194t4 = z16;
        if (!eo.h.c(23)) {
            return getActionbarColor();
        }
        qt4.d.f();
        if (this.f174194t4) {
            return -1;
        }
        return getResources().getColor(R.color.aac);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public boolean K9() {
        return (!E9() || this.M4.f174335r || this.N4.f174335r || this.O4.f174335r) ? false : true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public String M9() {
        return !x8.K0(this.Y3) ? this.Y3 : this.X3 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.y8) : ga(this.N3);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public int O9() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public String P9() {
        return "";
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, q35.m
    public void R1(boolean z16) {
        q2 q2Var = this.X4;
        if (q2Var == null) {
            return;
        }
        if (q2Var.r()) {
            super.R1(z16);
        }
        if (this.C4) {
            return;
        }
        this.X4.k(5);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public void S9(List list) {
        if (this.C4) {
            return;
        }
        if (!this.f174258n5 && list.size() == 1) {
            this.f174258n5 = true;
            this.f174193s4.setCancelBtnForceHide(true);
            this.f174193s4.setSearchBarCancelTextContainerVisibile(8);
        } else if (list.size() > 1) {
            this.f174193s4.setCancelBtnForceHide(false);
            this.f174193s4.setSearchBarCancelTextContainerVisibile(0);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public void U9() {
        SOSEditTextView sOSEditTextView;
        int i16;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f174262r5;
        q3Var.removeMessages(101);
        q3Var.sendEmptyMessageDelayed(101, 500L);
        q1 q1Var = new q1(this);
        List list = this.A4;
        boolean z16 = false;
        f0 f0Var = (list == null || ((ArrayList) list).size() <= 0) ? null : (f0) ((ArrayList) this.A4).get(0);
        if (f0Var != null && (sOSEditTextView = this.f174193s4) != null && (((i16 = this.B4) == 3 || i16 == 6) && sOSEditTextView.getEditText() != null)) {
            ((ArrayList) this.A4).remove(0);
            this.f174193s4.n(f0Var.f174384b, f0Var.f174385c);
            q1Var.run();
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "needHideSuggestionFrist = %s", Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        boolean z17 = this.f174254j5;
        k2 k2Var = k2.Back;
        if (z17 && ha(k2Var)) {
            return;
        }
        if (T9() || !ha(k2Var)) {
            super.U9();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public void V9() {
        if (this.Z4 <= 0 && !ha(k2.cancel)) {
            super.V9();
            this.f173760g.scrollTo(0, 0);
            sa(0);
            this.f174193s4.g();
            this.f174193s4.setHint(M9());
            this.X4.k(2);
            this.f174189o4.setBackgroundResource(R.drawable.b3_);
            ua(8);
            View view = this.I4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "onClickCancelBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "onClickCancelBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15521, Integer.valueOf(this.K3), 1, this.f174193s4.getInEditTextQuery(), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(this.N3));
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public void W9() {
        this.X4.k(11);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public void X9() {
        wa(true);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public void Y9() {
        this.f174193s4.setHint(ga(this.N3));
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public void Z9() {
        super.Z9();
        wa(true);
        int i16 = this.K3;
        if (i16 == 67 || i16 == 81 || i16 == 100) {
            ka(10, getIntent().getStringExtra("sessionId"), this.K3);
        }
    }

    @Override // q35.k
    public boolean a4(View view) {
        la("3");
        ia(false);
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI
    public void aa() {
        super.aa();
        int i16 = this.K3;
        if (i16 == 67 || i16 == 81 || i16 == 100) {
            ka(9, getIntent().getStringExtra("sessionId"), this.K3);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void c8(int i16) {
        MMWebView mMWebView = this.f173760g;
        if (mMWebView == null || mMWebView.getSettings() == null) {
            return;
        }
        getContext().getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0);
        float fB = js4.b.b(getContext());
        if (fB >= is4.a.v(getContext())) {
            this.f173760g.getSettings().O(140);
            return;
        }
        if (fB >= is4.a.u(getContext())) {
            this.f173760g.getSettings().O(140);
            return;
        }
        if (fB >= is4.a.t(getContext())) {
            this.f173760g.getSettings().O(140);
            return;
        }
        if (fB >= is4.a.s(getContext())) {
            this.f173760g.getSettings().O(130);
            return;
        }
        if (fB >= is4.a.z(getContext())) {
            this.f173760g.getSettings().O(120);
            return;
        }
        if (fB >= is4.a.w(getContext())) {
            this.f173760g.getSettings().O(110);
            return;
        }
        is4.a.x(getContext());
        if (fB >= 1.0f) {
            this.f173760g.getSettings().O(100);
        } else if (fB >= is4.a.y(getContext())) {
            this.f173760g.getSettings().O(90);
        } else {
            this.f173760g.getSettings().O(80);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI
    public gj4.m e9() {
        return this.f173806x0;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI
    public Map f9() {
        HashMap map = new HashMap();
        if (this.R4 == null) {
            return map;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "getOnUiInitParams", null);
        map.put("nativeHeight", 0);
        try {
            Bundle bundleMa = this.B1.ma(7, null);
            String string = bundleMa == null ? "" : bundleMa.getString("data");
            if (!TextUtils.isEmpty(string)) {
                map.put("operationData", string);
            }
            Object obj = i9().get("pRequestId");
            if (obj != null) {
                Bundle bundle = new Bundle();
                bundle.putString("reqId", (String) obj);
                Bundle bundleMa2 = this.B1.ma(8, bundle);
                if (bundleMa2 != null) {
                    String string2 = bundleMa2.getString("data");
                    if (!TextUtils.isEmpty(string2)) {
                        map.put("preGetData", string2);
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", e16, "", new Object[0]);
        }
        String stringExtra = getIntent().getStringExtra("first_page_result");
        map.put("cachePageResult", TextUtils.isEmpty(stringExtra) ? "" : stringExtra);
        return map;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() throws JSONException {
        super.finish();
        int i16 = this.K3;
        if (i16 == 67 || i16 == 81 || i16 == 83 || i16 == 100) {
            ka(11, getIntent().getStringExtra("sessionId"), this.K3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String ga(int r4) {
        /*
            r3 = this;
            r0 = 1
            if (r4 == r0) goto L59
            r1 = 2
            if (r4 == r1) goto L55
            r1 = 8
            if (r4 == r1) goto L51
            r1 = 16
            if (r4 == r1) goto L4d
            r1 = 64
            if (r4 == r1) goto L49
            r1 = 128(0x80, float:1.8E-43)
            if (r4 == r1) goto L45
            r1 = 256(0x100, float:3.59E-43)
            if (r4 == r1) goto L41
            r1 = 384(0x180, float:5.38E-43)
            if (r4 == r1) goto L41
            r1 = 512(0x200, float:7.17E-43)
            if (r4 == r1) goto L3d
            r1 = 1024(0x400, float:1.435E-42)
            if (r4 == r1) goto L39
            r1 = 262208(0x40040, float:3.67432E-40)
            if (r4 == r1) goto L49
            r1 = 51
            if (r4 == r1) goto L59
            r1 = 52
            if (r4 == r1) goto L35
            r4 = -1
            goto L5c
        L35:
            r4 = 2131775064(0x7f104e58, float:1.9181562E38)
            goto L5c
        L39:
            r4 = 2131768699(0x7f10357b, float:1.9168652E38)
            goto L5c
        L3d:
            r4 = 2131768698(0x7f10357a, float:1.916865E38)
            goto L5c
        L41:
            r4 = 2131768687(0x7f10356f, float:1.9168627E38)
            goto L5c
        L45:
            r4 = 2131768688(0x7f103570, float:1.916863E38)
            goto L5c
        L49:
            r4 = 2131755637(0x7f100275, float:1.9142159E38)
            goto L5c
        L4d:
            r4 = 2131768700(0x7f10357c, float:1.9168654E38)
            goto L5c
        L51:
            r4 = 2131780466(0x7f106372, float:1.9192518E38)
            goto L5c
        L55:
            r4 = 2131775062(0x7f104e56, float:1.9181557E38)
            goto L5c
        L59:
            r4 = 2131775063(0x7f104e57, float:1.918156E38)
        L5c:
            int r1 = r3.K3
            r2 = 36
            if (r1 != r2) goto L63
            goto L64
        L63:
            r0 = 0
        L64:
            if (r0 != 0) goto L6a
            r0 = 53
            if (r1 != r0) goto L6d
        L6a:
            r4 = 2131775100(0x7f104e7c, float:1.9181635E38)
        L6d:
            r0 = 179(0xb3, float:2.51E-43)
            if (r1 != r0) goto L74
            r4 = 2131775079(0x7f104e67, float:1.9181592E38)
        L74:
            r0 = 2131775061(0x7f104e55, float:1.9181555E38)
            if (r4 >= 0) goto L94
            java.lang.String r4 = r3.f174253i5
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 != 0) goto L8c
            java.lang.String r4 = r3.f174253i5
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r4 = r3.getString(r0, r4)
            return r4
        L8c:
            r4 = 2131775080(0x7f104e68, float:1.9181594E38)
            java.lang.String r4 = r3.getString(r4)
            return r4
        L94:
            java.lang.String r4 = r3.getString(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r4 = r3.getString(r0, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI.ga(int):java.lang.String");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        int i16 = this.f174296x3;
        return i16 == 1 ? R.layout.ecl : i16 == 2 ? R.layout.ecm : R.layout.cv8;
    }

    public final boolean ha(k2 k2Var) {
        gj4.m mVar;
        boolean z16;
        k2 k2Var2 = this.f174255k5;
        if (k2Var2 != k2.None) {
            na();
            k2Var = k2Var2;
        }
        if (this.f174257m5) {
            ja();
            View view = this.K4;
            if (view != null) {
                view.post(new y1(this));
            }
        }
        if (this.f174254j5 && (mVar = this.f173806x0) != null) {
            if (mVar.f247431i) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onClientNavAction success, ready", null);
                HashMap map = new HashMap();
                map.put("action", "willExitSearch");
                com.tencent.mm.sdk.platformtools.x3.h(new gj4.a1(mVar, gj4.x2.c("onClientNavAction", map, mVar.f247439q, mVar.f247440r)));
                z16 = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onClientNavAction fail, not ready", null);
                z16 = false;
            }
            if (z16) {
                this.f174256l5 = k2Var;
                return true;
            }
        }
        if (k2Var == k2.Back) {
            T9();
        }
        return false;
    }

    public boolean ia(boolean z16) {
        if (!this.F4) {
            return true;
        }
        this.f174193s4.u(false);
        this.X4.k(0);
        ca(z16);
        return true;
    }

    public final void ja() {
        gj4.m mVar = this.f173806x0;
        if (mVar != null) {
            if (!mVar.f247431i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onNavBarShadowManuallyHidden fail, not ready", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onNavBarShadowManuallyHidden success, ready", null);
                com.tencent.mm.sdk.platformtools.x3.h(new gj4.b1(mVar, gj4.x2.c("onNavBarShadowManuallyHidden", new HashMap(), mVar.f247439q, mVar.f247440r)));
            }
        }
    }

    public final void ka(int i16, String str, int i17) {
        ChatImageWebSearchActionStruct chatImageWebSearchActionStruct = new ChatImageWebSearchActionStruct();
        chatImageWebSearchActionStruct.f52908e = i16;
        chatImageWebSearchActionStruct.f52909f = 0;
        chatImageWebSearchActionStruct.t(str);
        chatImageWebSearchActionStruct.f52910g = i17;
        chatImageWebSearchActionStruct.f52916m = System.currentTimeMillis();
        chatImageWebSearchActionStruct.k();
    }

    public final void la(String str) {
        TextView textView = this.L4;
        if (textView != null && textView.getVisibility() == 0 && !x8.J0(this.L4.getText())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "reportAction25147, show hide searchtitle.", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("stack = ");
        boolean z16 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", sb6.toString(), null);
        String string = com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getString("sos_fts_search_data_tmp", "");
        JSONObject jSONObject = new JSONObject();
        if (!x8.K0(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (Exception unused) {
            }
        }
        String strOptString = jSONObject.optString("requestId");
        this.U3 = jSONObject.optInt("type");
        String strOptString2 = jSONObject.optString("url");
        this.W3 = jSONObject.optString("parentSearchID");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "requestId = %s, type = %s, searchData = %s, rawUrl = %s.", strOptString, Long.valueOf(this.U3), jSONObject.toString(), strOptString2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "reportAction25147 searchData = %s, searchDataTmp = %s, mapRawUrl= %s.", jSONObject, string, this.W3);
        BaseSOSWebViewUI.L9(this.f174290r3, this.f174245a5, strOptString, 2, this.K3, 2, str, this.U3, this.W3);
    }

    public final void ma() {
        TextView textView = this.L4;
        if (textView != null && textView.getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "reportExpose, show hide searchtitle.", null);
        } else {
            if (this.f174259o5) {
                return;
            }
            this.f174259o5 = true;
            this.f174262r5.postDelayed(new j2(this), 1000L);
        }
    }

    public void na() {
        int i16 = this.f174250f5;
        if (i16 == 1) {
            if (oj.C()) {
                this.f174198x4.setImageDrawable(gk.e(this, R.raw.icons_outlined_close, -1));
                return;
            } else {
                this.f174198x4.setImageDrawable(gk.e(this, R.raw.icons_outlined_close, -16777216));
                return;
            }
        }
        if (i16 != 2) {
            this.f174198x4.setImageDrawable(gk.e(this, R.raw.actionbar_icon_dark_back, -16777216));
        } else {
            this.f174198x4.setVisibility(8);
            this.Y4 = 0;
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void o8() throws InterruptedException {
        super.o8();
        try {
            Bundle bundle = new Bundle();
            bundle.putString("key", "searchID");
            this.f174245a5 = this.B1.ma(6, bundle).getString("result");
        } catch (Exception unused) {
        }
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putString("key", "educationTab");
            Bundle bundleMa = this.B1.ma(2, bundle2);
            String string = bundleMa.getString("result");
            String string2 = bundleMa.getString("result_1");
            if (string2 != null) {
                string = string2;
            }
            JSONObject jSONObject = new JSONObject(string);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray("[{\"businessType\":8,\"hotword\":\"\u670b\u53cb\u5708\",\"optype\":5},{\"businessType\":2,\"hotword\":\"\u6587\u7ae0\",\"optype\":5},{\"businessType\":1,\"hotword\":\"\u516c\u4f17\u53f7\",\"optype\":5}]");
            }
            b9(new p1(this, jSONArrayOptJSONArray, strOptString));
        } catch (Exception unused2) {
        }
        this.R4.post(new o1(this));
    }

    public final void oa() {
        ua(8);
        this.f174200z4 = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "updateSearchBarStatus hasHappenQuery = %s.", Boolean.valueOf(this.f174258n5));
        if ((this.f174258n5 || this.C4) ? false : true) {
            this.f174193s4.setCancelBtnForceHide(true);
            this.f174193s4.setSearchBarCancelTextContainerVisibile(8);
        }
        this.f174193s4.setForceShowClearBtn(true);
        this.f174193s4.setActionSearchDoneListener(this);
        this.f174193s4.setCancelVisableChangeListener(new z1(this));
        this.f174193s4.setSearchIconGone(0);
        this.f174193s4.g();
        this.f174193s4.setIconMarginVisable(8);
        if (this.f174193s4.getSearchBarCancelTextContainer() != null) {
            SOSEditTextView sOSEditTextView = this.f174193s4;
            sOSEditTextView.t(sOSEditTextView.getSearchBarCancelTextContainer().getVisibility() == 0);
        }
        ta();
        va((int) getResources().getDimension(R.dimen.cn));
        this.f174193s4.setCommonRightBtnForceHide(true);
        this.f174193s4.setCommonRightImageButtonVisibile(8);
        View view = this.f174191q4;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "searchBarShowStrengthenType", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "searchBarShowStrengthenType", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (this.f174193s4.getSearchDone() != null) {
            View searchDone = this.f174193s4.getSearchDone();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(searchDone, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "searchBarShowStrengthenType", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            searchDone.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(searchDone, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "searchBarShowStrengthenType", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0065, code lost:
    
        r9 = r9.substring(0, r5) + '\u2026';
     */
    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r9, final int r10, android.content.Intent r11) {
        /*
            r8 = this;
            super.onActivityResult(r9, r10, r11)
            r0 = 1
            if (r9 == r0) goto L18
            r11 = 2
            if (r9 == r11) goto La
            return
        La:
            gj4.m r9 = r8.f173806x0
            if (r9 == 0) goto La1
            com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI$$a r9 = new com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI$$a
            r9.<init>()
            r8.b9(r9)
            goto La1
        L18:
            if (r11 != 0) goto L1c
            goto La1
        L1c:
            java.lang.String r9 = "text"
            java.lang.String r9 = r11.getStringExtra(r9)
            boolean r10 = android.text.TextUtils.isEmpty(r9)
            if (r10 != 0) goto La1
            r10 = 0
            if (r9 == 0) goto L80
            int r11 = com.tencent.mm.ui.tools.q3.f(r9)     // Catch: java.lang.Exception -> L80
            r1 = 100
            if (r11 > r1) goto L35
            goto L80
        L35:
            int r11 = r9.length()     // Catch: java.lang.Exception -> L80
            r2 = 200(0xc8, float:2.8E-43)
            if (r11 <= r2) goto L41
            java.lang.String r9 = r9.substring(r10, r2)     // Catch: java.lang.Exception -> L80
        L41:
            char[] r11 = r9.toCharArray()     // Catch: java.lang.Exception -> L80
            int r2 = r11.length     // Catch: java.lang.Exception -> L80
            r3 = r10
            r4 = r3
            r5 = r4
        L49:
            if (r3 >= r2) goto L80
            char r6 = r11[r3]     // Catch: java.lang.Exception -> L80
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L80
            r7.<init>()     // Catch: java.lang.Exception -> L80
            r7.append(r6)     // Catch: java.lang.Exception -> L80
            java.lang.String r6 = ""
            r7.append(r6)     // Catch: java.lang.Exception -> L80
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Exception -> L80
            int r6 = com.tencent.mm.ui.tools.q3.f(r6)     // Catch: java.lang.Exception -> L80
            int r4 = r4 + r6
            if (r4 < r1) goto L7b
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L80
            r11.<init>()     // Catch: java.lang.Exception -> L80
            java.lang.String r1 = r9.substring(r10, r5)     // Catch: java.lang.Exception -> L80
            r11.append(r1)     // Catch: java.lang.Exception -> L80
            r1 = 8230(0x2026, float:1.1533E-41)
            r11.append(r1)     // Catch: java.lang.Exception -> L80
            java.lang.String r9 = r11.toString()     // Catch: java.lang.Exception -> L80
            goto L80
        L7b:
            int r5 = r5 + 1
            int r3 = r3 + 1
            goto L49
        L80:
            int r11 = r9.length()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r9}
            java.lang.String r1 = "MicroMsg.WebSearch.FTSSOSHomeWebViewUI"
            java.lang.String r2 = "voice input final text len %d , text %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r11)
            r8.P3 = r0
            r8.Q3 = r9
            com.tencent.mm.plugin.websearch.widget.SOSEditTextView r11 = r8.f174193s4
            r0 = 0
            r11.n(r9, r0)
            r8.ca(r10)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "onBackPressed, controlBackPressEnable = %s.", Boolean.valueOf(this.f174260p5));
        if (this.f174260p5) {
            super.onBackPressed();
            this.f174193s4.f();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, q35.m
    public void onClickClearTextBtn(View view) {
        l3 l3Var;
        super.onClickClearTextBtn(view);
        if (this.U4 && (l3Var = this.V4) != null) {
            com.tencent.mm.sdk.platformtools.q3 q3Var = l3Var.B;
            q3Var.removeMessages(1);
            q3Var.sendEmptyMessageDelayed(1, 0L);
            l3Var.D = "";
        }
        la("1");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.U4 = qy1.d.g().c(new RepairerConfigVoiceSearchNewStyle()) == 1 && !oj.T();
        this.X4 = new q2(this, "sos_home_webview_ui", getMainLooper());
        this.R4 = findViewById(R.id.oc0);
        this.S4 = findViewById(R.id.oc1);
        if (this.U4) {
            this.T4 = findViewById(R.id.rq1);
            if (oj.C()) {
                this.T4.setBackgroundColor(-13619152);
            } else {
                this.T4.setBackgroundColor(-855310);
            }
        } else {
            this.T4 = findViewById(R.id.ggg);
            ImageView imageView = (ImageView) findViewById(R.id.p71);
            if (imageView != null) {
                imageView.setImageDrawable(gk.e(this, R.raw.icons_outlined_mike, is4.a.d(getContext(), R.color.BW_0_Alpha_0_5)));
            }
        }
        pa(0);
        this.I4 = findViewById(R.id.cg7);
        this.H4 = findViewById(R.id.odi);
        this.L4 = (TextView) findViewById(R.id.h07);
        this.K4 = findViewById(R.id.ndu);
        this.f174251g5 = findViewById(R.id.meb);
        View view = this.f174189o4;
        View view2 = this.H4;
        WeImageView iconView = this.f174193s4.getIconView();
        ImageView imageView2 = this.f174198x4;
        e5 e5Var = new e5(this, view, view2, iconView, imageView2, imageView2, this.f174193s4.getEditText(), this.R4, this.S4, this.f174191q4, this.f174193s4.getSearchDone());
        this.M4 = e5Var;
        e5Var.f174336s = this.f174264t5;
        View view3 = this.f174189o4;
        View view4 = this.H4;
        WeImageView iconView2 = this.f174193s4.getIconView();
        ImageView imageView3 = this.f174198x4;
        h5 h5Var = new h5(this, view3, view4, iconView2, imageView3, imageView3, this.f174193s4.getEditText(), this.R4, this.S4, this.f174191q4, this.f174193s4.getSearchDone());
        this.N4 = h5Var;
        h5Var.f174336s = this.f174266v5;
        View view5 = this.f174189o4;
        View view6 = this.H4;
        WeImageView iconView3 = this.f174193s4.getIconView();
        ImageView imageView4 = this.f174198x4;
        j5 j5Var = new j5(this, view5, view6, iconView3, imageView4, imageView4, this.f174193s4.getEditText(), this.R4, this.S4, this.f174191q4, this.f174193s4.getSearchDone());
        this.O4 = j5Var;
        j5Var.f174336s = this.f174265u5;
        this.J4 = findViewById(R.id.ndv);
        findViewById(R.id.che).setOnTouchListener(new c2(this));
        this.Y4 = is4.a.h(this, R.dimen.cn);
        SOSEditTextView sOSEditTextView = this.f174193s4;
        sOSEditTextView.getEditText().setOnFocusChangeListener(sOSEditTextView.H);
        this.f174193s4.g();
        this.f174194t4 = getIntent().getBooleanExtra("ftsInitToSearch", false);
        this.f174247c5 = getIntent().getBooleanExtra("hideSearchInput", false);
        this.f174250f5 = getIntent().getIntExtra("key_back_btn_type", 0);
        if (getIntent().getIntExtra("key_share_btn_type", 0) == 1) {
            this.f174199y4.setVisibility(0);
            this.f174199y4.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI$$b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    int i16 = FTSSOSHomeWebViewUI.f174244y5;
                    final FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174271d;
                    fTSSOSHomeWebViewUI.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view7);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", fTSSOSHomeWebViewUI, array);
                    Intent intent = new Intent();
                    try {
                        if (fTSSOSHomeWebViewUI.f173806x0 != null) {
                            fTSSOSHomeWebViewUI.b9(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI$$d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i17 = FTSSOSHomeWebViewUI.f174244y5;
                                    fTSSOSHomeWebViewUI.f173806x0.i0();
                                }
                            });
                        }
                        intent.putExtra("Retr_Msg_content", fTSSOSHomeWebViewUI.L4.getText().toString());
                        intent.putExtra("Retr_Msg_Type", 4);
                        oq4.l.v(fTSSOSHomeWebViewUI, ".ui.transmit.MsgRetransmitUI", intent, 2);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "share failed for " + e16, null);
                    }
                    ie0.a.h(fTSSOSHomeWebViewUI, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
        int i16 = this.f174296x3;
        if (i16 == 1) {
            this.f173760g.getSettings().B(2);
            setNavigationbarColor(getResources().getColor(R.color.ajs));
            C8(getResources().getColor(R.color.aju), false);
        } else if (i16 == 2) {
            this.f173760g.getSettings().B(0);
            setNavigationbarColor(getResources().getColor(R.color.ajt));
            C8(getResources().getColor(R.color.ajv), true);
        }
        this.f174246b5 = getIntent().getStringExtra("key_search_bar_text_color");
        q2 q2Var = this.X4;
        if (q2Var != null) {
            if (this.f174194t4) {
                View view7 = this.f174189o4;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view7, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.S4.setBackgroundColor(getResources().getColor(R.color.a9e));
                q2 q2Var2 = this.X4;
                q2Var2.m(q2Var2.f174558i);
                if (eo.h.c(23)) {
                    if (this.f174207f4) {
                        C8(getResources().getColor(R.color.aaw), false);
                    } else {
                        o9(getResources().getColor(R.color.aaw));
                    }
                }
            } else {
                q2Var.f174560n.f174193s4.setSearchBarCancelTextContainerVisibile(0);
                q2Var.m(q2Var.f174556g);
            }
            this.X4.n();
        }
        this.f174248d5 = getIntent().getBooleanExtra("hideSearchTitle", false);
        this.f174249e5 = getIntent().getBooleanExtra("hideSearchCancel", false);
        if (this.f174247c5 && this.f174248d5) {
            View view8 = this.R4;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view8, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.setMargins(0, 0, 0, 0);
            this.f173805x.setLayoutParams(layoutParams);
        }
        int i17 = this.f174250f5;
        if (i17 == 1) {
            if (oj.C()) {
                this.f174198x4.setImageDrawable(gk.e(this, R.raw.icons_outlined_close, -1));
            } else {
                this.f174198x4.setImageDrawable(gk.e(this, R.raw.icons_outlined_close, -16777216));
            }
        } else if (i17 == 2) {
            this.f174198x4.setVisibility(8);
            this.Y4 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "searchBarTextColor = %s,", this.f174246b5);
        if ("placeholderColor".equals(this.f174246b5)) {
            this.f174193s4.setTextColor(getResources().getColor(R.color.FG_2));
        }
        int i18 = this.K3;
        mh4.d3 d3Var = mh4.e3.f305125a;
        d3Var.f305101a = i18;
        d3Var.f305102b = 1;
        d3Var.f305103c = System.currentTimeMillis();
        d3Var.f305104d = 0L;
        d3Var.f305105e = System.currentTimeMillis();
        d3Var.f305106f = 0L;
        d3Var.f305107g = false;
        MMWebView mMWebView = this.f173760g;
        if (mMWebView != null) {
            View view9 = mMWebView.getView();
            view9.setOnTouchListener(new m1(this, view9));
        }
        this.f174189o4.postDelayed(new d2(this), 100L);
        this.f174193s4.setCameraBtnClickListener(new e2(this));
        this.f174193s4.setCancelTextViewClickListener(new f2(this));
        if (this.f174193s4.getEditText() != null) {
            this.f174193s4.getEditText().setText(this.O3);
        }
        SOSEditTextView sOSEditTextView2 = this.f174193s4;
        boolean z16 = this.C4;
        WeImageView weImageView = sOSEditTextView2.f196597d;
        if (weImageView != null) {
            if (z16) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) weImageView.getLayoutParams();
                layoutParams2.width = (int) (sOSEditTextView2.getResources().getDimension(R.dimen.cs) * is4.a.m(sOSEditTextView2.getContext()));
                layoutParams2.height = (int) (sOSEditTextView2.getResources().getDimension(R.dimen.cs) * is4.a.m(sOSEditTextView2.getContext()));
                layoutParams2.rightMargin = (int) sOSEditTextView2.getResources().getDimension(R.dimen.dv);
                sOSEditTextView2.f196597d.setLayoutParams(layoutParams2);
            } else {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) weImageView.getLayoutParams();
                layoutParams3.width = (int) (sOSEditTextView2.getResources().getDimension(R.dimen.c9) * is4.a.m(sOSEditTextView2.getContext()));
                layoutParams3.rightMargin = 0;
                sOSEditTextView2.f196597d.setLayoutParams(layoutParams3);
            }
        }
        sa(this.M3);
        ImageButton clearBtn = this.f174193s4.getClearBtn();
        if (clearBtn != null) {
            int i19 = this.f174296x3;
            if (i19 == 1) {
                clearBtn.setImageDrawable(getResources().getDrawable(R.raw.actionbar_icon_dark_clear));
                ((WeImageButton) clearBtn).setIconColor(-1);
            } else if (i19 == 2) {
                clearBtn.setImageDrawable(getResources().getDrawable(R.raw.actionbar_icon_light_clear));
                ((WeImageButton) clearBtn).setIconColor(-16777216);
            } else {
                clearBtn.getDrawable().setColorFilter(getResources().getColor(R.color.FG_0), PorterDuff.Mode.SRC_ATOP);
            }
        }
        View view10 = this.f174251g5;
        if (view10 != null) {
            view10.setOnClickListener(new g2(this));
        }
        int i26 = this.K3;
        if ((i26 == 36) || i26 == 53 || i26 == 130 || this.f174249e5) {
            this.f174193s4.setCancelTextViewVisibile(8);
        }
        if (this.U4) {
            l3 l3Var = new l3(getContext(), new WeakReference(this));
            this.V4 = l3Var;
            l3Var.e(getContext(), this.T4);
        } else {
            this.T4.setOnClickListener(new i2(this));
        }
        va((int) getResources().getDimension(R.dimen.cn));
        if (!this.C4) {
            if (this.f174194t4) {
                oa();
            } else {
                ta();
                va(0);
                View view11 = this.f174191q4;
                if (view11 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view11, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view11.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view11, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
        if (this.f174196v4 && this.f174193s4.getEditText() != null && !x8.K0(this.O3)) {
            this.f174193s4.getEditText().setText(this.O3);
            this.f174193s4.setForceShowClearBtn(true);
            this.f174193s4.setClearBtnVisable(0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "onCreate, needSosEditTextToBeTouchOnly = %s, isInitToSearch = %s, WeUIUtil,getNavigationBarVisibility = %s.", Boolean.valueOf(this.C4), Boolean.valueOf(this.f174194t4), Boolean.valueOf(ok.f(this)));
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FTSSOSHomeWebViewUI)).sd(this, qq1.a.Search);
        observe(new at4.a() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI$$c
            @Override // at4.a
            public final void onChanged(Object obj) {
                int i27 = FTSSOSHomeWebViewUI.f174244y5;
                final FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174272d;
                fTSSOSHomeWebViewUI.getClass();
                ((qh4.b) obj).b(qh4.a.class, new ft4.l() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI$$e
                    @Override // ft4.l
                    public final void a(ft4.d dVar) {
                        qh4.a aVar = (qh4.a) dVar;
                        int i28 = FTSSOSHomeWebViewUI.f174244y5;
                        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI2 = fTSSOSHomeWebViewUI;
                        fTSSOSHomeWebViewUI2.getClass();
                        int i29 = aVar.f337139b;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "onKeyboardHeightChanged, height:%s", Integer.valueOf(i29));
                        if (fTSSOSHomeWebViewUI2.K3 != 130) {
                            ObjectAnimator objectAnimator = fTSSOSHomeWebViewUI2.f174263s5;
                            if (objectAnimator != null && objectAnimator.isRunning()) {
                                fTSSOSHomeWebViewUI2.f174263s5.cancel();
                            }
                            View view12 = fTSSOSHomeWebViewUI2.T4;
                            if (view12 != null) {
                                if (i29 > 0) {
                                    fTSSOSHomeWebViewUI2.W4 = i29;
                                    if (view12.getTranslationY() != 0.0f) {
                                        view12.setTranslationY(0.0f);
                                    }
                                    fTSSOSHomeWebViewUI2.f174263s5 = ObjectAnimator.ofFloat(view12, "translationY", 0.0f, -i29);
                                    if (x8.K0(fTSSOSHomeWebViewUI2.f174193s4.getTotalQuery())) {
                                        fTSSOSHomeWebViewUI2.pa(0);
                                    }
                                } else {
                                    fTSSOSHomeWebViewUI2.f174263s5 = ObjectAnimator.ofFloat(view12, "translationY", view12.getTranslationY(), 0.0f);
                                    fTSSOSHomeWebViewUI2.pa(8);
                                }
                                fTSSOSHomeWebViewUI2.f174263s5.setDuration(200L);
                                fTSSOSHomeWebViewUI2.f174263s5.setInterpolator(new r4.b());
                                fTSSOSHomeWebViewUI2.f174263s5.addUpdateListener(new n1(fTSSOSHomeWebViewUI2));
                                fTSSOSHomeWebViewUI2.f174263s5.start();
                            }
                        }
                        int i36 = aVar.f337139b > 0 ? -3 : -2;
                        if (i36 == -2) {
                            fTSSOSHomeWebViewUI2.X4.k(12);
                        }
                        fTSSOSHomeWebViewUI2.f173762g3 = i36;
                    }
                });
            }
        });
        ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Ca(new tb0.h1(androidx.lifecycle.m.ON_CREATE, this.K3));
        qa(true);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        l3 l3Var;
        gw0.d dVar;
        super.onDestroy();
        ik4.x xVar = this.f174293u3;
        if (xVar != null) {
            gj4.m mVar = xVar.f270689c;
            if (mVar != null) {
                mVar.f247425c = null;
            }
            xVar.f381850a = null;
        }
        mh4.d3 d3Var = mh4.e3.f305125a;
        d3Var.f305106f += System.currentTimeMillis() - d3Var.f305105e;
        mh4.e3.h();
        if (this.U4 && (l3Var = this.V4) != null && (dVar = l3Var.A) != null) {
            dVar.cancel(true);
            l3Var.A = null;
        }
        qa(false);
        ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Ca(new tb0.h1(androidx.lifecycle.m.ON_DESTROY, this.K3));
        ((sb0.w1) ((mh4.v0) bv4.n0.c(mh4.v0.class))).Na(this.K3, this.f174290r3, new JSONObject(this.f174203b4));
        com.tencent.mm.plugin.websearch.m1 m1Var = (com.tencent.mm.plugin.websearch.m1) ((mh4.x0) bv4.n0.c(mh4.x0.class));
        if (m1Var.f171569g == com.tencent.mm.plugin.websearch.g1.f171527d) {
            return;
        }
        m1Var.f171569g = com.tencent.mm.plugin.websearch.g1.f171532i;
        m1Var.aa();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        mh4.e3.l();
        if (((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa() != null) {
            ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).aa().d(105, false, false);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        mh4.e3.f305125a.f305103c = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (this.f174194t4) {
            ma();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI, q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        SOSEditTextView sOSEditTextView;
        q35.n nVar2 = q35.n.UserInput;
        if (this.U4 && this.f174267w5 != x8.K0(str)) {
            boolean zK0 = x8.K0(str);
            this.f174267w5 = zK0;
            pa((zK0 && this.f173762g3 == -3) ? 0 : 8);
        }
        if (nVar == nVar2 && x8.K0(str2) && ((list == null || list.isEmpty()) && (sOSEditTextView = this.f174193s4) != null)) {
            sOSEditTextView.setRecommendSearchHint("");
            this.f174193s4.setHint(M9());
        }
        super.p2(str, str2, list, nVar);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void p9() {
        SOSEditTextView sOSEditTextView = this.f174193s4;
        if (sOSEditTextView != null) {
            sOSEditTextView.e();
            this.f174193s4.getEditText().setEllipsize(null);
            this.f174193s4.getEditText().setKeyListener(new TextKeyListener(TextKeyListener.Capitalize.NONE, false));
            if (!this.f174193s4.k()) {
                this.f174193s4.m();
                showVKB();
            }
            this.f174193s4.setHint(M9());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void pa(int r11) {
        /*
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setFtsVoiceBtnsLayoutVisibile stack = "
            r0.<init>(r1)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.f182599a
            com.tencent.mm.sdk.platformtools.c4 r1 = new com.tencent.mm.sdk.platformtools.c4
            r1.<init>()
            r0.append(r1)
            java.lang.String r1 = ", visibility = "
            r0.append(r1)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.WebSearch.FTSSOSHomeWebViewUI"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            int r0 = r10.K3
            r3 = 130(0x82, float:1.82E-43)
            r4 = 8
            if (r0 == r3) goto L58
            r3 = 197(0xc5, float:2.76E-43)
            if (r0 == r3) goto L58
            r3 = 224(0xe0, float:3.14E-43)
            if (r0 < r3) goto L38
            r3 = 227(0xe3, float:3.18E-43)
            if (r0 <= r3) goto L58
        L38:
            r3 = 4001(0xfa1, float:5.607E-42)
            if (r0 < r3) goto L40
            r3 = 4500(0x1194, float:6.306E-42)
            if (r0 <= r3) goto L58
        L40:
            r3 = 4501(0x1195, float:6.307E-42)
            if (r0 < r3) goto L49
            r3 = 4600(0x11f8, float:6.446E-42)
            if (r0 > r3) goto L49
            goto L58
        L49:
            android.view.View r0 = r10.f174189o4
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L6d
            java.lang.String r11 = "setFtsVoiceBtnsLayoutVisibile GONE, searchInput: INVISIBLE"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r2)
            goto L6c
        L58:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "setFtsVoiceBtnsLayoutVisibile GONE, scene: "
            r11.<init>(r0)
            int r0 = r10.K3
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r2)
        L6c:
            r11 = r4
        L6d:
            android.view.View r8 = r10.T4
            if (r8 == 0) goto Lb8
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.ThreadLocal r0 = je0.c.f279565a
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r9.add(r11)
            java.util.Collections.reverse(r9)
            java.lang.Object[] r1 = r9.toArray()
            java.lang.String r2 = "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI"
            java.lang.String r3 = "setFtsVoiceBtnsLayoutVisibile"
            java.lang.String r4 = "(I)V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r0 = r8
            ie0.a.d(r0, r1, r2, r3, r4, r5, r6, r7)
            r11 = 0
            java.lang.Object r11 = r9.get(r11)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            r8.setVisibility(r11)
            java.lang.String r1 = "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI"
            java.lang.String r2 = "setFtsVoiceBtnsLayoutVisibile"
            java.lang.String r3 = "(I)V"
            java.lang.String r4 = "android/view/View_EXEC_"
            java.lang.String r5 = "setVisibility"
            java.lang.String r6 = "(I)V"
            r0 = r8
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI.pa(int):void");
    }

    public final void qa(boolean z16) {
        androidx.lifecycle.j0 j0VarAa;
        sb0.a3 a3Var = (sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class));
        a3Var.getClass();
        Set<String> set = ub0.q.f371789n ? (Set) ((oh5.n) ub0.q.I3(a3Var).f371790f).getValue() : null;
        if (set == null || set.isEmpty()) {
            return;
        }
        w8 w8Var = (w8) bv4.n0.c(w8.class);
        for (String str : set) {
            if (str != null && !str.isEmpty() && (j0VarAa = ((x7) w8Var).aa(str)) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "switchRedDotObserver, shouldStart: " + z16 + ", eachRedDotPath: " + str, null);
                androidx.lifecycle.k0 k0Var = this.f174261q5;
                if (z16) {
                    j0VarAa.observe(this, k0Var);
                } else {
                    j0VarAa.removeObserver(k0Var);
                }
            }
        }
    }

    public void ra(k2 k2Var) {
        ImageView imageView;
        k2 k2Var2 = k2.Back;
        k2 k2Var3 = k2.cancel;
        if ((k2Var == k2Var2 || k2Var == k2Var3) && (imageView = this.f174198x4) != null) {
            if (k2Var == k2Var2) {
                if (oj.C()) {
                    this.f174198x4.setImageDrawable(gk.e(this, R.raw.actionbar_icon_dark_back, -1));
                } else {
                    this.f174198x4.setImageDrawable(gk.e(this, R.raw.actionbar_icon_dark_back, -16777216));
                }
            } else if (k2Var == k2Var3) {
                imageView.setImageDrawable(gk.e(this, R.raw.icons_outlined_close, -16777216));
            }
            this.f174198x4.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void s9() {
        G0();
    }

    public final void sa(int i16) {
        if (!this.C4) {
            this.f174193s4.getIconView().setImageDrawable(getResources().getDrawable(R.drawable.b7w));
        } else {
            this.f174193s4.getIconView().setImageDrawable(w9(i16));
            this.f174193s4.getIconView().setIconColor(getResources().getColor(R.color.FG_2));
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(ms2.d.class);
    }

    public final void ta() {
        View view = this.f174191q4;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "updateSearchInputBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "updateSearchInputBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int i16 = this.f174296x3;
            if (i16 == 1) {
                this.f174191q4.setBackgroundDrawable(getResources().getDrawable(R.drawable.d3v));
            } else if (i16 == 2) {
                this.f174191q4.setBackgroundDrawable(getResources().getDrawable(R.drawable.d3w));
            } else {
                this.f174191q4.setBackgroundDrawable(getResources().getDrawable(R.drawable.b3a));
            }
            if (this.f174193s4.getCancelTextView() != null) {
                this.f174193s4.getCancelTextView().post(new a2(this));
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public String u9() {
        SOSEditTextView sOSEditTextView = this.f174193s4;
        return sOSEditTextView != null ? sOSEditTextView.getInEditTextQuery() : "";
    }

    public final void ua(int i16) {
        View view = this.J4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "updateShadowView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI", "updateShadowView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public int v9() {
        return this.W4;
    }

    public final void va(int i16) {
        SOSEditTextView sOSEditTextView = this.f174193s4;
        if (sOSEditTextView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sOSEditTextView.getLayoutParams();
            layoutParams.leftMargin = i16;
            this.f174193s4.setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public Drawable w9(int i16) {
        return !this.C4 ? getResources().getDrawable(R.drawable.b7w) : this.X3 ? getResources().getDrawable(R.raw.icons_outlined_wechat_search_one_search) : super.w9(i16);
    }

    public final void wa(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "updateWebViewStatus isCancelling:%b visible:%s", Boolean.valueOf(this.E4), Boolean.valueOf(z16));
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = this.f173805x;
        if (webViewKeyboardLinearLayout != null) {
            if (this.E4 || !z16) {
                webViewKeyboardLinearLayout.setAlpha(0.0f);
            } else {
                webViewKeyboardLinearLayout.setAlpha(1.0f);
            }
        }
        if (this.f174193s4.getEditText() == null || !x8.J0(this.f174193s4.getEditText().getText())) {
            return;
        }
        this.f174193s4.setClearBtnVisable(8);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI
    public void y9() {
        pa(8);
    }
}
