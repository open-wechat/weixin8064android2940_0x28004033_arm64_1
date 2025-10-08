package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.kinda.gen.KListViewCallback;
import com.tencent.kinda.gen.KView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class MMListViewAdapter extends BaseAdapter {
    private static final String TAG = "MicroMsg.MMListViewAdapter";
    private Context mContext;
    private KListViewCallback mListViewCallback;

    public MMListViewAdapter(Context context, KListViewCallback kListViewCallback) {
        this.mContext = context;
        this.mListViewCallback = kListViewCallback;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mListViewCallback.getCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return this.mListViewCallback.getViewType(i16);
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        m2.j(TAG, "getView %s %s", Integer.valueOf(i16), view);
        MMKViewLayout mMKViewLayout = view != null ? (MMKViewLayout) view.getTag() : null;
        KView kViewFillData = this.mListViewCallback.fillData(i16, mMKViewLayout != null ? mMKViewLayout : null);
        MMKView mMKView = (MMKView) kViewFillData;
        mMKView.getView().setTag(kViewFillData);
        return mMKView.getView();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.mListViewCallback.getViewTypeCount();
    }
}
