package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class p3 extends k3 {
    @Override // com.tencent.mm.pluginsdk.model.k3
    public String a(Context context, ResolveInfo resolveInfo) {
        ActivityInfo activityInfo;
        CharSequence charSequenceLoadLabel;
        if (context == null || resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null || (charSequenceLoadLabel = activityInfo.loadLabel(context.getPackageManager())) == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("\\(.*\u63a8\u8350.*\\)", 2).matcher(charSequenceLoadLabel.toString());
        return matcher.find() ? matcher.replaceAll("") : charSequenceLoadLabel.toString();
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public bs.u b() {
        bs.u uVar = new bs.u();
        uVar.f17568b = R.string.ju7;
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("QQMapDownloadTips");
        if (!x8.K0(strD)) {
            uVar.f17569c = strD;
        }
        uVar.f17570d = R.string.juc;
        uVar.f17567a = R.drawable.icon_tencent_map;
        return uVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String c() {
        return "TencentMap.apk";
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String d() {
        return "http://softroute.map.qq.com/downloadfile?cid=00008&referer=wx_client";
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String e() {
        return "com.tencent.map";
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public String f() {
        return null;
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public boolean g(Context context) {
        ActivityInfo activityInfo;
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("sosomap://type=nav")), 0);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
            int size = listQueryIntentActivities.size();
            for (int i16 = 0; i16 < size; i16++) {
                ResolveInfo resolveInfo = listQueryIntentActivities.get(i16);
                if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && "com.tencent.map".equals(activityInfo.packageName)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.pluginsdk.model.k3
    public boolean h(String str) {
        return str != null && "com.tencent.map".equals(str);
    }
}
