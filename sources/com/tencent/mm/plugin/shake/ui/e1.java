package com.tencent.mm.plugin.shake.ui;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.r9;
import java.util.GregorianCalendar;

/* loaded from: classes9.dex */
public class e1 extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public final LayoutInflater f152504o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ ShakeTvHistoryListUI f152505p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(ShakeTvHistoryListUI shakeTvHistoryListUI, Context context) {
        super(context, new jq3.h0());
        this.f152505p = shakeTvHistoryListUI;
        this.f152504o = LayoutInflater.from(context);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        jq3.h0 h0Var = (jq3.h0) obj;
        if (h0Var == null) {
            h0Var = new jq3.h0();
        }
        h0Var.convertFrom(cursor);
        return h0Var;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        d1 d1Var;
        View viewInflate;
        String strD;
        if (view == null) {
            viewInflate = this.f152504o.inflate(R.layout.cmu, viewGroup, false);
            d1Var = new d1(this);
            d1Var.f152499a = (MMImageView) viewInflate.findViewById(R.id.ms6);
            d1Var.f152500b = (TextView) viewInflate.findViewById(R.id.ms8);
            d1Var.f152501c = (TextView) viewInflate.findViewById(R.id.ms7);
            viewInflate.setTag(d1Var);
        } else {
            d1Var = (d1) view.getTag();
            viewInflate = view;
        }
        jq3.h0 h0Var = (jq3.h0) getItem(i16);
        f1.b(d1Var.f152499a, h0Var.field_iconurl, 0, true);
        d1Var.f152500b.setText(h0Var.field_title);
        TextView textView = d1Var.f152501c;
        AppCompatActivity context = this.f152505p.getContext();
        long j16 = h0Var.field_createtime * 1000;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        if (j16 < 3600000) {
            strD = "";
        } else {
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
            long timeInMillis = j16 - gregorianCalendar2.getTimeInMillis();
            if (timeInMillis <= 0 || timeInMillis > 86400000) {
                long timeInMillis2 = (j16 - gregorianCalendar2.getTimeInMillis()) + 86400000;
                strD = (timeInMillis2 <= 0 || timeInMillis2 > 86400000) ? qp4.m1.d(context.getString(R.string.fcl), j16 / 1000) : context.getString(R.string.fdi);
            } else {
                strD = qp4.m1.d(context.getString(R.string.fcv), j16 / 1000);
            }
        }
        textView.setText(strD);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        s(eq3.h0.ya().f282264d.j("SELECT * FROM shaketvhistory ORDER BY createtime DESC", null));
        notifyDataSetChanged();
    }
}
