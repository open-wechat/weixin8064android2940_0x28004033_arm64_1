package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.view.ChattingAvatarImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public abstract class g0 implements com.tencent.mm.ui.chatting.adapter.q {
    public static final int STATUS_EDIT = 1;
    public static final int STATUS_NORMAL = 0;
    private byte _hellAccFlag_;
    public ChattingAvatarImageView avatarIV;
    public a0 chattingItem;
    public CheckBox checkBox;
    public View clickArea;
    public View convertView;
    public View historyMsgTip;
    public View maskView;
    public View noMoreMsgTip;
    public ImageView stateIV;
    public TextView timeTV;
    public ProgressBar uploadingPB;
    public TextView userTV;
    private com.tencent.mm.ui.chatting.adapter.q chatHolder = com.tencent.mm.ui.chatting.adapter.p.f186801a;
    private yw0.n quoteView = null;

    public void create(View view) {
        this.convertView = view;
        this.timeTV = (TextView) view.findViewById(R.id.br1);
        this.avatarIV = (ChattingAvatarImageView) view.findViewById(R.id.bk1);
        this.historyMsgTip = view.findViewById(R.id.bm7);
        this.noMoreMsgTip = view.findViewById(R.id.bpw);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.clickArea = view.findViewById(R.id.bkg);
        this.stateIV = (ImageView) view.findViewById(R.id.bqx);
    }

    @Override // com.tencent.mm.ui.chatting.adapter.q
    public int getAdapterPosition() {
        return this.chatHolder.getAdapterPosition();
    }

    public com.tencent.mm.storage.i8 getCurrentMsgInfo(nx4.c cVar) {
        return gt.b(this.chatHolder, cVar);
    }

    public View getMainContainerView() {
        return this.clickArea;
    }

    public yw0.n getQuoteView() {
        return this.quoteView;
    }

    @Override // com.tencent.mm.ui.chatting.adapter.q
    public kotlinx.coroutines.x0 getViewHolderScope() {
        return this.chatHolder.getViewHolderScope();
    }

    public void resetChatBubbleWidth(View view, int i16) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = (int) (i16 / js4.e.f284028g);
            view.setLayoutParams(layoutParams);
            view.requestLayout();
        }
    }

    public void setChatHolder(com.tencent.mm.ui.chatting.adapter.q qVar) {
        this.chatHolder = qVar;
    }

    public void setChattingItem(a0 a0Var) {
        this.chattingItem = a0Var;
    }

    public void setQuoteView(yw0.n nVar) {
        this.quoteView = nVar;
    }

    public void showEditView(boolean z16) {
        int i16 = z16 ? 0 : 8;
        CheckBox checkBox = this.checkBox;
        if (checkBox != null && checkBox.getVisibility() != i16) {
            this.checkBox.setVisibility(i16);
        }
        View view = this.maskView;
        if (view == null || view.getVisibility() == i16) {
            return;
        }
        View view2 = this.maskView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder", "showEditView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/viewitems/ChattingItem$BaseViewHolder", "showEditView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
