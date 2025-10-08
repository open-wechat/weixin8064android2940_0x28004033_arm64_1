package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Message;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.websearch.widget.SOSEditTextView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class n2 extends gt4.b {

    /* renamed from: e */
    public final /* synthetic */ q2 f174517e;

    public n2(q2 q2Var, w1 w1Var) {
        this.f174517e = q2Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        super.a();
        q2 q2Var = this.f174517e;
        FTSSOSHomeWebViewUI.da(q2Var.f174560n, z4.Search);
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = q2Var.f174560n;
        int i16 = fTSSOSHomeWebViewUI.f174296x3;
        if (i16 == 1) {
            fTSSOSHomeWebViewUI.f174189o4.setBackgroundResource(R.color.aju);
        } else if (i16 == 2) {
            fTSSOSHomeWebViewUI.f174189o4.setBackgroundResource(R.color.ajv);
        } else {
            fTSSOSHomeWebViewUI.f174189o4.setBackgroundResource(R.color.aaw);
        }
        q2Var.f174560n.f174193s4.d();
        q2Var.f174560n.A9(Boolean.TRUE);
        q2Var.f174560n.wa(true);
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI2 = q2Var.f174560n;
        fTSSOSHomeWebViewUI2.f174189o4.setPadding(fTSSOSHomeWebViewUI2.Y4, 0, 0, 0);
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI3 = q2Var.f174560n;
        if (!fTSSOSHomeWebViewUI3.f174248d5) {
            View view = fTSSOSHomeWebViewUI3.R4;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        q2Var.f174560n.f174193s4.setSearchBarCancelTextContainerVisibile(0);
        q2Var.f174560n.f174193s4.setCommonRightImageButtonVisibile(0);
        q2Var.f174560n.pa(8);
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI4 = q2Var.f174560n;
        if (fTSSOSHomeWebViewUI4.C4) {
            SOSEditTextView sOSEditTextView = fTSSOSHomeWebViewUI4.f174193s4;
            if (sOSEditTextView.f196612v) {
                sOSEditTextView.f196597d.setVisibility(8);
            } else {
                sOSEditTextView.f196597d.setVisibility(0);
            }
            FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI5 = q2Var.f174560n;
            fTSSOSHomeWebViewUI5.f174193s4.setPadding((int) fTSSOSHomeWebViewUI5.getResources().getDimension(R.dimen.dv), 0, 0, 0);
        } else {
            fTSSOSHomeWebViewUI4.f174193s4.g();
        }
        q2Var.f174560n.ua(0);
        if (eo.h.c(23)) {
            qt4.d.f();
            if (eo.h.c(23)) {
                eo.m.e();
                FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI6 = q2Var.f174560n;
                if (fTSSOSHomeWebViewUI6.f174207f4) {
                    fTSSOSHomeWebViewUI6.C8(fTSSOSHomeWebViewUI6.getResources().getColor(R.color.aaw), false);
                } else {
                    fTSSOSHomeWebViewUI6.o9(fTSSOSHomeWebViewUI6.getResources().getColor(R.color.aaw));
                }
            }
        }
        View view2 = q2Var.f174560n.H4;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) q2Var.f174560n.f174189o4.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI7 = q2Var.f174560n;
        if (fTSSOSHomeWebViewUI7.f174194t4) {
            layoutParams.topMargin = 0;
        }
        layoutParams.width = -1;
        fTSSOSHomeWebViewUI7.f174189o4.setLayoutParams(layoutParams);
        q2Var.f174560n.f174189o4.setY(0.0f);
        q2Var.f174560n.f174189o4.setX(0.0f);
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI8 = q2Var.f174560n;
        if (fTSSOSHomeWebViewUI8.f174194t4) {
            fTSSOSHomeWebViewUI8.H4.setTranslationX(0.0f);
            q2Var.f174560n.H4.setTranslationY(0.0f);
            q2Var.f174560n.f174189o4.setTranslationX(0.0f);
            q2Var.f174560n.f174189o4.setTranslationY(0.0f);
        }
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI9 = q2Var.f174560n;
        if (fTSSOSHomeWebViewUI9.f174194t4 && fTSSOSHomeWebViewUI9.f174247c5) {
            View view3 = fTSSOSHomeWebViewUI9.f174189o4;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = q2Var.f174560n.H4;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view4.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI10 = q2Var.f174560n;
            if (!fTSSOSHomeWebViewUI10.f174248d5) {
                View view5 = fTSSOSHomeWebViewUI10.R4;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view6 = q2Var.f174560n.H4;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$SosHomeStateMachine$SearchNoFocusState", "enter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (q2Var.f174560n.getIntent() != null && q2Var.f174560n.getIntent().hasExtra("customize_status_bar_color")) {
                FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI11 = q2Var.f174560n;
                fTSSOSHomeWebViewUI11.S4.setBackgroundColor(fTSSOSHomeWebViewUI11.P1);
                if (q2Var.f174560n.getIntent().hasExtra("status_bar_style")) {
                    FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI12 = q2Var.f174560n;
                    fTSSOSHomeWebViewUI12.C8(fTSSOSHomeWebViewUI12.P1, "black".equals(fTSSOSHomeWebViewUI12.Q1));
                }
            }
            q2Var.f174560n.L4.setVisibility(0);
            String stringExtra = q2Var.f174560n.getIntent().getStringExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (x8.K0(stringExtra)) {
                stringExtra = q2Var.f174560n.getString(R.string.cg4);
            }
            q2Var.f174560n.L4.setText(stringExtra);
            int intExtra = q2Var.f174560n.getIntent().getIntExtra("hideSearchInputBackgroundRes", -1);
            if (intExtra != -1) {
                q2Var.f174560n.findViewById(R.id.che).setBackgroundResource(intExtra);
            }
        }
        q2Var.f174560n.x9();
    }

    @Override // gt4.b, gt4.c
    public void b() {
        super.b();
    }

    @Override // gt4.c
    public boolean c(Message message) throws JSONException {
        int i16 = message.what;
        q2 q2Var = this.f174517e;
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", "SearchNoFocusState processMessage = MSG_SEARCH_KEY_DOWN.", null);
            q2Var.f174560n.f174193s4.f();
            return false;
        }
        if (i16 == 2) {
            FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = q2Var.f174560n;
            if (fTSSOSHomeWebViewUI.f174194t4) {
                fTSSOSHomeWebViewUI.finish();
                return false;
            }
            e5 e5Var = fTSSOSHomeWebViewUI.M4;
            z4 z4Var = z4.Init;
            e5Var.a(z4Var, true);
            FTSSOSHomeWebViewUI.da(q2Var.f174560n, z4Var);
            return false;
        }
        if (i16 == 3 || i16 == 4) {
            q2Var.p(q2Var.f174556g);
            return false;
        }
        if (i16 != 5 || !q2Var.f174560n.f174193s4.getEditText().hasFocus()) {
            return false;
        }
        q2Var.p(q2Var.f174557h);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15521, Integer.valueOf(q2Var.f174560n.K3), 2, q2Var.f174560n.f174193s4.getInEditTextQuery(), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(q2Var.f174560n.N3));
        return false;
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return "SearchNoFocusState";
    }
}
