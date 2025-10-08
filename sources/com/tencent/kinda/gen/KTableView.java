package com.tencent.kinda.gen;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public interface KTableView extends KView {
    void setCells(ArrayList<KTableViewCellManager> arrayList);

    void setEnableFooterRefreshView(boolean z16);

    void setFooterRefreshViewLoadMoreCallbackImpl(VoidCallback voidCallback);

    void setOnBeginScrollCallbackImpl(VoidCallback voidCallback);

    void setSelection(int i16);

    void setSelectionFromTop(int i16, int i17);

    void smoothScrollToPosition(int i16);
}
