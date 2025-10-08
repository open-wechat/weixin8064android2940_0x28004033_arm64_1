package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.kinda.gen.KListView;
import com.tencent.kinda.gen.KListViewCallback;
import com.tencent.kinda.gen.KListViewOnScrollCallback;
import com.tencent.kinda.gen.KView;

/* loaded from: classes10.dex */
public class MMKListView extends MMKView<ListView> implements KListView {
    private MMListViewAdapter adapter;
    private KListViewCallback mListViewCallback;

    private void binding() {
        this.adapter = new MMListViewAdapter(this.mContext, this.mListViewCallback);
        getView().setAdapter((ListAdapter) this.adapter);
    }

    @Override // com.tencent.kinda.gen.KListView
    public void addFooter(KView kView) {
    }

    @Override // com.tencent.kinda.gen.KListView
    public void addHeader(KView kView) {
    }

    @Override // com.tencent.kinda.gen.KListView
    public boolean getShowScrollBar() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KListView
    public boolean getVertical() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KListView
    public void setImpl(KListViewCallback kListViewCallback) {
        this.mListViewCallback = kListViewCallback;
        binding();
    }

    @Override // com.tencent.kinda.gen.KListView
    public void setOnScrollCallback(KListViewOnScrollCallback kListViewOnScrollCallback) {
    }

    @Override // com.tencent.kinda.gen.KListView
    public void setShowScrollBar(boolean z16) {
    }

    @Override // com.tencent.kinda.gen.KListView
    public void setVertical(boolean z16) {
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKView
    public ListView createView(Context context) {
        return new ListView(context);
    }
}
