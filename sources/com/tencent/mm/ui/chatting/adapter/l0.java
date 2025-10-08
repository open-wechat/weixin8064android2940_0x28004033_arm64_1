package com.tencent.mm.ui.chatting.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l0 extends c2 {

    /* renamed from: f */
    public static i0 f186795f;

    /* renamed from: g */
    public static j0 f186796g;

    /* renamed from: d */
    public final Context f186797d;

    /* renamed from: e */
    public String f186798e;

    public l0(Context context, j0 j0Var) {
        f186796g = j0Var;
        this.f186797d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ArrayList arrayList;
        j0 j0Var = f186796g;
        int size = (j0Var == null || (arrayList = ((com.tencent.mm.ui.chatting.presenter.s) j0Var).f190000i) == null) ? 0 : arrayList.size();
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(f186796g == null);
        objArr[1] = Integer.valueOf(size);
        m2.j("MicroMsg.MediaHistoryListAdapter", " null == mIDetail?%s getItemCount:%s", objArr);
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((com.tencent.mm.ui.chatting.presenter.s) f186796g).i(i16).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0149  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r10, int r11) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.adapter.l0.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        if (i16 != Integer.MAX_VALUE) {
            return i16 == 2147483646 ? new b0(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bcc, viewGroup, false)) : f186796g.c(viewGroup, i16);
        }
        h3 h3VarE = f186796g.e(viewGroup, i16);
        return h3VarE == null ? new h0(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bdj, viewGroup, false)) : h3VarE;
    }
}
