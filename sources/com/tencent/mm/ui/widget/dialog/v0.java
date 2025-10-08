package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import tw4.h4;
import tw4.s4;

/* loaded from: classes6.dex */
public class v0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198615d;

    public v0(i1 i1Var) {
        this.f198615d = i1Var;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        s4 s4Var;
        i1 i1Var = this.f198615d;
        if (i16 >= i1Var.M.size()) {
            return false;
        }
        h4 h4Var = (h4) ((ArrayList) i1Var.M.f367632d).get(i16);
        if (h4Var != null && h4Var.f367662r) {
            return false;
        }
        if (i16 < i1Var.M.size() && (s4Var = i1Var.f198479v) != null) {
            s4Var.a(i1Var.M.getItem(i16), i16);
        }
        i1Var.f198462l1.notifyDataSetChanged();
        return false;
    }
}
