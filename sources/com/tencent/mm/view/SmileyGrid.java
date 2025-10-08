package com.tencent.mm.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.pluginsdk.ui.k0;

/* loaded from: classes7.dex */
public class SmileyGrid extends GridView {

    /* renamed from: d, reason: collision with root package name */
    public final int f200133d;

    public SmileyGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f200133d = 20;
        int i16 = ChatFooterPanel.f179466e;
    }

    public int getSmileyType() {
        return this.f200133d;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
    }

    public void setCallback(i8 i8Var) {
    }

    public void setOnTextOperationListener(k0 k0Var) {
    }

    public void setScene(int i16) {
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        super.setAdapter(listAdapter);
    }
}
