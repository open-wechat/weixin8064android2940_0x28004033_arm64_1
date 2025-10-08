package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ni6;
import wq4.oi6;

/* loaded from: classes4.dex */
public class df extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public List f151496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsManageAuthUI f151497e;

    public df(SettingsManageAuthUI settingsManageAuthUI, ve veVar) {
        this.f151497e = settingsManageAuthUI;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ni6 getItem(int i16) {
        if (i16 < 0 || i16 >= getCount()) {
            return null;
        }
        return (ni6) this.f151496d.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f151496d;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f151496d.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        cf cfVar;
        SettingsManageAuthUI settingsManageAuthUI = this.f151497e;
        if (view == null) {
            view = settingsManageAuthUI.getLayoutInflater().inflate(R.layout.cl7, (ViewGroup) null);
            cfVar = new cf(this, null);
            view.setTag(cfVar);
        } else {
            cfVar = (cf) view.getTag();
        }
        cfVar.f151451a = (TextView) view.findViewById(R.id.f43114mp2);
        cfVar.f151452b = (TextView) view.findViewById(R.id.mp5);
        cfVar.f151453c = (TextView) view.findViewById(R.id.moz);
        Button button = (Button) view.findViewById(R.id.mou);
        cfVar.f151454d = button;
        button.setOnClickListener(new bf(this, i16));
        if (settingsManageAuthUI.f151101m) {
            cfVar.f151454d.setVisibility(0);
        } else {
            cfVar.f151454d.setVisibility(8);
        }
        if (getItem(i16) != null) {
            cfVar.f151451a.setText(getItem(i16).f405678e);
            cfVar.f151452b.setText(getItem(i16).f405682i);
            TextView textView = cfVar.f151453c;
            LinkedList linkedList = getItem(i16).f405680g;
            settingsManageAuthUI.getClass();
            StringBuilder sb6 = new StringBuilder();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb6.append(((oi6) it.next()).f406590e);
                sb6.append(",");
            }
            if (sb6.length() > 0) {
                sb6.deleteCharAt(sb6.length() - 1);
            }
            textView.setText(sb6.toString());
        }
        return view;
    }
}
