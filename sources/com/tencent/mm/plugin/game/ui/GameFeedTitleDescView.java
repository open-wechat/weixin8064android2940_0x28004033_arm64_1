package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class GameFeedTitleDescView extends LinearLayout implements r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f132404d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f132405e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f132406f;

    public GameFeedTitleDescView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(String str, String str2, LinkedList linkedList) {
        if (x8.K0(str) && x8.K0(str2)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (x8.L0(linkedList)) {
            this.f132406f.setVisibility(8);
            if (x8.K0(str)) {
                this.f132404d.setVisibility(8);
            } else {
                this.f132404d.setText(str);
                this.f132404d.setVisibility(0);
            }
        } else {
            this.f132406f.setVisibility(0);
            while (this.f132406f.getChildCount() < linkedList.size() + 1) {
                ImageView imageView = new ImageView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.f36647gk), getResources().getDimensionPixelSize(R.dimen.f36647gk));
                layoutParams.setMargins(0, 0, getResources().getDimensionPixelSize(R.dimen.f36641ge), 0);
                layoutParams.gravity = 16;
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                this.f132406f.addView(imageView, 0, layoutParams);
            }
            int i16 = 0;
            while (i16 < linkedList.size()) {
                vv2.m0 m0Var = (vv2.m0) linkedList.get(i16);
                ImageView imageView2 = (ImageView) this.f132406f.getChildAt(i16);
                aw2.y yVarA = aw2.y.a();
                String str3 = m0Var.f386603d;
                yVarA.getClass();
                aw2.v vVar = new aw2.v();
                vVar.f10144c = true;
                yVarA.e(imageView2, str3, vVar.a(), null);
                imageView2.setVisibility(0);
                i16++;
            }
            while (i16 < this.f132406f.getChildCount() - 1) {
                int i17 = i16 + 1;
                View childAt = this.f132406f.getChildAt(i16);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameFeedTitleDescView", "setData", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(childAt, "com/tencent/mm/plugin/game/ui/GameFeedTitleDescView", "setData", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                i16 = i17;
            }
            if (!x8.K0(str)) {
                ((TextView) this.f132406f.getChildAt(i16)).setText(str);
            }
            this.f132404d.setVisibility(8);
        }
        if (x8.K0(str2)) {
            this.f132405e.setVisibility(8);
        } else {
            this.f132405e.setText(str2);
            this.f132405e.setVisibility(0);
        }
        if ((x8.K0(str) ? (char) 0 : this.f132404d.getPaint().measureText(str) > ((float) ((aw2.f.h(getContext()) - ((ViewGroup) getParent()).getPaddingLeft()) - ((ViewGroup) getParent()).getPaddingRight())) ? (char) 2 : (char) 1) > 1) {
            this.f132405e.setMaxLines(1);
        } else {
            this.f132405e.setMaxLines(2);
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f45199bg2, (ViewGroup) this, true);
        this.f132406f = (LinearLayout) viewInflate.findViewById(R.id.ovb);
        this.f132404d = (TextView) viewInflate.findViewById(R.id.obc);
        this.f132405e = (TextView) viewInflate.findViewById(R.id.f40666cu2);
    }
}
