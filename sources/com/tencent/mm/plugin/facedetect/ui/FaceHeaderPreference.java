package com.tencent.mm.plugin.facedetect.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes.dex */
public final class FaceHeaderPreference extends Preference {
    public final MMActivity K;
    public TextView L;
    public Button M;
    public View N;
    public View.OnClickListener P;
    public String Q;

    public FaceHeaderPreference(Context context) {
        this(context, null);
        this.K = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        View.OnClickListener onClickListener;
        super.F(view);
        this.L = (TextView) view.findViewById(R.id.doa);
        this.M = (Button) view.findViewById(R.id.m3m);
        this.N = view.findViewById(R.id.f40222b42);
        if (x8.K0(this.Q)) {
            this.L.setVisibility(8);
        } else {
            this.L.setText(this.Q);
            this.L.setVisibility(0);
        }
        Button button = this.M;
        if (button == null || (onClickListener = this.P) == null) {
            if (button != null) {
                button.setVisibility(8);
            }
            View view2 = this.N;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/ui/FaceHeaderPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/facedetect/ui/FaceHeaderPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        button.setOnClickListener(onClickListener);
        this.M.setVisibility(0);
        View view3 = this.N;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/facedetect/ui/FaceHeaderPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/facedetect/ui/FaceHeaderPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void T(View.OnClickListener onClickListener) {
        this.P = onClickListener;
        Button button = this.M;
        if (button == null || this.N == null) {
            return;
        }
        if (button == null || onClickListener == null) {
            button.setVisibility(8);
            View view = this.N;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/ui/FaceHeaderPreference", "setButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/facedetect/ui/FaceHeaderPreference", "setButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        button.setOnClickListener(onClickListener);
        this.M.setVisibility(0);
        View view2 = this.N;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/facedetect/ui/FaceHeaderPreference", "setButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/facedetect/ui/FaceHeaderPreference", "setButtonOnClickListener", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void V(String str, String str2) {
        this.Q = str;
        if (this.L != null) {
            if (x8.K0(str)) {
                this.L.setVisibility(8);
            } else {
                this.L.setText(this.Q);
                this.L.setVisibility(0);
            }
        }
    }

    public FaceHeaderPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.K = (MMActivity) context;
    }

    public FaceHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.P = null;
        this.Q = "";
        this.K = (MMActivity) context;
        this.G = R.layout.aag;
    }
}
