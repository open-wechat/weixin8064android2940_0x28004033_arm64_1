package com.tencent.mm.plugin.fav.ui.widget;

import a12.w;
import a12.x;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMTagPanel;
import java.util.Iterator;
import java.util.LinkedList;
import tw4.b7;
import tw4.t6;

/* loaded from: classes3.dex */
public class FavTagPanel extends MMTagPanel {
    public static final /* synthetic */ int Q = 0;
    public final LinkedList M;
    public x N;
    public final View.OnClickListener P;

    public FavTagPanel(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.M = new LinkedList();
        this.N = null;
        this.P = new w(this);
    }

    @Override // com.tencent.mm.ui.base.MMTagPanel
    public void m() {
    }

    public void setCallBack(x xVar) {
        this.N = xVar;
        super.setCallBack((t6) xVar);
    }

    public void setType(String str) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.FavTagPanel", "want to add type, but it is null or empty", null);
            return;
        }
        String strTrim = str.trim();
        LinkedList linkedList = this.M;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (strTrim.equals(((b7) it.next()).f367583a)) {
                m2.s("MicroMsg.FavTagPanel", "want to add type %s, but it exsited!", strTrim);
                return;
            }
        }
        linkedList.clear();
        b7 b7VarI = i();
        linkedList.add(b7VarI);
        t(b7VarI, strTrim, true);
        b7VarI.f367584b.setOnClickListener(this.P);
        removeViews(0, getChildCount() - 1);
        addView(b7VarI.f367584b, 0);
        h();
    }

    public void v(String str, String str2) {
        m2.j("MicroMsg.FavTagPanel", "[changeTag] origin = " + str + ", newTag = " + str2, null);
        if (x8.K0(str) || x8.K0(str2)) {
            m2.s("MicroMsg.FavTagPanel", "[changeTag] want to change tag, but it is null or empty", null);
            return;
        }
        int i16 = 0;
        while (true) {
            LinkedList linkedList = this.A;
            if (i16 >= linkedList.size()) {
                return;
            }
            b7 b7Var = (b7) linkedList.get(i16);
            m2.j("MicroMsg.FavTagPanel", "[changeTag] tagStr = " + b7Var.f367583a, null);
            if (str.equals(b7Var.f367583a)) {
                b7Var.f367583a = str2;
                b7Var.f367584b.invalidate();
                return;
            }
            i16++;
        }
    }

    public FavTagPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M = new LinkedList();
        this.N = null;
        this.P = new w(this);
    }
}
