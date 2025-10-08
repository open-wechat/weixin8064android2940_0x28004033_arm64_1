package o55;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import tw4.r4;

/* loaded from: classes6.dex */
public class q extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f316728d;

    public q(r rVar, e eVar) {
        this.f316728d = rVar;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f316728d.f316752z.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (String) ((MenuItem) ((ArrayList) this.f316728d.f316752z.f367632d).get(i16)).getTitle();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        p pVar;
        r rVar = this.f316728d;
        boolean z16 = rVar.F;
        LayoutInflater layoutInflater = rVar.f316734e;
        TextView textView = null;
        if (z16) {
            if (view == null) {
                view = layoutInflater.inflate(R.layout.c_9, viewGroup, false);
                pVar = new p(this, null);
                pVar.f316726a = (WeImageView) view.findViewById(R.id.h5n);
                pVar.f316727b = (TextView) view.findViewById(R.id.obc);
                view.setTag(pVar);
            } else {
                pVar = (p) view.getTag();
            }
            WeImageView weImageView = pVar.f316726a;
            if (weImageView != null) {
                weImageView.setImageDrawable(((MenuItem) ((ArrayList) rVar.f316752z.f367632d).get(i16)).getIcon());
            }
            TextView textView2 = pVar.f316727b;
            if (textView2 != null) {
                textView2.setText(((MenuItem) ((ArrayList) rVar.f316752z.f367632d).get(i16)).getTitle());
            }
            return view;
        }
        if (view == null) {
            textView = (TextView) layoutInflater.inflate(R.layout.c_a, viewGroup, false);
        } else if (view instanceof TextView) {
            textView = (TextView) view;
        }
        String str = (String) ((MenuItem) ((ArrayList) rVar.f316752z.f367632d).get(i16)).getTitle();
        if (textView != null) {
            textView.setTag(str);
            textView.setText(str);
            textView.setBackgroundResource(R.drawable.auo);
        }
        if (rVar.T && rVar.S != 0) {
            textView.setTextColor(rVar.f316733d.getResources().getColor(rVar.S));
        }
        r4 r4Var = rVar.f316748v;
        if (r4Var != null) {
            r4Var.a(textView, i16, (MenuItem) ((ArrayList) rVar.f316752z.f367632d).get(i16));
        }
        return textView;
    }
}
