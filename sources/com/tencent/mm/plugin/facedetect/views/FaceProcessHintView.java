package com.tencent.mm.plugin.facedetect.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.model.b0;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;

/* loaded from: classes3.dex */
public class FaceProcessHintView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public b0 f94612d;

    /* renamed from: e, reason: collision with root package name */
    public final Animation f94613e;

    public FaceProcessHintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setCurrentProcessing(int i16) {
        TextView textView = (TextView) getChildAt(i16).findViewById(R.id.f40629co2);
        textView.setTextColor(getResources().getColor(R.color.aaw));
        textView.setBackgroundResource(R.drawable.f38239ta);
    }

    public void setDataAndInvalidate(b0 b0Var) {
        this.f94612d = b0Var;
        if (b0Var == null || b0Var.f94460c <= 0) {
            m2.e("MicroMsg.FaceProcessHintView", "hy: model invalid", null);
            return;
        }
        removeAllViews();
        int i16 = 0;
        while (i16 < this.f94612d.f94460c) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.aah, (ViewGroup) null, false);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            i16++;
            ((TextView) viewInflate.findViewById(R.id.f40629co2)).setText("" + i16);
            addView(viewInflate, layoutParams);
        }
        View viewFindViewById = getChildAt(getChildCount() - 1).findViewById(R.id.dob);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/facedetect/views/FaceProcessHintView", "setDataAndInvalidate", "(Lcom/tencent/mm/plugin/facedetect/model/FaceDetectProcessModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/facedetect/views/FaceProcessHintView", "setDataAndInvalidate", "(Lcom/tencent/mm/plugin/facedetect/model/FaceDetectProcessModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setCurrentProcessing(0);
        invalidate();
    }

    public FaceProcessHintView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f94612d = null;
        this.f94613e = null;
        setOrientation(0);
        setMinimumHeight(j.d(getContext(), 36.0f));
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.f34623b5);
        this.f94613e = animationLoadAnimation;
        animationLoadAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
    }
}
