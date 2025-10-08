package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class o1 extends BaseAdapter {

    /* renamed from: d */
    public final List f135799d;

    /* renamed from: e */
    public final /* synthetic */ WxaLiteAppListUI f135800e;

    public o1(WxaLiteAppListUI wxaLiteAppListUI, Context context) {
        WxaLiteAppInfo wxaLiteAppInfo;
        this.f135800e = wxaLiteAppListUI;
        List listZ = com.tencent.mm.plugin.lite.logic.z0.r().z();
        this.f135799d = listZ;
        WxaLiteAppInfo wxaLiteAppInfo2 = new WxaLiteAppInfo();
        wxaLiteAppInfo2.appId = "TestFragment";
        if (listZ != null) {
            listZ.add(wxaLiteAppInfo2);
            ArrayList arrayList = new ArrayList();
            WxaLiteAppInfo wxaLiteAppInfo3 = new WxaLiteAppInfo();
            wxaLiteAppInfo3.appId = "wxalite6249b65249893bb23a2d4347a17db5b9@pay";
            arrayList.add(wxaLiteAppInfo3);
            WxaLiteAppInfo wxaLiteAppInfo4 = new WxaLiteAppInfo();
            wxaLiteAppInfo4.appId = "1689826158-test-encrypt-upload-project@pay";
            arrayList.add(wxaLiteAppInfo4);
            listZ.addAll(arrayList);
        }
        WxaLiteAppInfo wxaLiteAppInfo5 = new WxaLiteAppInfo();
        wxaLiteAppInfo5.appId = "widget\u6d4b\u8bd5";
        listZ.add(wxaLiteAppInfo5);
        Iterator it = listZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                wxaLiteAppInfo = null;
                break;
            } else {
                wxaLiteAppInfo = (WxaLiteAppInfo) it.next();
                if ("wxalite5d4c22060bc77f6a6d1bb7b1b59ed416".equals(wxaLiteAppInfo.appId)) {
                    break;
                }
            }
        }
        if (wxaLiteAppInfo != null) {
            this.f135799d.remove(wxaLiteAppInfo);
            this.f135799d.add(0, wxaLiteAppInfo);
        }
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public WxaLiteAppInfo getItem(int i16) {
        List list = this.f135799d;
        if (list == null || list.size() <= i16) {
            return null;
        }
        return (WxaLiteAppInfo) list.get(i16);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f135799d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        n1 n1Var;
        WxaLiteAppInfo wxaLiteAppInfo = (WxaLiteAppInfo) this.f135799d.get(i16);
        if (view == null || view.getTag() == null) {
            WxaLiteAppListUI wxaLiteAppListUI = this.f135800e;
            View viewInflate = LayoutInflater.from(wxaLiteAppListUI.getContext()).inflate(R.layout.bpy, (ViewGroup) null, false);
            n1 n1Var2 = new n1(wxaLiteAppListUI, viewInflate);
            viewInflate.setTag(n1Var2);
            view = viewInflate;
            n1Var = n1Var2;
        } else {
            n1Var = (n1) view.getTag();
        }
        String str = wxaLiteAppInfo.appId;
        String str2 = wxaLiteAppInfo.path;
        String str3 = wxaLiteAppInfo.signatureKey;
        com.tencent.mm.plugin.lite.w.initLib();
        String liteAppMinBaseLibMajorVersion = LiteAppCenter.getLiteAppMinBaseLibMajorVersion(str, str2, str3);
        if (liteAppMinBaseLibMajorVersion == null || liteAppMinBaseLibMajorVersion.length() == 0) {
            liteAppMinBaseLibMajorVersion = "undefined";
        }
        Map map = WxaLiteAppListUI.f135690n;
        if (((HashMap) map).containsKey(wxaLiteAppInfo.appId)) {
            str = (String) ((HashMap) map).get(wxaLiteAppInfo.appId);
        }
        n1Var.f135794a.setText(str);
        n1Var.f135795b.setText("minBaselibMajorVersion: ".concat(liteAppMinBaseLibMajorVersion));
        return view;
    }
}
