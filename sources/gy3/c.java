package gy3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import nt0.b2;
import o10.d0;
import q10.t;
import rt.z;

/* loaded from: classes7.dex */
public class c implements com.tencent.mm.ui.contact.item.c {

    /* renamed from: a */
    public final /* synthetic */ d f257051a;

    public c(d dVar) {
        this.f257051a = dVar;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        SnsMethodCalculate.markStartTimeMs("inflateView", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem$SnsChatRoomViewItem");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ctd, viewGroup, false);
        d dVar = this.f257051a;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("createViewHolder", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
        SnsMethodCalculate.markEndTimeMs("createViewHolder", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.n6w);
        a aVar = dVar.H;
        aVar.f257044a = imageView;
        aVar.f257045b = (TextView) viewInflate.findViewById(R.id.n71);
        TextView textView = (TextView) viewInflate.findViewById(R.id.n6x);
        aVar.f257046c = textView;
        textView.setVisibility(8);
        aVar.f257047d = (TextView) viewInflate.findViewById(R.id.n70);
        aVar.f257048e = (CheckBox) viewInflate.findViewById(R.id.n6z);
        aVar.f257049f = (ImageView) viewInflate.findViewById(R.id.n6y);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
        boolean z16 = dVar.F;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
        if (z16) {
            aVar.f257049f.setImageDrawable(gk.e(context, R.raw.sns_label_more_btn, context.getResources().getColor(R.color.BW_50)));
            aVar.f257049f.setOnClickListener(new b(this));
            aVar.f257049f.setVisibility(0);
        } else {
            aVar.f257049f.setVisibility(8);
        }
        viewInflate.setTag(aVar);
        SnsMethodCalculate.markEndTimeMs("inflateView", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem$SnsChatRoomViewItem");
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, com.tencent.mm.ui.contact.item.d dVar) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem$SnsChatRoomViewItem");
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem$SnsChatRoomViewItem");
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, com.tencent.mm.ui.contact.item.b bVar, com.tencent.mm.ui.contact.item.d dVar, boolean z16, boolean z17) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("fillingViewItem", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem$SnsChatRoomViewItem");
        a aVar = (a) bVar;
        d dVar2 = (d) dVar;
        String str = dVar2.f193896y;
        if (str == null || str.length() <= 0) {
            aVar.f257044a.setImageResource(R.drawable.bhm);
        } else {
            ((w) ((z) n0.c(z.class))).ma(aVar.f257044a, dVar2.f193896y, 0.1f);
        }
        t tVar = (t) n0.c(t.class);
        CharSequence charSequence = dVar2.f193895x;
        TextView textView = aVar.f257045b;
        ((d0) tVar).getClass();
        e3.a(charSequence, textView);
        if (b2.P(dVar2.f193896y)) {
            Drawable drawable = context.getResources().getDrawable(R.raw.open_im_main_logo);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            aVar.f257045b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        } else {
            aVar.f257045b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        t tVar2 = (t) n0.c(t.class);
        CharSequence charSequence2 = dVar2.C;
        TextView textView2 = aVar.f257046c;
        ((d0) tVar2).getClass();
        e3.a(charSequence2, textView2);
        t tVar3 = (t) n0.c(t.class);
        CharSequence charSequence3 = dVar2.B;
        TextView textView3 = aVar.f257047d;
        ((d0) tVar3).getClass();
        e3.a(charSequence3, textView3);
        d dVar3 = this.f257051a;
        if (dVar3.f193914e) {
            if (z16) {
                aVar.f257048e.setChecked(true);
                aVar.f257048e.setEnabled(false);
                aVar.f257048e.setBackgroundResource(oj.C() ? R.raw.checkbox_selected_grey_dark : R.raw.checkbox_selected_grey);
            } else {
                aVar.f257048e.setChecked(z17);
                aVar.f257048e.setEnabled(true);
            }
            aVar.f257048e.setVisibility(0);
        } else {
            aVar.f257048e.setVisibility(8);
        }
        aVar.f257049f.setTag(dVar3.A);
        SnsMethodCalculate.markEndTimeMs("fillingViewItem", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem$SnsChatRoomViewItem");
    }
}
