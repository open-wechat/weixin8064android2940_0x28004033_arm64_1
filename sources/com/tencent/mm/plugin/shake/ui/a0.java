package com.tencent.mm.plugin.shake.ui;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.r9;
import java.util.GregorianCalendar;

/* loaded from: classes9.dex */
public class a0 extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public final Context f152483o;

    /* renamed from: p, reason: collision with root package name */
    public final LayoutInflater f152484p;

    /* renamed from: q, reason: collision with root package name */
    public int f152485q;

    public a0(Context context) {
        super(context, new eq3.t());
        this.f152485q = 20;
        this.f152483o = context;
        this.f152484p = LayoutInflater.from(context);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        eq3.t tVar = (eq3.t) obj;
        if (tVar == null) {
            tVar = new eq3.t();
        }
        tVar.convertFrom(cursor);
        return tVar;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        z zVar;
        View viewInflate;
        String quantityString;
        if (view == null) {
            viewInflate = this.f152484p.inflate(R.layout.cmn, viewGroup, false);
            zVar = new z(this);
            zVar.f152604a = (MMImageView) viewInflate.findViewById(R.id.mr5);
            zVar.f152605b = (TextView) viewInflate.findViewById(R.id.mr7);
            zVar.f152606c = (TextView) viewInflate.findViewById(R.id.f43126mr4);
            zVar.f152607d = (TextView) viewInflate.findViewById(R.id.mr6);
            viewInflate.setTag(zVar);
        } else {
            zVar = (z) view.getTag();
            viewInflate = view;
        }
        eq3.t tVar = (eq3.t) getItem(i16);
        f1.b(zVar.f152604a, tVar.field_thumburl, R.raw.app_attach_file_icon_webpage, false);
        boolean zK0 = x8.K0(tVar.field_title);
        Context context = this.f152483o;
        if (zK0) {
            zVar.f152605b.setVisibility(8);
        } else {
            TextView textView = zVar.f152605b;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = tVar.field_title;
            float textSize = zVar.f152605b.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
            zVar.f152605b.setVisibility(0);
        }
        if (x8.K0(tVar.field_desc)) {
            zVar.f152606c.setVisibility(8);
        } else {
            TextView textView2 = zVar.f152606c;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = tVar.field_desc;
            float textSize2 = zVar.f152606c.getTextSize();
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize2));
            zVar.f152606c.setVisibility(0);
        }
        TextView textView3 = zVar.f152607d;
        long j16 = tVar.field_createtime * 1000;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        if (j16 < 3600000) {
            quantityString = "";
        } else {
            long timeInMillis = gregorianCalendar.getTimeInMillis() - j16;
            long j17 = timeInMillis / 3600000;
            if (j17 == 0) {
                int i17 = (int) (timeInMillis / 60000);
                int i18 = i17 >= 1 ? i17 : 1;
                quantityString = context.getResources().getQuantityString(R.plurals.f45647k, i18, Integer.valueOf(i18));
            } else {
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
                long timeInMillis2 = j16 - gregorianCalendar2.getTimeInMillis();
                if (timeInMillis2 <= 0 || timeInMillis2 > 86400000) {
                    long timeInMillis3 = (j16 - gregorianCalendar2.getTimeInMillis()) + 86400000;
                    if (timeInMillis3 <= 0 || timeInMillis3 > 86400000) {
                        int i19 = (int) (timeInMillis / 86400000);
                        int i26 = i19 < 1 ? 1 : i19;
                        quantityString = context.getResources().getQuantityString(R.plurals.f45648l, i26, Integer.valueOf(i26));
                    } else {
                        quantityString = context.getString(R.string.fdi);
                    }
                } else {
                    int i27 = (int) j17;
                    int i28 = i27 < 1 ? 1 : i27;
                    quantityString = context.getResources().getQuantityString(R.plurals.f45646j, i28, Integer.valueOf(i28));
                }
            }
        }
        textView3.setText(quantityString);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        eq3.u uVarSa = eq3.h0.sa();
        s(uVarSa.f223181d.j("SELECT * FROM " + uVarSa.getTableName() + " ORDER BY rowid DESC LIMIT " + this.f152485q, null));
        notifyDataSetChanged();
    }
}
