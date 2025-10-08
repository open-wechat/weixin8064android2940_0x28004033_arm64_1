package com.tencent.mm.plugin.card.ui;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.model.CardGiftInfo;

/* loaded from: classes13.dex */
public class m1 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardGiftReceiveUI f89697d;

    public m1(CardGiftReceiveUI cardGiftReceiveUI) {
        this.f89697d = cardGiftReceiveUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f89697d.f89449g.N.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (CardGiftInfo.AccepterItem) this.f89697d.f89449g.N.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        n1 n1Var;
        ImageView imageView;
        CardGiftReceiveUI cardGiftReceiveUI = this.f89697d;
        CardGiftInfo.AccepterItem accepterItem = (CardGiftInfo.AccepterItem) cardGiftReceiveUI.f89449g.N.get(i16);
        if (view == null) {
            view = View.inflate(cardGiftReceiveUI, R.layout.f44401pi, null);
            n1Var = new n1(cardGiftReceiveUI);
            n1Var.f89707a = (ImageView) view.findViewById(R.id.hah);
            n1Var.f89708b = (TextView) view.findViewById(R.id.okr);
            n1Var.f89709c = (TextView) view.findViewById(R.id.okt);
            n1Var.f89710d = (TextView) view.findViewById(R.id.oks);
            view.setTag(n1Var);
        } else {
            n1Var = (n1) view.getTag();
        }
        if (accepterItem != null) {
            String str = accepterItem.f89304g;
            if (str != null && (imageView = n1Var.f89707a) != null && !TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(str)) {
                    imageView.setImageResource(R.drawable.cbt);
                } else {
                    wu0.f fVar = new wu0.f();
                    fVar.f417286g = vj0.b.D();
                    fVar.f417285f = gm1.q.m(str);
                    fVar.f417281b = true;
                    fVar.f417299t = true;
                    fVar.f417300u = 3;
                    fVar.f417280a = true;
                    fVar.f417290k = 34;
                    fVar.f417289j = 34;
                    fVar.f417294o = R.drawable.cbt;
                    vu0.a.b().h(str, imageView, fVar.a());
                }
            }
            n1Var.f89708b.setText(accepterItem.f89303f);
            n1Var.f89709c.setText(accepterItem.f89301d);
            n1Var.f89710d.setText(accepterItem.f89302e + cardGiftReceiveUI.getContext().getString(R.string.ask));
        }
        return view;
    }
}
