package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class VoiceHeaderPreference extends Preference {
    public final MMActivity K;
    public TextView L;
    public TextView M;
    public Button N;
    public View P;
    public View.OnClickListener Q;
    public String R;
    public String S;

    public VoiceHeaderPreference(Context context) {
        this(context, null);
        this.K = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        View.OnClickListener onClickListener;
        super.F(view);
        this.L = (TextView) view.findViewById(R.id.p6i);
        this.M = (TextView) view.findViewById(R.id.p6k);
        this.N = (Button) view.findViewById(R.id.m3m);
        this.P = view.findViewById(R.id.b42);
        if (x8.K0(this.R)) {
            this.L.setVisibility(8);
        } else {
            this.L.setText(this.R);
            this.L.setVisibility(0);
        }
        if (x8.K0(this.S)) {
            this.M.setVisibility(8);
        } else {
            this.M.setText(this.S);
            this.M.setVisibility(0);
        }
        Button button = this.N;
        if (button == null || (onClickListener = this.Q) == null) {
            button.setVisibility(8);
            View view2 = this.P;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceHeaderPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/voiceprint/ui/VoiceHeaderPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        button.setOnClickListener(onClickListener);
        this.N.setVisibility(0);
        View view3 = this.P;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceHeaderPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/voiceprint/ui/VoiceHeaderPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void T(View.OnClickListener onClickListener) {
        this.Q = onClickListener;
        Button button = this.N;
        if (button == null || this.P == null) {
            return;
        }
        if (button == null || onClickListener == null) {
            button.setVisibility(8);
            View view = this.P;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceHeaderPreference", "setButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/voiceprint/ui/VoiceHeaderPreference", "setButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        button.setOnClickListener(onClickListener);
        this.N.setVisibility(0);
        View view2 = this.P;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/voiceprint/ui/VoiceHeaderPreference", "setButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/voiceprint/ui/VoiceHeaderPreference", "setButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void V(String str, String str2) {
        this.R = str;
        this.S = str2;
        if (this.L != null) {
            if (x8.K0(str)) {
                this.L.setVisibility(8);
            } else {
                this.L.setText(this.R);
                this.L.setVisibility(0);
            }
        }
        if (this.M != null) {
            if (x8.K0(this.S)) {
                this.M.setVisibility(8);
            } else {
                this.M.setText(this.S);
                this.M.setVisibility(0);
            }
        }
    }

    public VoiceHeaderPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.K = (MMActivity) context;
    }

    public VoiceHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.Q = null;
        this.R = "";
        this.S = "";
        this.K = (MMActivity) context;
        this.G = R.layout.d4h;
    }
}
