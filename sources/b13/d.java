package b13;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class d implements r40.e0 {

    /* renamed from: a */
    public final Context f10986a;

    public d(Context context) {
        this.f10986a = context;
    }

    public final Intent a(Context context, LocationInfo locationInfo, LocationInfo locationInfo2, boolean z16) {
        if (z16 || !locationInfo2.a()) {
            double[] dArrA = x03.w.a(new double[]{locationInfo.f135916f, locationInfo.f135915e});
            Intent intent = new Intent("android.intent.action.VIEW", dArrA.length < 2 ? Uri.parse(String.format("geo:%s,%s?z=%s", Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f), Integer.valueOf(locationInfo.f135917g))) : Uri.parse(String.format("geo:%s,%s?z=%s", Double.valueOf(dArrA[1]), Double.valueOf(dArrA[0]), Integer.valueOf(locationInfo.f135917g))));
            intent.setPackage("com.baidu.BaiduMap");
            return intent;
        }
        String strC = c(context, locationInfo2);
        String str = !x8.K0(strC) ? String.format("name:%s|latlng:%f,%f", strC, Double.valueOf(locationInfo2.f135915e), Double.valueOf(locationInfo2.f135916f)) : String.format("%f,%f", Double.valueOf(locationInfo2.f135915e), Double.valueOf(locationInfo2.f135916f));
        String strC2 = c(context, locationInfo);
        String str2 = String.format("intent://map/direction?origin=%s&destination=%s&mode=recommend&coord_type=gcj02", str, !x8.K0(strC2) ? String.format("name:%s|latlng:%f,%f", strC2, Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f)) : String.format("%f,%f", Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f)));
        if (!x8.K0(locationInfo.f135923p)) {
            str2 = str2 + String.format("&destination_uid=%s", locationInfo.f135923p);
        }
        m2.j("MicroMsg.MapHelper", "url " + str2, null);
        try {
            return Intent.getIntent(str2 + "&referer=tencent|weixin#Intent;scheme=bdapp;package=com.baidu.BaiduMap;end");
        } catch (URISyntaxException e16) {
            m2.n("MicroMsg.MapHelper", e16, "", new Object[0]);
            return null;
        }
    }

    public final Intent b(Context context, LocationInfo locationInfo, LocationInfo locationInfo2, boolean z16, String str) {
        if (z16 || !locationInfo2.a()) {
            double[] dArrA = x03.w.a(new double[]{locationInfo.f135916f, locationInfo.f135915e});
            Intent intent = new Intent("android.intent.action.VIEW", dArrA.length < 2 ? Uri.parse(String.format("geo:%s,%s?z=%s", Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f), Integer.valueOf(locationInfo.f135917g))) : Uri.parse(String.format("geo:%s,%s?z=%s", Double.valueOf(dArrA[1]), Double.valueOf(dArrA[0]), Integer.valueOf(locationInfo.f135917g))));
            intent.setPackage(str);
            return intent;
        }
        String string = String.format("wechatnav://type=nav&fromcoord=%f,%f&tocoord=%f,%f", Double.valueOf(locationInfo2.f135915e), Double.valueOf(locationInfo2.f135916f), Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f));
        if (!x8.K0(locationInfo2.f135918h) && (!x8.K0(locationInfo.f135918h) || !x8.K0(locationInfo.f135920m))) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            Object[] objArr = new Object[2];
            objArr[0] = locationInfo2.f135918h;
            objArr[1] = !x8.K0(locationInfo.f135920m) ? locationInfo.f135920m : locationInfo.f135918h;
            sb6.append(String.format("&from=%s&to=%s", objArr));
            string = sb6.toString();
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(string));
        intent2.setPackage(str);
        if (x8.I0(context, intent2, false, false)) {
            return intent2;
        }
        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("geo:" + locationInfo.f135915e + "," + locationInfo.f135916f));
        intent3.setPackage(str);
        return intent3;
    }

    public final String c(Context context, LocationInfo locationInfo) {
        return (x8.K0(locationInfo.f135920m) || locationInfo.f135920m.equals(context.getString(R.string.ggg))) ? !x8.K0(locationInfo.f135918h) ? locationInfo.f135918h : "" : locationInfo.f135920m;
    }

    public Map d(LocationInfo locationInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.tencent.map");
        arrayList.add("com.google.android.apps.maps");
        arrayList.add("com.baidu.BaiduMap");
        arrayList.add("com.autonavi.minimap");
        arrayList.add("com.sogou.map.android.maps");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(String.format("geo:%f,%f", Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f))));
        Context context = this.f10986a;
        PackageManager packageManager = context.getPackageManager();
        HashMap map = new HashMap();
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 65536)) {
            if (arrayList.contains(resolveInfo.activityInfo.packageName)) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                map.put(activityInfo.packageName, activityInfo.loadLabel(context.getPackageManager()).toString());
            }
        }
        return map;
    }

    public final Intent e(Context context, LocationInfo locationInfo, LocationInfo locationInfo2, boolean z16) {
        if (z16 || !locationInfo2.a()) {
            double[] dArrA = x03.w.a(new double[]{locationInfo.f135916f, locationInfo.f135915e});
            Intent intent = new Intent("android.intent.action.VIEW", dArrA.length < 2 ? Uri.parse(String.format("geo:%s,%s?z=%s", Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f), Integer.valueOf(locationInfo.f135917g))) : Uri.parse(String.format("geo:%s,%s?z=%s", Double.valueOf(dArrA[1]), Double.valueOf(dArrA[0]), Integer.valueOf(locationInfo.f135917g))));
            intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
            return intent;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(String.format("http://maps.google.com/maps?f=d&saddr=%f,%f&daddr=%f,%f&hl=" + (x8.K0(locationInfo.f135919i) ? "zh-cn" : locationInfo.f135919i), Double.valueOf(locationInfo2.f135915e), Double.valueOf(locationInfo2.f135916f), Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f))));
        intent2.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
        return intent2;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(com.tencent.mm.plugin.location.model.LocationInfo r24, com.tencent.mm.plugin.location.model.LocationInfo r25, java.lang.String r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b13.d.f(com.tencent.mm.plugin.location.model.LocationInfo, com.tencent.mm.plugin.location.model.LocationInfo, java.lang.String, boolean, boolean):void");
    }

    public final Intent g(Context context, LocationInfo locationInfo, LocationInfo locationInfo2, boolean z16, boolean z17) {
        if (z16 || !(z17 || locationInfo2.a())) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("geo:" + locationInfo.f135915e + "," + locationInfo.f135916f + "?z=" + locationInfo.f135917g));
            intent.setPackage("com.tencent.map");
            return intent;
        }
        String strSubstring = locationInfo.f135923p;
        if (!x8.K0(strSubstring) && locationInfo.f135923p.startsWith("qqmap_")) {
            strSubstring = locationInfo.f135923p.substring(6);
        }
        String str = String.format("qqmap://map/routeplan/type=drive&touid=%s&tocoord=%f,%f&from=%s&to=%s&referer=wx_client", strSubstring, Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f), URLEncoder.encode(c(context, locationInfo2)), URLEncoder.encode(c(context, locationInfo)));
        m2.j("MicroMsg.MapHelper", "tencentluxian, url=%s", str);
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent2.setPackage("com.tencent.map");
        if (x8.I0(context, intent2, false, false)) {
            return intent2;
        }
        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("geo:" + locationInfo.f135915e + "," + locationInfo.f135916f));
        intent3.setPackage("com.tencent.map");
        return intent3;
    }

    public final Intent h(Context context, LocationInfo locationInfo, LocationInfo locationInfo2, boolean z16, String str) {
        if (z16 || !locationInfo2.a()) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("geo:" + locationInfo.f135915e + "," + locationInfo.f135916f + "?z=" + locationInfo.f135917g));
            intent.setPackage(str);
            return intent;
        }
        String str2 = String.format("wechatnav://type=nav&fromcoord=%f,%f&tocoord=%f,%f", Double.valueOf(locationInfo2.f135915e), Double.valueOf(locationInfo2.f135916f), Double.valueOf(locationInfo.f135915e), Double.valueOf(locationInfo.f135916f));
        if (!x8.K0(locationInfo2.f135918h) && !x8.K0(locationInfo.f135918h)) {
            str2 = str2 + String.format("&from=%s&to=%s", locationInfo2.f135918h, locationInfo.f135918h);
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str2));
        intent2.setPackage(str);
        if (x8.I0(context, intent2, false, false)) {
            return intent2;
        }
        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("geo:" + locationInfo.f135915e + "," + locationInfo.f135916f));
        intent3.setPackage(str);
        return intent3;
    }
}
