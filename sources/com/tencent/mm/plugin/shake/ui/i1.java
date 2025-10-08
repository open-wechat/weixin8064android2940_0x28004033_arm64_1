package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class i1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TVInfoUI f152530d;

    public i1(TVInfoUI tVInfoUI) {
        this.f152530d = tVInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = TVInfoUI.f152471r;
        TVInfoUI tVInfoUI = this.f152530d;
        tVInfoUI.getClass();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        linkedList.add(tVInfoUI.getString(R.string.lag));
        linkedList2.add(0);
        linkedList.add(tVInfoUI.getString(R.string.lah));
        linkedList2.add(1);
        if (tVInfoUI.getIntent().getBooleanExtra("key_is_favorite_item", false)) {
            String string = tVInfoUI.getIntent().getBooleanExtra("key_can_delete_favorite_item", true) ? tVInfoUI.getString(R.string.f46338t0) : "";
            tw4.e1.d(tVInfoUI, "", linkedList, linkedList2, string, false, new m1(tVInfoUI));
            return true;
        }
        linkedList.add(tVInfoUI.getString(R.string.hjg));
        linkedList2.add(2);
        tw4.e1.d(tVInfoUI, "", linkedList, linkedList2, string, false, new m1(tVInfoUI));
        return true;
    }
}
