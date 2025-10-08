package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.r9;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class q2 extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public int f134511o;

    /* renamed from: p, reason: collision with root package name */
    public int f134512p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ IPCallMsgUI f134513q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(IPCallMsgUI iPCallMsgUI, Context context, bz2.g gVar) {
        super(context, gVar);
        this.f134513q = iPCallMsgUI;
        new HashSet();
        this.f134511o = 10;
        this.f134512p = 10;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        bz2.g gVar = (bz2.g) obj;
        if (gVar == null) {
            gVar = new bz2.g();
        }
        gVar.convertFrom(cursor);
        return gVar;
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public long getItemId(int i16) {
        return ((bz2.g) getItem(i16)).systemRowid;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        View viewInflate;
        p2 p2Var;
        boolean z16;
        String str;
        int iO;
        bz2.g gVar = (bz2.g) getItem(i16);
        if (view == null || !(view.getTag() instanceof p2)) {
            viewInflate = ad.b(this.f196425e).inflate(R.layout.f45230bm0, (ViewGroup) null);
            p2Var = new p2(this);
            p2Var.f134503a = (TextView) viewInflate.findViewById(R.id.obg);
            p2Var.f134504b = (TextView) viewInflate.findViewById(R.id.cgq);
            p2Var.f134505c = (TextView) viewInflate.findViewById(R.id.o7m);
            viewInflate.setTag(p2Var);
        } else {
            p2Var = (p2) view.getTag();
            viewInflate = view;
        }
        p2Var.f134503a.setText(gVar.field_title);
        p2Var.f134504b.setText(gVar.field_content);
        TextView textView = p2Var.f134505c;
        IPCallMsgUI iPCallMsgUI = this.f134513q;
        AppCompatActivity context = iPCallMsgUI.getContext();
        long j16 = gVar.field_pushTime * 1000;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
        String str2 = (String) DateFormat.format(context.getString(R.string.f47982fc2), j16);
        if (str2.indexOf("-") > 0) {
            String str3 = str2.split("-")[0];
            String str4 = str2.split("-")[1];
            String[] stringArray = context.getResources().getStringArray(R.array.f34875af);
            ArrayList arrayList = new ArrayList();
            arrayList.add("");
            for (String str5 : stringArray) {
                arrayList.add(str5);
            }
            z16 = false;
            try {
                iO = x8.O(str3, 0);
            } catch (Exception unused) {
                iO = 0;
            }
            str = (str4 + " " + (iO < arrayList.size() ? (String) arrayList.get(iO) : "") + " ") + " " + ((String) DateFormat.format(context.getString(R.string.fcv), j16));
        } else {
            z16 = false;
            long timeInMillis = j16 - gregorianCalendar2.getTimeInMillis();
            if (timeInMillis <= 0 || timeInMillis > 86400000) {
                long timeInMillis2 = (j16 - gregorianCalendar2.getTimeInMillis()) + 86400000;
                str = (timeInMillis2 <= 0 || timeInMillis2 > 86400000) ? str2 + " " + ((String) DateFormat.format(context.getString(R.string.fcv), j16)) : context.getString(R.string.fdi) + " " + ((String) DateFormat.format(context.getString(R.string.fcv), j16));
            } else {
                str = "" + ((String) DateFormat.format(context.getString(R.string.fcv), j16));
            }
        }
        textView.setText(str);
        if (gVar.field_isRead == 1 ? true : z16) {
            p2Var.f134503a.setTextColor(iPCallMsgUI.getResources().getColor(R.color.f36110ux));
        } else {
            p2Var.f134503a.setTextColor(iPCallMsgUI.getResources().getColor(R.color.f36111uy));
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    @Override // com.tencent.mm.ui.r9, ht4.o0
    public synchronized void onNotifyChange(String str, ht4.u0 u0Var) {
        f();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        this.f134512p = com.tencent.mm.plugin.ipcall.model.r.sa().getCount();
        bz2.h hVarSa = com.tencent.mm.plugin.ipcall.model.r.sa();
        int i16 = this.f134511o;
        s(hVarSa.f18736d.l("IPCallMsg", bz2.h.f18735f, null, null, null, null, "pushTime desc limit " + i16));
        notifyDataSetChanged();
    }
}
