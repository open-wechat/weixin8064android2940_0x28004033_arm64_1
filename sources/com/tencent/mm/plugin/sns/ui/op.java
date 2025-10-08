package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public class op extends com.tencent.mm.ui.r9 {

    /* renamed from: o, reason: collision with root package name */
    public final Context f160147o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f160148p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ SnsTagPartlyUI f160149q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op(SnsTagPartlyUI snsTagPartlyUI, Context context) {
        super(context, new com.tencent.mm.plugin.sns.storage.l2());
        this.f160149q = snsTagPartlyUI;
        this.f160148p = false;
        this.f160147o = context;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
        com.tencent.mm.plugin.sns.storage.l2 l2Var = (com.tencent.mm.plugin.sns.storage.l2) obj;
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
        if (l2Var == null) {
            l2Var = new com.tencent.mm.plugin.sns.storage.l2();
        }
        l2Var.convertFrom(cursor);
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
        return l2Var;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        View viewInflate;
        np npVar;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
        if (view == null) {
            npVar = new np(this);
            viewInflate = View.inflate(this.f160147o, R.layout.c8w, null);
            npVar.f160038a = (TextView) viewInflate.findViewById(R.id.nwz);
            npVar.f160039b = (TextView) viewInflate.findViewById(R.id.nbp);
            npVar.f160040c = (Button) viewInflate.findViewById(R.id.crz);
            viewInflate.setTag(npVar);
        } else {
            viewInflate = view;
            npVar = (np) view.getTag();
        }
        if (p(i16)) {
            npVar.f160038a.setText(R.string.f49069jo4);
            npVar.f160039b.setVisibility(8);
            npVar.f160040c.setVisibility(8);
        } else {
            com.tencent.mm.plugin.sns.storage.l2 l2Var = (com.tencent.mm.plugin.sns.storage.l2) getItem(i16);
            npVar.f160038a.setText(l2Var.field_tagName + "");
            npVar.f160039b.setVisibility(0);
            npVar.f160039b.setText(" (" + l2Var.field_count + ") ");
            npVar.f160040c.setVisibility(this.f160148p ? 0 : 8);
            Button button = npVar.f160040c;
            int i17 = SnsTagPartlyUI.f157666i;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
            View.OnClickListener onClickListener = this.f160149q.f157670h;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI");
            button.setOnClickListener(onClickListener);
            npVar.f160040c.setTag(Integer.valueOf(i16));
        }
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public int m() {
        SnsMethodCalculate.markStartTimeMs("getVirtualCount", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
        SnsMethodCalculate.markEndTimeMs("getVirtualCount", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
        return 1;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        SnsMethodCalculate.markStartTimeMs("initCursor", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
        c();
        q();
        SnsMethodCalculate.markEndTimeMs("initCursor", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
        s(com.tencent.mm.plugin.sns.model.l4.Mc().R0());
        notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$TagAdapter");
    }
}
