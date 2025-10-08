package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class vm extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsTrustFriendUI f152139d;

    public vm(SettingsTrustFriendUI settingsTrustFriendUI, lm lmVar) {
        this.f152139d = settingsTrustFriendUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SettingsTrustFriendUI settingsTrustFriendUI = this.f152139d;
        int size = ((ArrayList) settingsTrustFriendUI.f151322e).size();
        if (settingsTrustFriendUI.f151327m) {
            return size;
        }
        if (size == 0) {
            return 1;
        }
        if (size > 0 && size < SettingsTrustFriendUI.f151321o) {
            return size + 2;
        }
        if (size >= SettingsTrustFriendUI.f151321o) {
            return size + 1;
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        if (getItemViewType(i16) == 0) {
            return ((ArrayList) this.f152139d.f151322e).get(i16);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        SettingsTrustFriendUI settingsTrustFriendUI = this.f152139d;
        int size = ((ArrayList) settingsTrustFriendUI.f151322e).size();
        if (settingsTrustFriendUI.f151327m || i16 < size) {
            return 0;
        }
        if (size == 0) {
            return 1;
        }
        if (size >= SettingsTrustFriendUI.f151321o) {
            return 2;
        }
        if (i16 == size) {
            return 1;
        }
        return i16 == size + 1 ? 2 : -1;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        um umVar;
        SettingsTrustFriendUI settingsTrustFriendUI = this.f152139d;
        if (view == null) {
            view = settingsTrustFriendUI.getLayoutInflater().inflate(R.layout.cmd, (ViewGroup) null);
            ImageView imageView = (ImageView) view.findViewById(R.id.ojr);
            ImageView imageView2 = (ImageView) view.findViewById(R.id.ojs);
            TextView textView = (TextView) view.findViewById(R.id.ojw);
            umVar = new um(this, null);
            umVar.f152077a = imageView;
            umVar.f152078b = imageView2;
            umVar.f152079c = textView;
            view.setTag(umVar);
        } else {
            umVar = (um) view.getTag();
        }
        if (getItemViewType(i16) == 0) {
            String str = (String) ((ArrayList) settingsTrustFriendUI.f151322e).get(i16);
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            umVar.f152077a.setScaleType(ImageView.ScaleType.FIT_XY);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(umVar.f152077a, str);
            TextView textView2 = umVar.f152079c;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String strL2 = d3VarN.l2();
            float textSize = umVar.f152079c.getTextSize();
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(settingsTrustFriendUI, strL2, textSize));
            if (settingsTrustFriendUI.f151327m) {
                umVar.f152078b.setVisibility(0);
            } else {
                umVar.f152078b.setVisibility(8);
            }
        } else {
            umVar.f152079c.setVisibility(4);
            umVar.f152078b.setVisibility(8);
            umVar.f152077a.setScaleType(ImageView.ScaleType.FIT_XY);
            if (getItemViewType(i16) == 1) {
                umVar.f152077a.setImageResource(R.drawable.f37760g8);
            } else if (getItemViewType(i16) == 2) {
                umVar.f152077a.setImageResource(R.drawable.f37761g9);
            }
        }
        umVar.f152077a.setTag(R.id.mnv, Integer.valueOf(getItemViewType(i16)));
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }
}
