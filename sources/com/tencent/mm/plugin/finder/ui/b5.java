package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.widget.edit.FinderEditTextView;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class b5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderEditTextUI f121269d;

    public b5(FinderEditTextUI finderEditTextUI) {
        this.f121269d = finderEditTextUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws IllegalAccessException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(it, "it");
        FinderEditTextUI finderEditTextUI = this.f121269d;
        FinderEditTextView finderEditTextView = finderEditTextUI.f120879q;
        if (finderEditTextView == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        finderEditTextView.setTextCursorVisible(false);
        FinderEditTextView finderEditTextView2 = finderEditTextUI.f120879q;
        if (finderEditTextView2 == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        Bitmap bitmapW = com.tencent.mm.sdk.platformtools.x.W(finderEditTextView2);
        if (bitmapW != null) {
            com.tencent.mm.plugin.finder.assist.j9 j9Var = com.tencent.mm.plugin.finder.assist.j9.f96800a;
            String str = com.tencent.mm.plugin.finder.assist.j9.f96812m + "text_" + System.nanoTime() + ".tmp";
            com.tencent.mm.sdk.platformtools.x.z0(bitmapW, 80, Bitmap.CompressFormat.JPEG, str, true);
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            Intent intent = new Intent();
            intent.putExtra("postType", 7);
            intent.putExtra("hideDescEdit", true);
            intent.putExtra("postMediaList", arrayList);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).de(finderEditTextUI, intent);
            finderEditTextUI.finish();
        }
        return true;
    }
}
