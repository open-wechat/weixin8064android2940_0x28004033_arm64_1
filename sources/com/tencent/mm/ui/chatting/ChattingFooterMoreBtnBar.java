package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.database.Cursor;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.openway.RepairerConfigChattingMoreMenuShareOpen;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class ChattingFooterMoreBtnBar extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public WeImageButton f186583d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageButton f186584e;

    /* renamed from: f, reason: collision with root package name */
    public WeImageButton f186585f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageButton f186586g;

    /* renamed from: h, reason: collision with root package name */
    public WeImageButton f186587h;

    /* renamed from: i, reason: collision with root package name */
    public WeImageButton f186588i;

    /* renamed from: m, reason: collision with root package name */
    public final HashSet f186589m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout.LayoutParams f186590n;

    public ChattingFooterMoreBtnBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186589m = new HashSet();
        setOrientation(0);
        setGravity(16);
        setBackground(lk.d(getContext(), R.attr.f35165gq));
        setBackgroundColor(context.getResources().getColor(R.color.f35331b));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, getResources().getDimensionPixelSize(R.dimen.f36734j2), 1.0f);
        this.f186590n = layoutParams;
        layoutParams.topMargin = is4.a.b(getContext(), 0);
        WeImageButton weImageButton = new WeImageButton(getContext());
        this.f186583d = weImageButton;
        weImageButton.setImageResource(R.drawable.f37961cy3);
        this.f186583d.setContentDescription(context.getString(R.string.n6t));
        this.f186583d.setScaleType(ImageView.ScaleType.CENTER);
        this.f186583d.setBackgroundResource(0);
        WeImageButton weImageButton2 = new WeImageButton(getContext());
        this.f186586g = weImageButton2;
        weImageButton2.setImageResource(R.drawable.f37957m1);
        this.f186586g.setScaleType(ImageView.ScaleType.CENTER);
        this.f186586g.setBackgroundResource(0);
        this.f186586g.setContentDescription(context.getString(R.string.b4o));
        WeImageButton weImageButton3 = new WeImageButton(getContext());
        this.f186585f = weImageButton3;
        weImageButton3.setImageResource(R.drawable.f37955lz);
        this.f186585f.setScaleType(ImageView.ScaleType.CENTER);
        this.f186585f.setBackgroundResource(0);
        this.f186585f.setContentDescription(context.getString(R.string.b4m));
        WeImageButton weImageButton4 = new WeImageButton(getContext());
        this.f186584e = weImageButton4;
        weImageButton4.setImageResource(R.drawable.f37956m0);
        this.f186584e.setScaleType(ImageView.ScaleType.CENTER);
        this.f186584e.setBackgroundResource(0);
        this.f186584e.setContentDescription(context.getString(R.string.b4n));
        WeImageButton weImageButton5 = new WeImageButton(getContext());
        this.f186588i = weImageButton5;
        weImageButton5.setImageResource(R.drawable.f37959cy2);
        this.f186588i.setScaleType(ImageView.ScaleType.CENTER);
        this.f186588i.setBackgroundResource(0);
        this.f186588i.setContentDescription(context.getString(R.string.b4q));
        WeImageButton weImageButton6 = new WeImageButton(getContext());
        this.f186587h = weImageButton6;
        weImageButton6.setImageResource(R.raw.icon_openmsg_regular);
        this.f186587h.setScaleType(ImageView.ScaleType.CENTER);
        this.f186587h.setBackgroundResource(0);
        this.f186587h.setContentDescription(context.getString(R.string.n6p));
        this.f186587h.setVisibility(8);
        a();
    }

    public void a() {
        removeAllViews();
        HashSet hashSet = this.f186589m;
        hashSet.clear();
        int i16 = bs.x.f17578h0;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigChattingMoreMenuShareOpen()) == 1) {
            addView(this.f186583d, this.f186590n);
            hashSet.add(0);
            addView(this.f186586g, this.f186590n);
            hashSet.add(4);
            addView(this.f186588i, this.f186590n);
            hashSet.add(6);
            addView(this.f186585f, this.f186590n);
            hashSet.add(3);
            addView(this.f186587h, this.f186590n);
            hashSet.add(5);
            return;
        }
        addView(this.f186583d, this.f186590n);
        hashSet.add(0);
        addView(this.f186586g, this.f186590n);
        hashSet.add(4);
        addView(this.f186585f, this.f186590n);
        hashSet.add(3);
        addView(this.f186587h, this.f186590n);
        hashSet.add(5);
        addView(this.f186584e, this.f186590n);
        hashSet.add(1);
    }

    public void b(int i16, View.OnClickListener onClickListener) {
        if (i16 == 0) {
            this.f186583d.setOnClickListener(onClickListener);
            return;
        }
        if (i16 == 1) {
            this.f186584e.setOnClickListener(onClickListener);
            return;
        }
        if (i16 == 3) {
            this.f186585f.setOnClickListener(onClickListener);
            return;
        }
        if (i16 == 4) {
            this.f186586g.setOnClickListener(onClickListener);
            return;
        }
        if (i16 == 5) {
            this.f186587h.setOnClickListener(onClickListener);
        } else if (i16 != 6) {
            com.tencent.mm.sdk.platformtools.m2.s("Ashu.ChattingFooterMoreBtnBar", "set button listener error button index %d", Integer.valueOf(i16));
        } else {
            this.f186588i.setOnClickListener(onClickListener);
        }
    }

    public void c(int i16) {
        boolean z16 = i16 > 0;
        this.f186583d.setClickable(z16);
        this.f186583d.setEnabled(z16);
        List<String> listM1 = bu0.x2.Ka().M1(25);
        bu0.x xVarKa = bu0.x2.Ka();
        xVarKa.getClass();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb6 = new StringBuilder();
        xVarKa.v2(sb6);
        xVarKa.e1(sb6);
        xVarKa.O0(sb6);
        xVarKa.G0(sb6, true);
        sb6.append(" order by ");
        sb6.append("rcontact.showHead asc,  case when length(rcontact.conRemarkPYFull) > 0 then upper(rcontact.conRemarkPYFull)  else upper(rcontact.quanPin) end asc,  case when length(rcontact.conRemark) > 0 then upper(rcontact.conRemark)  else upper(rcontact.quanPin) end asc,  upper(rcontact.quanPin) asc,  upper(rcontact.nickname) asc,  upper(rcontact.username) asc ");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getEnterpriseBizChatLst sql %s", string);
        Cursor cursorRawQuery = xVarKa.rawQuery(string, new String[0]);
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                do {
                    arrayList.add(cursorRawQuery.getString(0));
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
        }
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String strG0 = bu0.z.b(str).G0();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strG0)) {
                map.put(strG0, str);
            }
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (String str2 : listM1) {
            if (!bu0.z.j(str2)) {
                linkedList.add(str2);
            } else if (bu0.z.h(str2)) {
                String str3 = bu0.z.b(str2).field_enterpriseFather;
                if (!linkedList2.contains(str3)) {
                    ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).getClass();
                    if (bu0.z.i(str3)) {
                        linkedList2.add(str3);
                        String str4 = (String) map.get(str3);
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                            linkedList2.add(str4);
                        }
                    }
                }
            }
        }
        for (String str5 : map.values()) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str5) && !linkedList2.contains(str5)) {
                linkedList2.add(str5);
            }
        }
        linkedList.addAll(linkedList2);
        linkedList.size();
        if (linkedList.size() <= 0) {
            this.f186584e.setClickable(z16);
            this.f186584e.setEnabled(z16);
        }
        this.f186588i.setClickable(z16);
        this.f186588i.setEnabled(z16);
        this.f186585f.setClickable(z16);
        this.f186585f.setEnabled(z16);
        this.f186586g.setClickable(z16);
        this.f186586g.setEnabled(z16);
    }

    public HashSet<Integer> getShowBtnList() {
        return this.f186589m;
    }
}
