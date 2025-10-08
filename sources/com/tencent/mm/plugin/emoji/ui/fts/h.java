package com.tencent.mm.plugin.emoji.ui.fts;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.tools.m5;
import java.util.ArrayList;
import sb0.w2;
import tb0.z0;
import tw4.e1;

/* loaded from: classes10.dex */
public class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSEmojiDetailPageUI f92588d;

    public h(FTSEmojiDetailPageUI fTSEmojiDetailPageUI) {
        this.f92588d = fTSEmojiDetailPageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = FTSEmojiDetailPageUI.Q;
        FTSEmojiDetailPageUI fTSEmojiDetailPageUI = this.f92588d;
        fTSEmojiDetailPageUI.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (fTSEmojiDetailPageUI.f92570q) {
            arrayList.add(1);
            arrayList2.add(fTSEmojiDetailPageUI.getString(R.string.i8c));
        }
        arrayList.add(2);
        arrayList2.add(fTSEmojiDetailPageUI.getString(R.string.byh));
        if (fTSEmojiDetailPageUI.f92568o == null) {
            fTSEmojiDetailPageUI.f92568o = new m5(fTSEmojiDetailPageUI.getContext());
        }
        m5 m5Var = fTSEmojiDetailPageUI.f92568o;
        m5Var.f197255f = new n(fTSEmojiDetailPageUI, arrayList, arrayList2);
        m5Var.f197256g = fTSEmojiDetailPageUI.P;
        a aVar = new a(fTSEmojiDetailPageUI);
        m5Var.f197257h = aVar;
        m5Var.f197254e.f198453d = aVar;
        AppCompatActivity context = fTSEmojiDetailPageUI.getContext();
        fTSEmojiDetailPageUI.f92568o.d();
        e1.a(context, null);
        ((w2) ((z0) n0.c(z0.class))).aa(fTSEmojiDetailPageUI.f92575v, fTSEmojiDetailPageUI.f92576w, fTSEmojiDetailPageUI.f92578y, 7, 0, 0, fTSEmojiDetailPageUI.f92577x);
        return true;
    }
}
