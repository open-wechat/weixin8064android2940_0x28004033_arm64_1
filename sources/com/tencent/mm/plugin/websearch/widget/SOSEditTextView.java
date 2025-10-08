package com.tencent.mm.plugin.websearch.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.fts.BaseSOSWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.fts.a0;
import com.tencent.mm.plugin.webview.ui.tools.fts.u;
import com.tencent.mm.plugin.webview.ui.tools.fts.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.search.FTSEditTextView;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import ui4.b;
import ui4.c;

/* loaded from: classes13.dex */
public class SOSEditTextView extends FTSEditTextView {

    /* renamed from: J */
    public View f171685J;
    public TextView K;
    public boolean L;
    public View M;
    public b N;
    public boolean P;
    public boolean Q;
    public c R;
    public int S;

    public SOSEditTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = false;
        this.P = false;
        this.Q = false;
    }

    @Override // com.tencent.mm.ui.search.FTSEditTextView
    public boolean b() {
        return !this.C && this.f196613w == 2;
    }

    public View getCancelTextView() {
        return this.K;
    }

    public View getSearchBarCancelTextContainer() {
        return this.M;
    }

    public int getSearchBarCancelTextContainerMaxWidth() {
        int iMax = Math.max(getSearchBarCancelTextContainer().getMeasuredWidth(), this.S);
        this.S = iMax;
        return iMax;
    }

    public View getVoiceImageButton() {
        return this.f171685J;
    }

    @Override // com.tencent.mm.ui.search.FTSEditTextView
    public void i(int i16) {
        int i17 = this.f196613w;
        if (i17 == 0) {
            LayoutInflater.from(getContext()).inflate(R.layout.cv5, (ViewGroup) this, true);
        } else if (i17 == 1 || i17 == 3) {
            LayoutInflater.from(getContext()).inflate(R.layout.cv6, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.cv7, (ViewGroup) this, true);
        }
    }

    @Override // com.tencent.mm.ui.search.FTSEditTextView
    public void j(AttributeSet attributeSet) {
        super.j(attributeSet);
        this.f171685J = findViewById(R.id.c8l);
        TextView textView = (TextView) findViewById(R.id.o41);
        this.K = textView;
        textView.setTextSize(0, a.f(getContext(), R.dimen.r) * a.m(getContext()));
        this.M = findViewById(R.id.mdc);
        getEditText().setOnFocusChangeListener(null);
        getEditText().setHintTextColor(getResources().getColor(R.color.vh));
        getEditText().setTextColor(getResources().getColor(R.color.a0c));
        if (getIconView() != null) {
            getIconView().setOnClickListener(new ui4.a(this));
        }
        this.S = Math.max(getSearchBarCancelTextContainer().getMeasuredWidth(), (int) getResources().getDimension(R.dimen.dk));
    }

    public void setCameraBtnClickListener(View.OnClickListener onClickListener) {
        View view = this.f171685J;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public void setCancelBtnForceHide(boolean z16) {
        this.P = z16;
    }

    public void setCancelTextViewCallback(b bVar) {
        this.N = bVar;
    }

    public void setCancelTextViewClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.K;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
    }

    public void setCancelTextViewVisibile(int i16) {
        TextView textView = this.K;
        if (textView != null) {
            textView.setVisibility(i16);
        }
    }

    public void setCancelVisableChangeListener(c cVar) {
        this.R = cVar;
    }

    public void setCommonRightBtnForceHide(boolean z16) {
        this.Q = z16;
    }

    public void setCommonRightImageButtonVisibile(int i16) {
        View view = this.f171685J;
        if (view != null) {
            int i17 = 8;
            if (this.L) {
                i16 = 8;
            }
            if (!this.Q) {
                i17 = i16;
            } else if (view.getVisibility() == 8) {
                return;
            }
            View view2 = this.f171685J;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/websearch/widget/SOSEditTextView", "setCommonRightImageButtonVisibile", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/websearch/widget/SOSEditTextView", "setCommonRightImageButtonVisibile", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void setNeedForceHideCameraIcon(boolean z16) {
        this.L = z16;
    }

    public void setSearchBarCancelTextContainerVisibile(int i16) {
        View view = this.M;
        if (view != null) {
            if (this.P) {
                if (view.getVisibility() == 8) {
                    m2.j("MicroMsg.FTS.SOSEditTextView", "cancelBtnForceHide\uff0c return", null);
                    return;
                } else {
                    m2.j("MicroMsg.FTS.SOSEditTextView", "cancelBtnForceHide\uff0c set Gone", null);
                    i16 = 8;
                }
            }
            View view2 = this.M;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/websearch/widget/SOSEditTextView", "setSearchBarCancelTextContainerVisibile", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/websearch/widget/SOSEditTextView", "setSearchBarCancelTextContainerVisibile", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            b bVar = this.N;
            if (bVar != null) {
                View view3 = this.M;
                BaseSOSWebViewUI baseSOSWebViewUI = ((u) bVar).f174618a;
                baseSOSWebViewUI.getClass();
                view3.postDelayed(new a0(baseSOSWebViewUI, i16, view3), 0L);
            }
            c cVar = this.R;
            if (cVar != null) {
                StringBuilder sb6 = new StringBuilder("updateActionDonePos, visibility = ");
                sb6.append(i16);
                sb6.append("\uff0c hasHappenQuery = ");
                FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = ((z1) cVar).f174675a;
                sb6.append(fTSSOSHomeWebViewUI.f174258n5);
                m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", sb6.toString(), null);
                fTSSOSHomeWebViewUI.ta();
                if (((fTSSOSHomeWebViewUI.f174258n5 || fTSSOSHomeWebViewUI.C4) ? false : true) || fTSSOSHomeWebViewUI.f174193s4.getSearchBarCancelTextContainer() == null) {
                    return;
                }
                SOSEditTextView sOSEditTextView = fTSSOSHomeWebViewUI.f174193s4;
                sOSEditTextView.t(sOSEditTextView.getSearchBarCancelTextContainer().getVisibility() == 0);
            }
        }
    }

    public void setVoiceBtnClickListener(View.OnClickListener onClickListener) {
        View view = this.f171685J;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public SOSEditTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.L = false;
        this.P = false;
        this.Q = false;
    }
}
