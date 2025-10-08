package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MaskLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public class bc extends BaseAdapter {

    /* renamed from: d */
    public final Context f193690d;

    /* renamed from: e */
    public final Map f193691e;

    /* renamed from: f */
    public final Map f193692f;

    /* renamed from: g */
    public final com.tencent.mm.storage.h7 f193693g;

    /* renamed from: h */
    public final ColorStateList f193694h;

    /* renamed from: i */
    public final ColorStateList f193695i;

    public bc(Context context, List list) throws Resources.NotFoundException {
        this.f193690d = null;
        HashMap map = new HashMap();
        this.f193691e = map;
        HashMap map2 = new HashMap();
        this.f193692f = map2;
        this.f193693g = null;
        this.f193690d = context;
        map.clear();
        map2.clear();
        this.f193693g = nt0.n8.b().r();
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            long jLongValue = ((Long) it.next()).longValue();
            cw3.m0 m0VarF = cw3.q0.f();
            if (m0VarF != null) {
                com.tencent.mm.plugin.sns.storage.m2 m2Var = (com.tencent.mm.plugin.sns.storage.m2) m0VarF;
                Iterator it5 = ((ArrayList) m2Var.S0(jLongValue)).iterator();
                while (it5.hasNext()) {
                    String str = (String) it5.next();
                    com.tencent.mm.contact.l lVar = new com.tencent.mm.contact.l();
                    lVar.c2(str);
                    Map map3 = this.f193692f;
                    Integer numValueOf = Integer.valueOf(this.f193691e.size());
                    SnsMethodCalculate.markStartTimeMs("getTagName", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
                    String str2 = m2Var.O0(jLongValue).field_tagName;
                    SnsMethodCalculate.markEndTimeMs("getTagName", "com.tencent.mm.plugin.sns.storage.SnsTagInfoStorage");
                    map3.put(numValueOf, str2);
                    this.f193691e.put(Integer.valueOf(i16), lVar);
                    i16++;
                }
            }
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(R.color.yk);
            XmlResourceParser xml2 = context.getResources().getXml(R.color.yl);
            this.f193694h = ColorStateList.createFromXml(context.getResources(), xml);
            this.f193695i = ColorStateList.createFromXml(context.getResources(), xml2);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsTagContactList", e16, "", new Object[0]);
        } catch (XmlPullParserException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsTagContactList", e17, "", new Object[0]);
        }
    }

    public final String a(int i16) {
        Map map = this.f193692f;
        if (!((HashMap) map).containsKey(Integer.valueOf(i16))) {
            return "";
        }
        return (String) ((HashMap) map).get(Integer.valueOf(i16));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((HashMap) this.f193691e).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        if (i16 < 0) {
            return null;
        }
        Map map = this.f193691e;
        com.tencent.mm.contact.l lVar = (com.tencent.mm.contact.l) ((HashMap) map).get(Integer.valueOf(i16));
        if (lVar.c1() != 0) {
            return lVar;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) this.f193693g).n(lVar.h1(), true);
        if (d3VarN == null) {
            return lVar;
        }
        ((HashMap) map).put(Integer.valueOf(i16), d3VarN);
        return d3VarN;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        cc ccVar;
        Context context = this.f193690d;
        if (view == null) {
            view = View.inflate(context, R.layout.a29, null);
            ccVar = new cc(null);
            ccVar.f193715b = (TextView) view.findViewById(R.id.cfx);
            ccVar.f193714a = (MaskLayout) view.findViewById(R.id.cfu);
            ccVar.f193716c = (TextView) view.findViewById(R.id.cg1);
            ccVar.f193717d = (TextView) view.findViewById(R.id.cfs);
            view.setTag(ccVar);
        } else {
            ccVar = (cc) view.getTag();
        }
        int i17 = i16 - 1;
        String strA = ((com.tencent.mm.contact.l) getItem(i17)) == null ? "" : a(i17);
        com.tencent.mm.contact.l lVar = (com.tencent.mm.contact.l) getItem(i16);
        if (i16 == 0) {
            ccVar.f193715b.setVisibility(0);
            ccVar.f193715b.setText(a(i16));
            ccVar.f193715b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else if (i16 <= 0 || a(i16).equals(strA)) {
            ccVar.f193715b.setVisibility(8);
        } else {
            ccVar.f193715b.setVisibility(0);
            ccVar.f193715b.setText(a(i16));
            ccVar.f193715b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        ccVar.f193716c.setTextColor(!nt0.b2.B(lVar.h1()) ? this.f193694h : this.f193695i);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).da((ImageView) ccVar.f193714a.getContentView(), lVar.h1(), true);
        ccVar.f193717d.setVisibility(8);
        ccVar.f193714a.setVisibility(0);
        TextView textView = ccVar.f193716c;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strL2 = lVar.l2();
        float textSize = ccVar.f193716c.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strL2, textSize));
        ccVar.f193716c.setVisibility(0);
        return view;
    }
}
