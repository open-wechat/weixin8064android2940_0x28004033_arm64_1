package com.tencent.mm.plugin.fav.ui.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.FavTagEditUI;
import com.tencent.mm.plugin.fav.ui.z5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import x90.x;

/* loaded from: classes3.dex */
public abstract class g extends BaseAdapter implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final Context f94938d;

    /* renamed from: e, reason: collision with root package name */
    public String f94939e;

    /* renamed from: f, reason: collision with root package name */
    public final List f94940f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final SparseArray f94941g = new SparseArray();

    public g(Context context) {
        this.f94938d = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((LinkedList) this.f94940f).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) ((LinkedList) this.f94940f).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        Context context = this.f94938d;
        if (view == null) {
            view = View.inflate(context, R.layout.f44856ac1, null);
            view.setOnClickListener(this);
        }
        TextView textView = (TextView) view.findViewById(R.id.meh);
        String str = (String) ((LinkedList) this.f94940f).get(i16);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        int textSize = (int) textView.getTextSize();
        int iHashCode = str.hashCode();
        SparseArray sparseArray = this.f94941g;
        SpannableString spannableString = (SpannableString) sparseArray.get(iHashCode);
        if (spannableString == null) {
            spannableString = new SpannableString(((w90.e) ((x) n0.c(x.class))).Ia(context, str, textSize));
            int iIndexOf = str.indexOf(this.f94939e);
            if (-1 == iIndexOf) {
                m2.s("MicroMsg.FavoriteTagSearchAdapter", "high light %s error", str);
            } else {
                int length = this.f94939e.length() + iIndexOf;
                spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.aaq)), iIndexOf, length, 33);
                spannableString.setSpan(new StyleSpan(1), iIndexOf, length, 33);
                sparseArray.put(iHashCode, spannableString);
            }
        }
        textView.setText(spannableString);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/adapter/FavoriteTagSearchAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string = ((TextView) view.findViewById(R.id.meh)).getText().toString();
        FavTagEditUI favTagEditUI = ((z5) this).f95963h;
        favTagEditUI.f94871h.d(string, true);
        f fVar = favTagEditUI.f94875o;
        ((HashSet) fVar.f94935g).add(string);
        fVar.notifyDataSetChanged();
        favTagEditUI.f94871h.g();
        favTagEditUI.f94871h.f();
        favTagEditUI.K6();
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/adapter/FavoriteTagSearchAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
