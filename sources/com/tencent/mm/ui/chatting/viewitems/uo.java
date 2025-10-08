package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.res.Resources;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class uo {
    public uo(zi ziVar) throws Resources.NotFoundException {
        Context context = ziVar.getContext();
        TextView textView = new TextView(context, null, R.style.f49649er);
        textView.setBackgroundResource(R.drawable.f38033nv);
        textView.setId(R.id.bqw);
        textView.setVisibility(8);
        int dimensionPixelSize = textView.getResources().getDimensionPixelSize(R.dimen.f36742ja);
        int iH = is4.a.h(context, R.dimen.f36742ja);
        if (iH != dimensionPixelSize) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemStackMsgContainerHandler", "warn!!! cacheSize:%s sysSize:%s", Integer.valueOf(iH), Integer.valueOf(dimensionPixelSize));
        }
        textView.setTextSize(0, dimensionPixelSize);
        textView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_5));
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        textView.setPadding(context.getResources().getDimensionPixelSize(R.dimen.f36384j), context.getResources().getDimensionPixelSize(R.dimen.j_), context.getResources().getDimensionPixelSize(R.dimen.f36384j), context.getResources().getDimensionPixelSize(R.dimen.j_));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, is4.a.h(context, R.dimen.f36511cs));
        layoutParams.addRule(4, R.id.f40375br1);
        layoutParams.addRule(19, R.id.f40375br1);
        layoutParams.addRule(21, -1);
        layoutParams.setMargins(context.getResources().getDimensionPixelSize(R.dimen.f36677hf), 0, context.getResources().getDimensionPixelSize(R.dimen.f36677hf), 0);
        ziVar.addView(textView, layoutParams);
    }
}
