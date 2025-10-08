package com.tencent.mm.plugin.masssend.ui;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.u4;
import com.tencent.mm.ui.BasePanelKeybordLayout;
import j43.c1;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class MassSendLayout extends BasePanelKeybordLayout {

    /* renamed from: n */
    public View f139760n;

    /* renamed from: o */
    public ChatFooter f139761o;

    /* renamed from: p */
    public final u4 f139762p;

    public MassSendLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f139762p = new c1(this);
        ((Activity) context).getWindow().setSoftInputMode(32);
    }

    @Override // com.tencent.mm.ui.BasePanelKeybordLayout
    public List<View> getPanelView() {
        return new ArrayList();
    }

    public void setChatFooter(ChatFooter chatFooter) {
        this.f139761o = chatFooter;
        u4 u4Var = this.f139762p;
        if (u4Var == null) {
            chatFooter.getClass();
            return;
        }
        LinkedList linkedList = (LinkedList) chatFooter.f179766u1;
        if (linkedList.contains(u4Var)) {
            return;
        }
        linkedList.add(u4Var);
    }

    public void setPanel(View view) {
        this.f139760n = view;
    }

    public MassSendLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f139762p = new c1(this);
        ((Activity) context).getWindow().setSoftInputMode(32);
    }
}
