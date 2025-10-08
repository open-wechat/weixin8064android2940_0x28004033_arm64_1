package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.List;
import wq4.ni6;

/* loaded from: classes4.dex */
public class uk extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public List f152071d;

    /* renamed from: e, reason: collision with root package name */
    public final int f152072e;

    /* renamed from: f, reason: collision with root package name */
    public final int f152073f;

    /* renamed from: g, reason: collision with root package name */
    public final int f152074g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SettingsSearchAuthUI f152075h;

    public uk(SettingsSearchAuthUI settingsSearchAuthUI) {
        this.f152075h = settingsSearchAuthUI;
        this.f152072e = 0;
        this.f152073f = 0;
        this.f152074g = 0;
        int iB = is4.a.B(settingsSearchAuthUI.getContext());
        Resources resources = settingsSearchAuthUI.getContext().getResources();
        int dimensionPixelSize = (iB - (resources.getDimensionPixelSize(R.dimen.f36506cn) * 2)) - resources.getDimensionPixelSize(R.dimen.f36462bl);
        this.f152072e = dimensionPixelSize;
        int i16 = dimensionPixelSize / 2;
        this.f152073f = i16;
        int i17 = dimensionPixelSize / 2;
        this.f152074g = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSearchAuthUI", "computeViewWidth appName: %s, appType: %s, content: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(dimensionPixelSize));
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ni6 getItem(int i16) {
        if (i16 < 0 || i16 >= getCount()) {
            return null;
        }
        return (ni6) this.f152071d.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f152071d;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f152071d.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Exception {
        tk tkVar;
        if (view == null) {
            view = this.f152075h.getLayoutInflater().inflate(R.layout.bpc, (ViewGroup) null);
            tkVar = new tk(this, null);
            view.setTag(tkVar);
        } else {
            tkVar = (tk) view.getTag();
        }
        tkVar.f152043b = (MMNeat7extView) view.findViewById(R.id.f43114mp2);
        tkVar.f152044c = (TextView) view.findViewById(R.id.mp5);
        tkVar.f152042a = (RelativeLayout) view.findViewById(R.id.f43113mp1);
        ni6 item = getItem(i16);
        if (item != null) {
            tkVar.f152043b.b(item.f405678e);
            tkVar.f152044c.setText(item.f405682i);
            RelativeLayout relativeLayout = tkVar.f152042a;
            Object[] objArr = new Object[2];
            String str = item.f405678e;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            String str2 = item.f405682i;
            objArr[1] = str2 != null ? str2 : "";
            relativeLayout.setContentDescription(String.format("%s,%s", objArr));
        }
        lp3.k0.a(tkVar.f152043b, tkVar.f152044c, this.f152072e, this.f152073f, this.f152074g, true);
        return view;
    }
}
