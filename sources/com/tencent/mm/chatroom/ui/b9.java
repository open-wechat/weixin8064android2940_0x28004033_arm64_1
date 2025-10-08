package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class b9 extends BaseAdapter {

    /* renamed from: d */
    public final List f61119d;

    /* renamed from: e */
    public final Context f61120e;

    /* renamed from: f */
    public final /* synthetic */ SeeRoomManagerUI f61121f;

    public b9(SeeRoomManagerUI seeRoomManagerUI, Context context) {
        this.f61121f = seeRoomManagerUI;
        ArrayList arrayList = new ArrayList();
        this.f61119d = arrayList;
        this.f61120e = context;
        arrayList.clear();
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        String str = seeRoomManagerUI.f60992g;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.storage.e2 e2VarG0 = f2VarA.G0(str == null ? "" : str);
        seeRoomManagerUI.f60991f = e2VarG0;
        if (e2VarG0 != null) {
            for (String str2 : e2VarG0.J0()) {
                if (seeRoomManagerUI.f60991f.O0(str2)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomManagerUI", "[resetData] Room Manager:%s", str2);
                    arrayList.add(new y8(seeRoomManagerUI, 1, ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true)));
                }
            }
            if (nt0.w1.s().equals(seeRoomManagerUI.f60991f.field_roomowner)) {
                arrayList.add(new y8(seeRoomManagerUI, 2, null));
                if (arrayList.size() > 1) {
                    arrayList.add(new y8(seeRoomManagerUI, 3, null));
                }
            }
        }
        notifyDataSetChanged();
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417294o = R.raw.default_avatar;
        fVar.a();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f61119d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (y8) ((ArrayList) this.f61119d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        c9 c9Var;
        SpannableString spannableStringJ = null;
        spannableStringJ = null;
        String strI0 = null;
        SeeRoomManagerUI seeRoomManagerUI = this.f61121f;
        Context context = this.f61120e;
        if (view == null) {
            view = View.inflate(context, R.layout.chc, null);
            seeRoomManagerUI.getClass();
            c9Var = new c9(seeRoomManagerUI);
            c9Var.f61171a = (ImageView) view.findViewById(R.id.m7e);
            c9Var.f61172b = (TextView) view.findViewById(R.id.m7b);
        } else {
            c9Var = (c9) view.getTag();
            if (c9Var == null) {
                seeRoomManagerUI.getClass();
                c9Var = new c9(seeRoomManagerUI);
                c9Var.f61171a = (ImageView) view.findViewById(R.id.m7e);
                c9Var.f61172b = (TextView) view.findViewById(R.id.m7b);
            }
        }
        y8 y8Var = (y8) ((ArrayList) this.f61119d).get(i16);
        if (y8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SeeRoomManagerUI", "null == item! position:%s, count:%s", Integer.valueOf(i16), Integer.valueOf(getCount()));
            return view;
        }
        int i17 = y8Var.f61639a;
        if (i17 == 1) {
            c9Var.f61172b.setVisibility(0);
            TextView textView = c9Var.f61172b;
            com.tencent.mm.storage.d3 d3Var = y8Var.f61640b;
            String strH1 = d3Var.h1();
            TextView textView2 = c9Var.f61172b;
            int i18 = SeeRoomManagerUI.f60989m;
            seeRoomManagerUI.getClass();
            if (textView2 != null) {
                com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(strH1 == null ? "" : strH1, true);
                if (d3VarN == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeRoomManagerUI", "ct == null", null);
                } else {
                    if (com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0())) {
                        com.tencent.mm.storage.e2 e2Var = seeRoomManagerUI.f60991f;
                        if (e2Var != null) {
                            strI0 = e2Var.I0(strH1);
                        }
                    } else {
                        strI0 = d3VarN.F0();
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
                        strI0 = d3VarN.F0();
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
                        strI0 = d3VarN.k2();
                    }
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    String str = strI0 != null ? strI0 : "";
                    float textSize = textView2.getTextSize();
                    ((w90.e) xVar).getClass();
                    spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(seeRoomManagerUI, str, textSize);
                }
            }
            textView.setText(spannableStringJ);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(c9Var.f61171a, d3Var.h1());
        } else if (i17 == 2) {
            c9Var.f61172b.setVisibility(4);
            c9Var.f61171a.setImageResource(R.drawable.g8);
            c9Var.f61171a.setContentDescription(context.getString(R.string.d5));
        } else if (i17 == 3) {
            c9Var.f61172b.setVisibility(4);
            c9Var.f61171a.setImageResource(R.drawable.g9);
            c9Var.f61171a.setContentDescription(context.getString(R.string.bo7));
        }
        view.setOnClickListener(new a9(this, i16));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        this.f61121f.f60990e.post(new z8(this));
    }
}
