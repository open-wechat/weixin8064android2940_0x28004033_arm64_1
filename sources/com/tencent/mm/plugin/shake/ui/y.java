package com.tencent.mm.plugin.shake.ui;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.r9;
import com.tenpay.android.wechat.PayuSecureEncrypt;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import nt0.x7;

/* loaded from: classes9.dex */
public class y extends r9 {

    /* renamed from: o, reason: collision with root package name */
    public int f152600o;

    /* renamed from: p, reason: collision with root package name */
    public rw4.e f152601p;

    /* renamed from: q, reason: collision with root package name */
    public rw4.g f152602q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ ShakeItemListUI f152603r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ShakeItemListUI shakeItemListUI, ShakeItemListUI shakeItemListUI2) {
        super(shakeItemListUI2, new eq3.r());
        this.f152603r = shakeItemListUI;
        this.f152600o = 0;
        this.f152601p = null;
        this.f152602q = new rw4.g(15, new v(this));
        o();
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        eq3.r rVar = (eq3.r) obj;
        if (rVar == null) {
            rVar = new eq3.r();
        }
        if (cursor != null) {
            rVar.convertFrom(cursor);
        }
        return rVar;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        x xVar;
        View viewInflate;
        if (this.f152601p == null) {
            this.f152601p = new w(this);
        }
        rw4.g gVar = this.f152602q;
        if (gVar != null) {
            gVar.b(i16, this.f152601p);
        }
        if (view == null) {
            xVar = new x(this);
            viewInflate = View.inflate(this.f196425e, R.layout.cmk, null);
            xVar.f152588a = (ImageView) viewInflate.findViewById(R.id.k5l);
            xVar.f152589b = (TextView) viewInflate.findViewById(R.id.k5r);
            xVar.f152591d = (TextView) viewInflate.findViewById(R.id.k5o);
            xVar.f152592e = (ImageView) viewInflate.findViewById(R.id.k5t);
            xVar.f152593f = (TextView) viewInflate.findViewById(R.id.k5m);
            xVar.f152594g = (TextView) viewInflate.findViewById(R.id.k5u);
            xVar.f152595h = (ImageView) viewInflate.findViewById(R.id.k5w);
            xVar.f152596i = (TextView) viewInflate.findViewById(R.id.mrx);
            xVar.f152590c = viewInflate.findViewById(R.id.m4c);
            xVar.f152597j = (LinearLayout) viewInflate.findViewById(R.id.mqt);
            xVar.f152598k = (TextView) viewInflate.findViewById(R.id.mqu);
            viewInflate.setTag(xVar);
        } else {
            xVar = (x) view.getTag();
            viewInflate = view;
        }
        eq3.r rVar = (eq3.r) getItem(i16);
        if (rVar == null) {
            xVar.a();
            return viewInflate;
        }
        xVar.a();
        int i17 = rVar.field_type;
        if (4 == i17 || (jq3.z.d(i17) && 6 != rVar.field_type)) {
            if (4 != rVar.field_type) {
                xVar.f152588a.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            f1.b(xVar.f152588a, rVar.field_sns_bgurl, R.raw.app_attach_file_icon_webpage, false);
        } else if (11 == rVar.field_type) {
            this.f152603r.f152347n.g(rVar.D0(), xVar.f152588a);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(xVar.f152588a, rVar.field_username);
        }
        xVar.f152588a.setVisibility(0);
        int i18 = rVar.field_type;
        if (7 == i18 || 10 == i18 || 12 == i18 || 13 == i18 || (8 == i18 && x8.K0(rVar.field_nickname) && x8.K0(rVar.field_username))) {
            if (8 == rVar.field_type) {
                xVar.f152598k.setText(rVar.field_distance);
            } else {
                xVar.f152598k.setText(rVar.field_nickname);
            }
            xVar.f152598k.setVisibility(0);
            xVar.f152597j.setVisibility(8);
            return viewInflate;
        }
        xVar.f152598k.setVisibility(8);
        xVar.f152597j.setVisibility(0);
        if (8 == rVar.field_type && x8.K0(rVar.field_nickname)) {
            rVar.field_nickname = rVar.field_distance;
            rVar.field_distance = rVar.field_username;
        }
        String str = rVar.field_nickname;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        TextView textView = xVar.f152589b;
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f196425e;
        float textSize = xVar.f152589b.getTextSize();
        ((w90.e) xVar2).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        xVar.f152589b.setVisibility(0);
        int paddingBottom = viewInflate.getPaddingBottom();
        viewInflate.setPadding(viewInflate.getPaddingLeft(), viewInflate.getPaddingTop(), viewInflate.getPaddingRight(), paddingBottom);
        int i19 = rVar.field_type;
        if (i19 == 1 || i19 == 2 || i19 == 3) {
            xVar.f152596i.setText(rVar.field_nickname);
            xVar.f152596i.setVisibility(0);
            return viewInflate;
        }
        View view2 = xVar.f152590c;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeItemListUI$ShakeItemListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/shake/ui/ShakeItemListUI$ShakeItemListAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        xVar.f152593f.setText(rVar.field_distance);
        xVar.f152593f.setVisibility(0);
        String str2 = rVar.field_signature;
        if (str2 == null || str2.trim().equals("")) {
            xVar.f152594g.setVisibility(8);
        } else {
            xVar.f152594g.setVisibility(0);
            TextView textView2 = xVar.f152594g;
            x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = this.f196425e;
            String str3 = rVar.field_signature;
            float textSize2 = xVar.f152589b.getTextSize();
            ((w90.e) xVar3).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str3, textSize2));
        }
        int i26 = rVar.field_sex;
        if (i26 == 1) {
            xVar.f152592e.setVisibility(0);
            xVar.f152592e.setImageDrawable(is4.a.i(this.f196425e, R.raw.ic_sex_male));
            xVar.f152592e.setContentDescription(this.f196425e.getString(R.string.f48292gr0));
        } else if (i26 == 2) {
            xVar.f152592e.setVisibility(0);
            xVar.f152592e.setImageDrawable(is4.a.i(this.f196425e, R.raw.ic_sex_female));
            xVar.f152592e.setContentDescription(this.f196425e.getString(R.string.cea));
        } else {
            xVar.f152592e.setVisibility(8);
        }
        d3 d3VarN = ((o3) n8.b().r()).n(rVar.field_username, true);
        if (d3VarN == null || !d3VarN.u2()) {
            xVar.f152591d.setVisibility(8);
        } else {
            xVar.f152591d.setVisibility(0);
            if (d3.C3(rVar.field_reserved1)) {
                xVar.f152591d.setText(this.f196425e.getString(R.string.f48433h62));
            } else {
                xVar.f152591d.setText(this.f196425e.getString(R.string.h67));
            }
        }
        if (6 == rVar.field_type) {
            xVar.f152593f.setText(this.f196425e.getString(R.string.j2c));
            xVar.f152591d.setVisibility(8);
        }
        if (rVar.field_reserved1 == 0 || x7.b() == null) {
            xVar.f152595h.setVisibility(8);
        } else {
            xVar.f152595h.setVisibility(0);
            xVar.f152595h.setImageBitmap(com.tencent.mm.sdk.platformtools.j.a(((o24.d) x7.b()).b(rVar.field_reserved1, true), 2.0f));
            xVar.f152592e.setVisibility(8);
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        if (rg0.j1.a()) {
            int i16 = this.f152600o;
            if (i16 == -12) {
                eq3.s sVarMa = eq3.h0.ma();
                int intExtra = this.f152603r.getIntent().getIntExtra("_ibeacon_new_insert_size", 2);
                sVarMa.getClass();
                s(sVarMa.rawQuery("select shakeitem1.shakeItemID,shakeitem1.username,shakeitem1.nickname,shakeitem1.province,shakeitem1.city,shakeitem1.signature,shakeitem1.distance,shakeitem1.sex,shakeitem1.imgstatus,shakeitem1.hasHDImg,shakeitem1.insertBatch,shakeitem1.reserved1,shakeitem1.reserved2,shakeitem1.reserved3,shakeitem1.reserved4,shakeitem1.type,shakeitem1.lvbuffer,shakeitem1.regionCode,shakeitem1.snsFlag,shakeitem1.sns_bgurl from shakeitem1   where type = ? order by reserved2 desc, shakeItemID desc limit ? ", "11", "" + intExtra));
            } else if (i16 == 11) {
                s(eq3.h0.ma().rawQuery("select shakeitem1.shakeItemID,shakeitem1.username,shakeitem1.nickname,shakeitem1.province,shakeitem1.city,shakeitem1.signature,shakeitem1.distance,shakeitem1.sex,shakeitem1.imgstatus,shakeitem1.hasHDImg,shakeitem1.insertBatch,shakeitem1.reserved1,shakeitem1.reserved2,shakeitem1.reserved3,shakeitem1.reserved4,shakeitem1.type,shakeitem1.lvbuffer,shakeitem1.regionCode,shakeitem1.snsFlag,shakeitem1.sns_bgurl from shakeitem1   where type = ? order by reserved2 desc, shakeItemID desc ", "11"));
            } else if (i16 == 100) {
                s(eq3.h0.ma().rawQuery("select shakeitem1.shakeItemID,shakeitem1.username,shakeitem1.nickname,shakeitem1.province,shakeitem1.city,shakeitem1.signature,shakeitem1.distance,shakeitem1.sex,shakeitem1.imgstatus,shakeitem1.hasHDImg,shakeitem1.insertBatch,shakeitem1.reserved1,shakeitem1.reserved2,shakeitem1.reserved3,shakeitem1.reserved4,shakeitem1.type,shakeitem1.lvbuffer,shakeitem1.regionCode,shakeitem1.snsFlag,shakeitem1.sns_bgurl from shakeitem1   order by shakeItemID desc ", new String[0]));
            } else if (i16 == -6) {
                s(eq3.h0.ma().rawQuery("select shakeitem1.shakeItemID,shakeitem1.username,shakeitem1.nickname,shakeitem1.province,shakeitem1.city,shakeitem1.signature,shakeitem1.distance,shakeitem1.sex,shakeitem1.imgstatus,shakeitem1.hasHDImg,shakeitem1.insertBatch,shakeitem1.reserved1,shakeitem1.reserved2,shakeitem1.reserved3,shakeitem1.reserved4,shakeitem1.type,shakeitem1.lvbuffer,shakeitem1.regionCode,shakeitem1.snsFlag,shakeitem1.sns_bgurl from shakeitem1   where type = ? and insertBatch = ?  order by shakeItemID desc ", "8", "2"));
            } else if (i16 == -5) {
                s(eq3.h0.ma().rawQuery("select shakeitem1.shakeItemID,shakeitem1.username,shakeitem1.nickname,shakeitem1.province,shakeitem1.city,shakeitem1.signature,shakeitem1.distance,shakeitem1.sex,shakeitem1.imgstatus,shakeitem1.hasHDImg,shakeitem1.insertBatch,shakeitem1.reserved1,shakeitem1.reserved2,shakeitem1.reserved3,shakeitem1.reserved4,shakeitem1.type,shakeitem1.lvbuffer,shakeitem1.regionCode,shakeitem1.snsFlag,shakeitem1.sns_bgurl from shakeitem1   where type = ? and insertBatch = ?  order by shakeItemID desc ", "4", "2"));
            } else if (i16 == -1) {
                s(eq3.h0.ma().rawQuery("select shakeitem1.shakeItemID,shakeitem1.username,shakeitem1.nickname,shakeitem1.province,shakeitem1.city,shakeitem1.signature,shakeitem1.distance,shakeitem1.sex,shakeitem1.imgstatus,shakeitem1.hasHDImg,shakeitem1.insertBatch,shakeitem1.reserved1,shakeitem1.reserved2,shakeitem1.reserved3,shakeitem1.reserved4,shakeitem1.type,shakeitem1.lvbuffer,shakeitem1.regionCode,shakeitem1.snsFlag,shakeitem1.sns_bgurl from shakeitem1   where type = ? and insertBatch = ?  order by reserved2 desc, shakeItemID desc ", "0", "2"));
            } else if (i16 == 0) {
                s(eq3.h0.ma().rawQuery("select shakeitem1.shakeItemID,shakeitem1.username,shakeitem1.nickname,shakeitem1.province,shakeitem1.city,shakeitem1.signature,shakeitem1.distance,shakeitem1.sex,shakeitem1.imgstatus,shakeitem1.hasHDImg,shakeitem1.insertBatch,shakeitem1.reserved1,shakeitem1.reserved2,shakeitem1.reserved3,shakeitem1.reserved4,shakeitem1.type,shakeitem1.lvbuffer,shakeitem1.regionCode,shakeitem1.snsFlag,shakeitem1.sns_bgurl from shakeitem1   where type = ? order by reserved2 desc, shakeItemID desc ", "0"));
            } else if (i16 == 4) {
                s(eq3.h0.ma().rawQuery("select shakeitem1.shakeItemID,shakeitem1.username,shakeitem1.nickname,shakeitem1.province,shakeitem1.city,shakeitem1.signature,shakeitem1.distance,shakeitem1.sex,shakeitem1.imgstatus,shakeitem1.hasHDImg,shakeitem1.insertBatch,shakeitem1.reserved1,shakeitem1.reserved2,shakeitem1.reserved3,shakeitem1.reserved4,shakeitem1.type,shakeitem1.lvbuffer,shakeitem1.regionCode,shakeitem1.snsFlag,shakeitem1.sns_bgurl from shakeitem1   where type = ? order by shakeItemID desc ", "4"));
            } else if (i16 == 5) {
                s(eq3.h0.ma().rawQuery("select shakeitem1.shakeItemID,shakeitem1.username,shakeitem1.nickname,shakeitem1.province,shakeitem1.city,shakeitem1.signature,shakeitem1.distance,shakeitem1.sex,shakeitem1.imgstatus,shakeitem1.hasHDImg,shakeitem1.insertBatch,shakeitem1.reserved1,shakeitem1.reserved2,shakeitem1.reserved3,shakeitem1.reserved4,shakeitem1.type,shakeitem1.lvbuffer,shakeitem1.regionCode,shakeitem1.snsFlag,shakeitem1.sns_bgurl from shakeitem1   where type in (?, ?, ?, ?, ?) order by shakeItemID desc ", "7", "6", "8", "9", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "12"));
            }
            notifyDataSetChanged();
        }
    }
}
