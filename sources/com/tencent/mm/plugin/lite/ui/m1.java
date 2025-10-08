package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class m1 extends BaseAdapter {

    /* renamed from: d */
    public final List f135787d;

    /* renamed from: e */
    public final /* synthetic */ WxaLiteAppListUI f135788e;

    public m1(WxaLiteAppListUI wxaLiteAppListUI, Context context) {
        Bundle bundleA;
        this.f135788e = wxaLiteAppListUI;
        com.tencent.mm.plugin.lite.logic.z0.r().getClass();
        ArrayList parcelableArrayList = null;
        try {
            bundleA = com.tencent.mm.plugin.lite.storage.n.a("getLiteAppBaselibList", null, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteApp.LiteAppLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "getLiteAppBaselibList bundle is null.", null);
        } else {
            bundleA.setClassLoader(WxaLiteAppBaselibInfo.class.getClassLoader());
            if (bundleA.containsKey(WxaLiteAppBaselibInfo.KEY_LITE_APP_BASE_LIB_LIST)) {
                parcelableArrayList = bundleA.getParcelableArrayList(WxaLiteAppBaselibInfo.KEY_LITE_APP_BASE_LIB_LIST);
            }
        }
        this.f135787d = parcelableArrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f135787d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        List list = this.f135787d;
        if (list == null || list.size() <= i16) {
            return null;
        }
        return (WxaLiteAppBaselibInfo) list.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        n1 n1Var;
        WxaLiteAppBaselibInfo wxaLiteAppBaselibInfo = (WxaLiteAppBaselibInfo) this.f135787d.get(i16);
        if (view == null || view.getTag() == null) {
            WxaLiteAppListUI wxaLiteAppListUI = this.f135788e;
            View viewInflate = LayoutInflater.from(wxaLiteAppListUI.getContext()).inflate(R.layout.bpy, (ViewGroup) null, false);
            n1 n1Var2 = new n1(wxaLiteAppListUI, viewInflate);
            viewInflate.setTag(n1Var2);
            view = viewInflate;
            n1Var = n1Var2;
        } else {
            n1Var = (n1) view.getTag();
        }
        n1Var.f135794a.setText("\u57fa\u7840\u5e93 \u5927\u7248\u672c\u53f7\uff1a" + wxaLiteAppBaselibInfo.majorVersion);
        n1Var.f135795b.setText("");
        return view;
    }
}
