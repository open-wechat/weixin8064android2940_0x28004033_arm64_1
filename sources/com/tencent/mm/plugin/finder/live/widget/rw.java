package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.view.convert.FinderLiveSwitchRoleConvertFactory;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rw extends WxRecyclerAdapter {
    public rw(ArrayList arrayList, FinderLiveSwitchRoleConvertFactory finderLiveSwitchRoleConvertFactory) {
        super(finderLiveSwitchRoleConvertFactory, arrayList, false, 4, null);
    }
}
