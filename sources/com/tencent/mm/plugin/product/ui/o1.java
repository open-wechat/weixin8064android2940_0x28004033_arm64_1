package com.tencent.mm.plugin.product.ui;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class o1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductUI f144519d;

    public o1(MallProductUI mallProductUI) {
        this.f144519d = mallProductUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws Resources.NotFoundException {
        MallProductUI mallProductUI = this.f144519d;
        String[] stringArray = mallProductUI.getResources().getStringArray(R.array.z);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            arrayList.add(str);
        }
        if ((mallProductUI.f144457w.d().f144540a & 1) > 0) {
            arrayList.add(mallProductUI.getString(R.string.gs1));
        }
        tw4.e1.h(mallProductUI.getContext(), null, (String[]) arrayList.toArray(new String[arrayList.size()]), null, false, new n1(this));
        return true;
    }
}
