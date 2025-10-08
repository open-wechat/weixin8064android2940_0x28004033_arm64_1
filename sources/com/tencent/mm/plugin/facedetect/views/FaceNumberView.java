package com.tencent.mm.plugin.facedetect.views;

import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import is4.a;
import pz1.u;

/* loaded from: classes3.dex */
public class FaceNumberView extends LinearLayout {

    /* renamed from: d */
    public String f94606d;

    /* renamed from: e */
    public int f94607e;

    /* renamed from: f */
    public ViewGroup f94608f;

    /* renamed from: g */
    public FaceNumberItemView[] f94609g;

    /* renamed from: h */
    public int f94610h;

    /* renamed from: i */
    public Animation f94611i;

    public FaceNumberView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public void a(String str) {
        this.f94606d = str;
        int i16 = 0;
        if (str != null) {
            this.f94607e = str.length();
        } else {
            this.f94607e = 0;
        }
        FaceNumberItemView[] faceNumberItemViewArr = this.f94609g;
        if (faceNumberItemViewArr == null || faceNumberItemViewArr.length <= 0) {
            return;
        }
        if (!x8.K0(this.f94606d)) {
            while (i16 < this.f94609g.length) {
                String str2 = "";
                if (this.f94607e > i16) {
                    str2 = this.f94606d.charAt(i16) + "";
                    if (this.f94607e == i16 + 1) {
                        FaceNumberItemView faceNumberItemView = this.f94609g[i16];
                        faceNumberItemView.f94599d.e();
                        e4 e4Var = new e4(Looper.getMainLooper(), (d4) new u(faceNumberItemView.f94605m), true);
                        faceNumberItemView.f94599d = e4Var;
                        e4Var.c(0L, 29L);
                    } else {
                        this.f94609g[i16].f94599d.e();
                        FaceNumberItemView faceNumberItemView2 = this.f94609g[i16];
                        faceNumberItemView2.f94604i = 30;
                        faceNumberItemView2.invalidate();
                    }
                }
                b(this.f94609g[i16], str2);
                i16++;
            }
            return;
        }
        while (true) {
            FaceNumberItemView[] faceNumberItemViewArr2 = this.f94609g;
            if (i16 >= faceNumberItemViewArr2.length) {
                return;
            }
            b(faceNumberItemViewArr2[i16], "point");
            i16++;
        }
    }

    public final void b(FaceNumberItemView faceNumberItemView, String str) {
        if (faceNumberItemView == null) {
            return;
        }
        if (str.equals("0")) {
            faceNumberItemView.setImageResource(R.drawable.c1y);
            return;
        }
        if (str.equals("1")) {
            faceNumberItemView.setImageResource(R.drawable.c1z);
            return;
        }
        if (str.equals("2")) {
            faceNumberItemView.setImageResource(R.drawable.c20);
            return;
        }
        if (str.equals("3")) {
            faceNumberItemView.setImageResource(R.drawable.c21);
            return;
        }
        if (str.equals("4")) {
            faceNumberItemView.setImageResource(R.drawable.c22);
            return;
        }
        if (str.equals("5")) {
            faceNumberItemView.setImageResource(R.drawable.c23);
            return;
        }
        if (str.equals("6")) {
            faceNumberItemView.setImageResource(R.drawable.c24);
            return;
        }
        if (str.equals("7")) {
            faceNumberItemView.setImageResource(R.drawable.c25);
            return;
        }
        if (str.equals("8")) {
            faceNumberItemView.setImageResource(R.drawable.c26);
        } else if (str.equals("9")) {
            faceNumberItemView.setImageResource(R.drawable.c27);
        } else {
            faceNumberItemView.setImageResource(R.drawable.c28);
        }
    }

    public void setNumberLengthAndInflate(int i16) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int i17;
        if (i16 > 12) {
            m2.e("MicroMsg.Facing.MMPwdInputView", "hy: number length exceed max length: %d", Integer.valueOf(i16));
            return;
        }
        if (i16 <= 0) {
            m2.e("MicroMsg.Facing.MMPwdInputView", "hy: number length exceed min length: %d", Integer.valueOf(i16));
            return;
        }
        if (i16 == this.f94610h) {
            m2.j("MicroMsg.Facing.MMPwdInputView", "hy: already correct length. quit", null);
            a(null);
            return;
        }
        this.f94608f.removeAllViews();
        this.f94610h = i16;
        this.f94609g = new FaceNumberItemView[i16];
        for (int i18 = 0; i18 < i16; i18++) {
            FaceNumberItemView faceNumberItemView = (FaceNumberItemView) View.inflate(getContext(), R.layout.aaf, null);
            faceNumberItemView.setImageResource(R.drawable.c28);
            if (i18 == 0) {
                dimensionPixelSize = (getResources().getDimensionPixelSize(R.dimen.wz) + a.b(getContext(), 48)) / 2;
                i17 = 3;
            } else if (i18 == i16 - 1) {
                dimensionPixelSize = (getResources().getDimensionPixelSize(R.dimen.wz) + a.b(getContext(), 48)) / 2;
                i17 = 5;
            } else {
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.wz);
                i17 = 17;
            }
            faceNumberItemView.setGravity(i17);
            this.f94609g[i18] = faceNumberItemView;
            this.f94608f.addView(faceNumberItemView, new ViewGroup.LayoutParams(dimensionPixelSize, getResources().getDimensionPixelSize(R.dimen.wy)));
        }
    }

    public FaceNumberView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f94606d = null;
        this.f94609g = null;
        this.f94610h = 0;
        ViewGroup viewGroup = (ViewGroup) View.inflate(getContext(), R.layout.aae, null);
        this.f94608f = viewGroup;
        addView(viewGroup);
        this.f94611i = AnimationUtils.loadAnimation(getContext(), R.anim.d1);
    }
}
