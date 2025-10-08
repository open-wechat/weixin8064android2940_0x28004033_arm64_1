package com.tencent.mm.ui.chatting.viewitems;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class hk implements tw4.u4 {
    public hk(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
    }

    @Override // tw4.u4
    public void a(View view) {
        TextView textView;
        if (view == null || (textView = (TextView) view.findViewById(R.id.obc)) == null) {
            return;
        }
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(ChattingItemDyeingTemplate.f190409u1.intValue(), textView.getPaddingTop(), ChattingItemDyeingTemplate.f190409u1.intValue(), textView.getPaddingBottom());
    }
}
