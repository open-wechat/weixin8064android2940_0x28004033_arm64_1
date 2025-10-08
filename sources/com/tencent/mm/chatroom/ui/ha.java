package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;
import android.widget.Button;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ha implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectDelMemberUI f61279d;

    public ha(SelectDelMemberUI selectDelMemberUI) {
        this.f61279d = selectDelMemberUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectDelMemberUI selectDelMemberUI = this.f61279d;
        String string = selectDelMemberUI.getString(R.string.i4c);
        int i16 = SelectDelMemberUI.f61027w;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(selectDelMemberUI.f61041r);
        com.tencent.mm.ui.widget.dialog.g0 g0VarT = tw4.e1.t(selectDelMemberUI, string, arrayList.size() <= 3 ? selectDelMemberUI.getString(R.string.o5r, com.tencent.mm.sdk.platformtools.x8.c1(selectDelMemberUI.U6(arrayList), "\u3001")) : selectDelMemberUI.getString(R.string.o5s, com.tencent.mm.sdk.platformtools.x8.c1(selectDelMemberUI.U6(arrayList.subList(0, 3)), "\u3001"), Integer.valueOf(arrayList.size())), new fa(this), new ga(this));
        g0VarT.f198406i.setMaxLines(4);
        Button button = g0VarT.f198404g;
        button.setText(R.string.o5o);
        button.setTextColor(selectDelMemberUI.getColor(R.color.f35373ac));
        return false;
    }
}
