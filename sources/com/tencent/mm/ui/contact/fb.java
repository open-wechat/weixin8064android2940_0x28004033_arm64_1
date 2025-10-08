package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MaskLayout;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class fb extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f193786d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f193787e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.storage.h7 f193788f;

    /* renamed from: g, reason: collision with root package name */
    public final ColorStateList f193789g;

    /* renamed from: h, reason: collision with root package name */
    public final ColorStateList f193790h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc A[PHI: r2 r11
  0x00bc: PHI (r2v5 android.content.res.XmlResourceParser) = (r2v3 android.content.res.XmlResourceParser), (r2v6 android.content.res.XmlResourceParser) binds: [B:38:0x00ba, B:31:0x00ab] A[DONT_GENERATE, DONT_INLINE]
  0x00bc: PHI (r11v9 ??) = (r11v7 ??), (r11v10 ??) binds: [B:38:0x00ba, B:31:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.content.res.XmlResourceParser] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [android.content.res.XmlResourceParser] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public fb(android.content.Context r10, java.util.List r11) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "MicroMsg.SnsLabelContactListUI"
            r9.<init>()
            r2 = 0
            r9.f193786d = r2
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r9.f193787e = r3
            r9.f193788f = r2
            r9.f193786d = r10
            r3.clear()
            nt0.e r3 = nt0.n8.b()
            com.tencent.mm.storage.h7 r3 = r3.r()
            r9.f193788f = r3
            java.util.Iterator r11 = r11.iterator()
            r3 = 0
            r4 = r3
        L28:
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto L58
            java.lang.Object r5 = r11.next()
            java.lang.String r5 = (java.lang.String) r5
            com.tencent.mm.storage.h7 r6 = r9.f193788f
            com.tencent.mm.storage.o3 r6 = (com.tencent.mm.storage.o3) r6
            r7 = 1
            com.tencent.mm.storage.d3 r6 = r6.n(r5, r7)
            if (r6 == 0) goto L28
            boolean r7 = r6.u2()
            if (r7 == 0) goto L28
            boolean r5 = nt0.w1.K(r5)
            if (r5 != 0) goto L28
            java.util.Map r5 = r9.f193787e
            int r7 = r4 + 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.put(r4, r6)
            r4 = r7
            goto L28
        L58:
            android.content.res.Resources r11 = r10.getResources()     // Catch: java.lang.Throwable -> L9c java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> Lae
            r4 = 2131101795(0x7f060863, float:1.781601E38)
            android.content.res.XmlResourceParser r11 = r11.getXml(r4)     // Catch: java.lang.Throwable -> L9c java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> Lae
            android.content.res.Resources r4 = r10.getResources()     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L92 org.xmlpull.v1.XmlPullParserException -> L97
            r5 = 2131101796(0x7f060864, float:1.7816012E38)
            android.content.res.XmlResourceParser r2 = r4.getXml(r5)     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L92 org.xmlpull.v1.XmlPullParserException -> L97
            android.content.res.Resources r4 = r10.getResources()     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L92 org.xmlpull.v1.XmlPullParserException -> L97
            android.content.res.ColorStateList r4 = android.content.res.ColorStateList.createFromXml(r4, r11)     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L92 org.xmlpull.v1.XmlPullParserException -> L97
            r9.f193789g = r4     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L92 org.xmlpull.v1.XmlPullParserException -> L97
            android.content.res.Resources r10 = r10.getResources()     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L92 org.xmlpull.v1.XmlPullParserException -> L97
            android.content.res.ColorStateList r10 = android.content.res.ColorStateList.createFromXml(r10, r2)     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L92 org.xmlpull.v1.XmlPullParserException -> L97
            r9.f193790h = r10     // Catch: java.lang.Throwable -> L8d java.io.IOException -> L92 org.xmlpull.v1.XmlPullParserException -> L97
            if (r11 == 0) goto L87
            r11.close()
        L87:
            if (r2 == 0) goto Lbf
            r2.close()
            goto Lbf
        L8d:
            r10 = move-exception
            r8 = r2
            r2 = r11
            r11 = r8
            goto Lc1
        L92:
            r10 = move-exception
            r8 = r2
            r2 = r11
            r11 = r8
            goto La1
        L97:
            r10 = move-exception
            r8 = r2
            r2 = r11
            r11 = r8
            goto Lb0
        L9c:
            r10 = move-exception
            r11 = r2
            goto Lc1
        L9f:
            r10 = move-exception
            r11 = r2
        La1:
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Lc0
            com.tencent.mm.sdk.platformtools.m2.n(r1, r10, r0, r3)     // Catch: java.lang.Throwable -> Lc0
            if (r2 == 0) goto Lab
            r2.close()
        Lab:
            if (r11 == 0) goto Lbf
            goto Lbc
        Lae:
            r10 = move-exception
            r11 = r2
        Lb0:
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Lc0
            com.tencent.mm.sdk.platformtools.m2.n(r1, r10, r0, r3)     // Catch: java.lang.Throwable -> Lc0
            if (r2 == 0) goto Lba
            r2.close()
        Lba:
            if (r11 == 0) goto Lbf
        Lbc:
            r11.close()
        Lbf:
            return
        Lc0:
            r10 = move-exception
        Lc1:
            if (r2 == 0) goto Lc6
            r2.close()
        Lc6:
            if (r11 == 0) goto Lcb
            r11.close()
        Lcb:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.fb.<init>(android.content.Context, java.util.List):void");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((HashMap) this.f193787e).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        if (i16 < 0) {
            return null;
        }
        return (com.tencent.mm.contact.l) ((HashMap) this.f193787e).get(Integer.valueOf(i16));
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        hb hbVar;
        Context context = this.f193786d;
        if (view == null) {
            view = View.inflate(context, R.layout.a29, null);
            hbVar = new hb(null);
            hbVar.f193856b = (TextView) view.findViewById(R.id.cfx);
            hbVar.f193855a = (MaskLayout) view.findViewById(R.id.cfu);
            hbVar.f193857c = (TextView) view.findViewById(R.id.f40552cg1);
            hbVar.f193858d = (TextView) view.findViewById(R.id.cfs);
            view.setTag(hbVar);
        } else {
            hbVar = (hb) view.getTag();
        }
        getItem(i16);
        com.tencent.mm.contact.l lVar = (com.tencent.mm.contact.l) getItem(i16);
        hbVar.f193856b.setVisibility(8);
        hbVar.f193857c.setTextColor(!nt0.b2.B(lVar.h1()) ? this.f193789g : this.f193790h);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).da((ImageView) hbVar.f193855a.getContentView(), lVar.h1(), true);
        hbVar.f193858d.setVisibility(8);
        hbVar.f193855a.setVisibility(0);
        TextView textView = hbVar.f193857c;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strL2 = lVar.l2();
        float textSize = hbVar.f193857c.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strL2, textSize));
        hbVar.f193857c.setVisibility(0);
        return view;
    }
}
