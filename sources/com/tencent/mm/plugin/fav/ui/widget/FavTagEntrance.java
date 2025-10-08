package com.tencent.mm.plugin.fav.ui.widget;

import a12.r;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.o;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.o0;
import ht4.u0;
import java.util.List;
import r75.a0;
import vz1.d2;
import vz1.g4;
import w90.e;
import x90.x;

/* loaded from: classes3.dex */
public class FavTagEntrance extends LinearLayout implements o0, a0 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f95871d;

    /* renamed from: e, reason: collision with root package name */
    public long f95872e;

    /* renamed from: f, reason: collision with root package name */
    public String f95873f;

    public FavTagEntrance(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f95872e = -1L;
        this.f95873f = String.valueOf(-1L);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f95871d = (TextView) findViewById(R.id.nwk);
        setOnClickListener(new r(this));
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) throws Resources.NotFoundException {
        if (this.f95873f.equals(str)) {
            d2 d2VarV = ((o) ((g4) n0.c(g4.class))).Ta().v(this.f95872e);
            if (d2VarV == null) {
                m2.s("MicroMsg.FavTagEntrence", "id[%d] info is null, return", Long.valueOf(this.f95872e));
            } else {
                setTagContent(d2VarV.field_tagProto.f402530e);
            }
        }
    }

    public void setFavItemID(long j16) {
        this.f95872e = j16;
        this.f95873f = String.valueOf(j16);
    }

    public void setTagContent(List<String> list) throws Resources.NotFoundException {
        String str;
        if (this.f95871d == null) {
            return;
        }
        Context context = getContext();
        if (context == null || list == null || list.isEmpty()) {
            str = "";
        } else {
            str = list.get(0);
            String string = context.getResources().getString(R.string.cdk);
            for (int i16 = 1; i16 < list.size(); i16++) {
                str = str + string + list.get(i16);
            }
        }
        if (x8.K0(str)) {
            this.f95871d.setText("");
            this.f95871d.setHint(R.string.ca8);
            return;
        }
        TextView textView = this.f95871d;
        x xVar = (x) n0.c(x.class);
        Context context2 = getContext();
        float textSize = this.f95871d.getTextSize();
        ((e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str, textSize));
    }
}
