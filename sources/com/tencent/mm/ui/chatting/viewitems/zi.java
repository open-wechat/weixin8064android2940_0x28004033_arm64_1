package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class zi extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public boolean f193199d;

    public zi(LayoutInflater layoutInflater, int i16) {
        Drawable drawable;
        super(layoutInflater.getContext());
        setClipChildren(false);
        r75.q1 q1Var = r75.q1.f343074a;
        TextView textView = (TextView) q1Var.c(getContext(), "com.tencent.mm.view.x2c.X2CTextView");
        textView = textView == null ? new TextView(getContext()) : textView;
        textView.setTextSize(0, is4.a.h(getContext(), R.dimen.f36742ja));
        textView.setPadding(0, is4.a.h(getContext(), R.dimen.f36506cn), 0, is4.a.h(getContext(), R.dimen.f36506cn));
        textView.setTextColor(is4.a.d(getContext(), R.color.f36062tk));
        textView.setGravity(17);
        textView.setText(R.string.b4v);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        textView.setId(R.id.bpw);
        layoutParams.setMargins(0, getResources().getDimensionPixelSize(R.dimen.i_), 0, getResources().getDimensionPixelSize(R.dimen.i_));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(textView, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemContainer", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(textView, "com/tencent/mm/ui/chatting/viewitems/ChattingItemContainer", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        addView(textView, layoutParams);
        View viewInflate = layoutInflater.inflate(R.layout.dba, (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        viewInflate.setId(R.id.bm7);
        layoutParams2.setMargins(0, getResources().getDimensionPixelSize(R.dimen.i_), 0, getResources().getDimensionPixelSize(R.dimen.i_));
        layoutParams2.addRule(3, R.id.bpw);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewInflate, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemContainer", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/ui/chatting/viewitems/ChattingItemContainer", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        addView(viewInflate, layoutParams2);
        TextView textView2 = (TextView) q1Var.c(getContext(), "com.tencent.mm.view.x2c.X2CTextView");
        textView2 = textView2 == null ? new TextView(getContext(), null, 0) : textView2;
        textView2.setId(R.id.f40375br1);
        int iH = is4.a.h(getContext(), R.dimen.f36742ja);
        int iH2 = is4.a.h(getContext(), R.dimen.f36742ja);
        if (iH2 != iH) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemContainer", "warn!!! cacheSize:%s sysSize:%s", Integer.valueOf(iH2), Integer.valueOf(iH));
        }
        textView2.setTextColor(is4.a.d(getContext(), R.color.f36135vm));
        textView2.setTextSize(0, iH);
        textView2.setGravity(1);
        textView2.setVisibility(8);
        textView2.setPadding(0, is4.a.b(getContext(), 11) + getResources().getDimensionPixelSize(R.dimen.i_), 0, is4.a.b(getContext(), 6) + getResources().getDimensionPixelSize(R.dimen.i_));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(3, R.id.bm7);
        layoutParams3.addRule(14);
        addView(textView2, layoutParams3);
        CheckBox checkBox = (CheckBox) q1Var.c(getContext(), "com.tencent.mm.view.x2c.X2CCheckBox");
        if (checkBox == null) {
            drawable = null;
            checkBox = new CheckBox(getContext(), null, 0);
        } else {
            drawable = null;
        }
        checkBox.setBackgroundResource(R.drawable.aoe);
        checkBox.setButtonDrawable(drawable);
        checkBox.setId(R.id.bkf);
        int iB = is4.a.b(getContext(), 24);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iB, iB);
        layoutParams4.setMargins(getResources().getDimensionPixelSize(R.dimen.f36735j3), getResources().getDimensionPixelSize(R.dimen.f36390p), -getResources().getDimensionPixelSize(R.dimen.f36462bl), 0);
        layoutParams4.addRule(3, R.id.f40375br1);
        layoutParams4.addRule(9);
        layoutParams4.width = iB;
        layoutParams4.height = iB;
        addView(checkBox, layoutParams4);
        View viewInflate2 = layoutInflater.inflate(i16, (ViewGroup) null);
        int id6 = viewInflate2.getId();
        if (-1 == id6) {
            id6 = R.id.bkj;
            viewInflate2.setId(R.id.bkj);
        }
        if (-1 == getId()) {
            setId(R.id.f40345bn1);
        }
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, R.id.f40375br1);
        layoutParams5.addRule(1, R.id.bkf);
        addView(viewInflate2, layoutParams5);
        View view = new View(getContext());
        view.setId(R.id.bpa);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemContainer", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemContainer", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams6.addRule(6, id6);
        layoutParams6.addRule(8, id6);
        addView(view, layoutParams6);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f193199d) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setInterceptTouchEvent(boolean z16) {
        this.f193199d = z16;
    }
}
