package com.tencent.mm.pluginsdk.ui.tools;

import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RadioButton;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class a0 extends BaseAdapter {

    /* renamed from: d */
    public List f181057d = new ArrayList();

    /* renamed from: e */
    public e0 f181058e = e0.UNINSTALL;

    /* renamed from: f */
    public final /* synthetic */ AppChooserUI f181059f;

    public a0(AppChooserUI appChooserUI) {
        this.f181059f = appChooserUI;
        appChooserUI.f180898e = appChooserUI.getPackageManager();
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public com.tencent.mm.pluginsdk.ui.otherway.v getItem(int i16) {
        List list = this.f181057d;
        if (list == null) {
            return null;
        }
        return (com.tencent.mm.pluginsdk.ui.otherway.v) list.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f181057d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return getItem(i16).f180595h ? 1 : 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        b0 b0Var;
        com.tencent.mm.pluginsdk.ui.otherway.v vVar;
        ResolveInfo resolveInfo;
        com.tencent.mm.pluginsdk.ui.otherway.v item = getItem(i16);
        AppChooserUI appChooserUI = this.f181059f;
        if (view == null || view.getTag() == null) {
            view = LayoutInflater.from(appChooserUI.getContext()).inflate(item.f180595h ? R.layout.hu : R.layout.ht, (ViewGroup) null);
            b0Var = new b0(appChooserUI, view);
            view.setTag(b0Var);
        } else {
            b0Var = (b0) view.getTag();
        }
        if (item.f180593f == null) {
            new c0(appChooserUI).execute(item);
        }
        b0Var.f181070a.setImageDrawable(item.f180593f);
        CharSequence charSequenceConcat = item.f180592e;
        if (appChooserUI.F && (resolveInfo = item.f180591d) != null && resolveInfo.activityInfo.packageName.equals(appChooserUI.G)) {
            charSequenceConcat = TextUtils.concat(charSequenceConcat, appChooserUI.getString(R.string.sy));
            if (appChooserUI.B == null) {
                appChooserUI.B = item;
            }
        }
        b0Var.f181071b.setText(charSequenceConcat);
        boolean z16 = item.f180595h;
        RadioButton radioButton = b0Var.f181074e;
        TextView textView = b0Var.f181073d;
        if ((!z16 || item.f180596i || (z16 && item.f180598n && appChooserUI.I >= appChooserUI.f180897J)) && !item.f180597m) {
            textView.setVisibility(8);
            radioButton.setVisibility(0);
            radioButton.setChecked(item.a(appChooserUI.B));
        } else {
            textView.setVisibility(0);
            radioButton.setVisibility(8);
            textView.setOnClickListener(appChooserUI.W);
            e0 e0Var = this.f181058e;
            if (e0Var == e0.UNINSTALL) {
                if (item.f180597m) {
                    textView.setText(R.string.wt);
                } else {
                    textView.setText(R.string.t8);
                }
                textView.setEnabled(true);
            } else if (e0Var == e0.DOWNLOADING) {
                textView.setText(R.string.td);
                textView.setEnabled(false);
            } else if (e0Var == e0.DOWNLOADED) {
                if (item.f180597m) {
                    textView.setText(R.string.yz);
                } else {
                    textView.setText(R.string.yy);
                }
                textView.setEnabled(true);
            }
        }
        boolean z17 = item.f180595h;
        TextView textView2 = b0Var.f181072c;
        if (z17) {
            if (appChooserUI.f180918z == 4) {
                textView2.setText(R.string.hok);
            } else {
                String str = appChooserUI.f180913v;
                boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str == null) {
                    str = "";
                }
                textView2.setText(str);
            }
            textView2.setVisibility(com.tencent.mm.sdk.platformtools.x8.K0(appChooserUI.f180913v) ? 8 : 0);
        } else {
            textView2.setVisibility(8);
        }
        if (appChooserUI.f180918z != 6 && (vVar = appChooserUI.B) != null && vVar.equals(item)) {
            radioButton.setChecked(true);
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }
}
