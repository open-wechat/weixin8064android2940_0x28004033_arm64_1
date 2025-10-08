package com.tencent.mm.ui;

import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class rg implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SearchBarUI f196556d;

    public rg(SearchBarUI searchBarUI) {
        this.f196556d = searchBarUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        View currentFocus;
        SearchBarUI searchBarUI = this.f196556d;
        LinkedList linkedList = searchBarUI.f185009y;
        if (!linkedList.isEmpty()) {
            linkedList.clear();
            searchBarUI.supportInvalidateOptionsMenu();
        }
        xg xgVar = new xg(searchBarUI);
        searchBarUI.A = xgVar;
        xgVar.setSearchViewListener(searchBarUI);
        searchBarUI.A.setHint(searchBarUI.getResources().getString(R.string.k2_));
        searchBarUI.getSupportActionBar().y(searchBarUI.A);
        InputMethodManager inputMethodManager = (InputMethodManager) searchBarUI.getSystemService("input_method");
        if (inputMethodManager != null && (currentFocus = searchBarUI.getCurrentFocus()) != null && currentFocus.getWindowToken() != null) {
            inputMethodManager.toggleSoftInput(0, 2);
        }
        return false;
    }
}
