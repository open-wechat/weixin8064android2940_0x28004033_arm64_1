package com.tencent.mm.plugin.product.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class h extends BaseAdapter {

    /* renamed from: d */
    public final Context f144487d;

    /* renamed from: e */
    public List f144488e;

    /* renamed from: f */
    public List f144489f;

    /* renamed from: g */
    public int f144490g = 1;

    public h(Context context) {
        this.f144487d = context;
    }

    public void a(Activity activity, View view, int i16) {
        i iVar = (i) view.getTag();
        m2.j("MicroMsg.MallCustomActionAdapter", "onItemClick holder.type" + iVar.f144498f, null);
        m2.j("MicroMsg.MallCustomActionAdapter", "onItemClick holder.content" + iVar.f144499g, null);
        int i17 = iVar.f144498f;
        if (i17 != 0) {
            if (i17 == 1) {
                Object obj = iVar.f144499g;
                if (obj instanceof String) {
                    r1.Z(this.f144487d, (String) obj, false, 10000);
                    return;
                }
                return;
            }
            if (i17 == 2) {
                Object obj2 = iVar.f144499g;
                if (obj2 instanceof ArrayList) {
                    Intent intent = new Intent(activity, (Class<?>) MallGalleryUI.class);
                    intent.putExtra("keys_img_urls", (ArrayList) obj2);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/product/ui/MallCustomActionAdapter", "onItemClick", "(Landroid/app/Activity;Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(activity, "com/tencent/mm/plugin/product/ui/MallCustomActionAdapter", "onItemClick", "(Landroid/app/Activity;Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    return;
                }
                return;
            }
            if (i17 != 4) {
                if (i17 == 5) {
                    if (((Boolean) ((ArrayList) this.f144489f).get(i16)).booleanValue()) {
                        ((ArrayList) this.f144489f).set(i16, Boolean.FALSE);
                    } else {
                        ((ArrayList) this.f144489f).set(i16, Boolean.TRUE);
                    }
                    notifyDataSetChanged();
                    return;
                }
                if (i17 != 6) {
                    m2.s("MicroMsg.MallCustomActionAdapter", "not support type", null);
                    return;
                }
            }
            Object obj3 = iVar.f144499g;
            if (obj3 instanceof String) {
                Intent intent2 = new Intent();
                intent2.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, iVar.f144497e);
                intent2.putExtra("neverGetA8Key", false);
                intent2.putExtra("showShare", false);
                intent2.putExtra("show_bottom", false);
                intent2.putExtra("data", (String) obj3);
                intent2.putExtra("QRDataFlag", false);
                r1.W(activity, intent2);
            }
        }
    }

    public void c(List list) {
        this.f144488e = list;
        this.f144490g = 0;
        this.f144489f = new ArrayList();
        if (this.f144488e != null) {
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                of3.a aVar = (of3.a) it.next();
                this.f144489f.add(Boolean.FALSE);
                hashSet.add(Integer.valueOf(aVar.f319308f));
            }
            this.f144490g = list.size();
        }
        if (this.f144490g < 1) {
            this.f144490g = 1;
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f144488e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (of3.a) this.f144488e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return ((of3.a) this.f144488e.get(i16)).f319308f;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        i iVar;
        if (view == null) {
            view = View.inflate(this.f144487d, R.layout.cad, null);
            iVar = new i();
            iVar.f144493a = (TextView) view.findViewById(R.id.odf);
            iVar.f144494b = (TextView) view.findViewById(R.id.nsf);
            iVar.f144495c = (ImageView) view.findViewById(R.id.hc3);
            iVar.f144496d = (HtmlTextView) view.findViewById(R.id.cw6);
            view.setTag(iVar);
        } else {
            iVar = (i) view.getTag();
        }
        of3.a aVar = (of3.a) this.f144488e.get(i16);
        if (aVar != null) {
            iVar.f144493a.setText(aVar.f319306d);
            iVar.f144494b.setText(aVar.f319307e);
            int i17 = aVar.f319308f;
            iVar.f144498f = i17;
            iVar.f144499g = aVar.f319309g;
            iVar.f144497e = aVar.f319306d;
            if (i17 == 0) {
                iVar.f144495c.setVisibility(8);
            } else if (i17 == 5 || i17 == 6) {
                if (((Boolean) ((ArrayList) this.f144489f).get(i16)).booleanValue()) {
                    iVar.f144496d.setVisibility(0);
                } else {
                    iVar.f144496d.setVisibility(8);
                }
                if (!iVar.f144496d.getText().equals(aVar.f319309g)) {
                    iVar.f144496d.setText(aVar.f319309g);
                }
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.f144490g;
    }
}
