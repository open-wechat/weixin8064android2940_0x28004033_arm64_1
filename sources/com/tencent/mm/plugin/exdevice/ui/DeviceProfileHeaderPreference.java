package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class DeviceProfileHeaderPreference extends Preference {
    public ImageView K;
    public TextView L;
    public TextView M;
    public TextView N;
    public View P;
    public TextView Q;
    public final boolean[] R;
    public final View.OnClickListener[] S;
    public String T;
    public String U;
    public CharSequence V;
    public String W;
    public final MMActivity X;

    public DeviceProfileHeaderPreference(Context context) {
        super(context);
        this.R = new boolean[6];
        this.S = new View.OnClickListener[6];
        this.X = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        this.K = (ImageView) view.findViewById(R.id.a9n);
        this.L = (TextView) view.findViewById(R.id.k3h);
        this.M = (TextView) view.findViewById(R.id.d5u);
        this.N = (TextView) view.findViewById(R.id.cwt);
        this.P = view.findViewById(R.id.d5v);
        this.Q = (TextView) view.findViewById(R.id.cws);
        T(this.K, 0);
        T(this.L, 2);
        T(this.M, 1);
        T(this.N, 3);
        T(this.P, 4);
        T(this.Q, 5);
        this.L.setText(this.V);
        this.N.setText(this.U);
        this.Q.setText(this.T);
        V(this.W);
        super.F(view);
    }

    public final void T(View view, int i16) {
        int i17 = this.R[i16] ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/DeviceProfileHeaderPreference", "attachToView", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/DeviceProfileHeaderPreference", "attachToView", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setOnClickListener(this.S[i16]);
    }

    public void V(String str) {
        this.W = str;
        if (this.K != null) {
            wu0.f fVar = new wu0.f();
            Bitmap bitmapX = com.tencent.mm.sdk.platformtools.x.X(R.drawable.f38211bi1);
            if (bitmapX != null && !bitmapX.isRecycled() && (bitmapX = com.tencent.mm.sdk.platformtools.x.o0(bitmapX, true, bitmapX.getWidth() * 0.5f)) != null && !bitmapX.isRecycled()) {
                fVar.f417295p = new BitmapDrawable(bitmapX);
            }
            if (bitmapX == null || bitmapX.isRecycled()) {
                fVar.f417294o = R.drawable.f38211bi1;
            }
            fVar.f417299t = true;
            vu0.a.b().h(this.W, this.K, fVar.a());
        }
    }

    public void W(int i16, View.OnClickListener onClickListener) {
        View view;
        if (i16 == 0) {
            view = this.K;
        } else if (i16 == 1) {
            view = this.M;
        } else if (i16 == 2) {
            view = this.L;
        } else if (i16 == 3) {
            view = this.N;
        } else if (i16 == 4) {
            view = this.P;
        } else if (i16 != 5) {
            return;
        } else {
            view = this.Q;
        }
        this.S[i16] = onClickListener;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public void X(int i16, boolean z16) {
        View view;
        if (i16 == 0) {
            view = this.K;
        } else if (i16 == 1) {
            view = this.M;
        } else if (i16 == 2) {
            view = this.L;
        } else if (i16 == 3) {
            view = this.N;
        } else if (i16 == 4) {
            view = this.P;
        } else if (i16 != 5) {
            return;
        } else {
            view = this.Q;
        }
        this.R[i16] = !z16;
        if (view != null) {
            int i17 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/DeviceProfileHeaderPreference", "setViewVisible", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/DeviceProfileHeaderPreference", "setViewVisible", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public DeviceProfileHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.R = new boolean[6];
        this.S = new View.OnClickListener[6];
        this.X = (MMActivity) context;
    }

    public DeviceProfileHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.R = new boolean[6];
        this.S = new View.OnClickListener[6];
        this.X = (MMActivity) context;
    }
}
