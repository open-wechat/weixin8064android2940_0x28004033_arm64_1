package com.tencent.mm.plugin.card.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.model.CardInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import wq4.s20;

/* loaded from: classes13.dex */
public class b extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final List f89553d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f89554e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public Context f89555f;

    public b(Context context) {
        this.f89555f = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f89553d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (CardInfo) ((ArrayList) this.f89553d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        a aVar;
        CardInfo cardInfo = (CardInfo) ((ArrayList) this.f89553d).get(i16);
        if (view == null) {
            view = View.inflate(this.f89555f, R.layout.f44372op, null);
            aVar = new a(this);
            aVar.f89540a = (RelativeLayout) view.findViewById(R.id.b99);
            aVar.f89541b = (ImageView) view.findViewById(R.id.b_w);
            aVar.f89542c = (TextView) view.findViewById(R.id.b8b);
            aVar.f89543d = (TextView) view.findViewById(R.id.f40262bb0);
            aVar.f89547h = (TextView) view.findViewById(R.id.nrk);
            aVar.f89548i = (TextView) view.findViewById(R.id.f40263bb1);
            aVar.f89544e = (ImageView) view.findViewById(R.id.bat);
            aVar.f89545f = (TextView) view.findViewById(R.id.b9b);
            aVar.f89546g = (TextView) view.findViewById(R.id.f40272bc4);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        if (cardInfo.c()) {
            aVar.f89541b.setVisibility(0);
            aVar.f89543d.setVisibility(0);
            aVar.f89547h.setVisibility(0);
            aVar.f89548i.setVisibility(8);
            aVar.f89542c.setVisibility(0);
            aVar.f89542c.setText(cardInfo.x0().f397568m);
            if (!cardInfo.W()) {
                aVar.f89543d.setText(cardInfo.x0().f397569n);
            } else if (cardInfo.x0().f397578s != null && cardInfo.x0().f397578s.size() == 1) {
                aVar.f89543d.setText(((s20) cardInfo.x0().f397578s.get(0)).f409521d);
            } else if (cardInfo.x0().f397578s != null && cardInfo.x0().f397578s.size() == 2) {
                aVar.f89543d.setText(((s20) cardInfo.x0().f397578s.get(0)).f409521d + "-" + ((s20) cardInfo.x0().f397578s.get(1)).f409521d);
            }
            if (cardInfo.x0().U == 1) {
                aVar.f89544e.setVisibility(0);
            } else {
                aVar.f89544e.setVisibility(8);
            }
            long j16 = cardInfo.field_begin_time;
            long j17 = cardInfo.field_end_time;
            if (j17 > 0 && j16 > 0) {
                aVar.f89547h.setText(this.f89555f.getString(R.string.aw6, um1.a0.f(j16) + "  -  " + um1.a0.f(cardInfo.field_end_time)));
                aVar.f89547h.setVisibility(0);
            } else if (j17 > 0) {
                aVar.f89547h.setText(this.f89555f.getString(R.string.aw5, um1.a0.f(j17)));
                aVar.f89547h.setVisibility(0);
            } else {
                aVar.f89547h.setText("");
                aVar.f89547h.setVisibility(8);
            }
            um1.g0.b(aVar.f89541b, cardInfo.x0().f397562e, this.f89555f.getResources().getDimensionPixelSize(R.dimen.f36999qr), R.drawable.cbt, true);
            if (cardInfo.x0().S == 1) {
                aVar.f89541b.setAlpha(255);
                aVar.f89546g.setVisibility(8);
                aVar.f89543d.setTextColor(this.f89555f.getResources().getColor(R.color.f35619h1));
                aVar.f89542c.setTextColor(this.f89555f.getResources().getColor(R.color.f35619h1));
                aVar.f89547h.setTextColor(this.f89555f.getResources().getColor(R.color.f36041sz));
            } else {
                aVar.f89546g.setText(cardInfo.x0().T);
                aVar.f89541b.setAlpha(90);
                aVar.f89546g.setVisibility(0);
                aVar.f89543d.setTextColor(this.f89555f.getResources().getColor(R.color.f36041sz));
                aVar.f89542c.setTextColor(this.f89555f.getResources().getColor(R.color.f36041sz));
                aVar.f89547h.setTextColor(this.f89555f.getResources().getColor(R.color.f36041sz));
            }
            int iIntValue = ((Integer) this.f89554e.get(cardInfo.field_card_tp_id)).intValue();
            if (iIntValue == 1) {
                aVar.f89545f.setText("");
                aVar.f89545f.setVisibility(8);
            } else {
                aVar.f89545f.setText("x" + iIntValue);
                aVar.f89545f.setVisibility(0);
            }
        } else {
            aVar.f89541b.setVisibility(8);
            aVar.f89543d.setVisibility(8);
            aVar.f89542c.setVisibility(8);
            aVar.f89547h.setVisibility(8);
            aVar.f89546g.setVisibility(8);
            aVar.f89545f.setVisibility(8);
            aVar.f89548i.setVisibility(0);
            aVar.f89540a.setBackgroundColor(this.f89555f.getResources().getColor(R.color.f35628hb));
            aVar.f89548i.setText(this.f89555f.getResources().getString(R.string.auh));
        }
        return view;
    }
}
