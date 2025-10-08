package a8;

import android.app.Activity;
import android.view.OrientationEventListener;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.List;

/* loaded from: classes12.dex */
public class c implements MethodChannel.MethodCallHandler {

    /* renamed from: d */
    public Activity f1527d;

    /* renamed from: e */
    public MethodChannel f1528e;

    /* renamed from: f */
    public EventChannel f1529f;

    /* renamed from: g */
    public OrientationEventListener f1530g;

    /* renamed from: h */
    public int f1531h = -1;

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (this.f1527d == null) {
            result.error("NO_ACTIVITY", "OrientationPlugin requires a foreground activity.", null);
            return;
        }
        String str = methodCall.method;
        Object obj = methodCall.arguments;
        if (str.equals("SystemChrome.setEnabledSystemUIOverlays")) {
            List list = (List) obj;
            int i16 = 7942;
            for (int i17 = 0; i17 < list.size(); i17++) {
                if (list.get(i17).equals("SystemUiOverlay.top")) {
                    i16 &= -5;
                } else if (list.get(i17).equals("SystemUiOverlay.bottom")) {
                    i16 &= -3;
                }
            }
            this.f1527d.getWindow().getDecorView().setSystemUiVisibility(i16);
            result.success(null);
            return;
        }
        if (!str.equals("SystemChrome.setPreferredOrientations")) {
            if (!str.equals("SystemChrome.forceOrientation")) {
                result.notImplemented();
                return;
            }
            String str2 = (String) obj;
            if (str2.equals("DeviceOrientation.portraitUp")) {
                this.f1527d.setRequestedOrientation(1);
            } else if (str2.equals("DeviceOrientation.portraitDown")) {
                this.f1527d.setRequestedOrientation(9);
            } else if (str2.equals("DeviceOrientation.landscapeLeft")) {
                this.f1527d.setRequestedOrientation(0);
            } else if (str2.equals("DeviceOrientation.landscapeRight")) {
                this.f1527d.setRequestedOrientation(8);
            } else {
                this.f1527d.setRequestedOrientation(-1);
            }
            result.success(null);
            return;
        }
        List list2 = (List) obj;
        int i18 = 0;
        for (int i19 = 0; i19 < list2.size(); i19++) {
            if (list2.get(i19).equals("DeviceOrientation.portraitUp")) {
                i18 |= 1;
            } else if (list2.get(i19).equals("DeviceOrientation.landscapeLeft")) {
                i18 |= 2;
            } else if (list2.get(i19).equals("DeviceOrientation.portraitDown")) {
                i18 |= 4;
            } else if (list2.get(i19).equals("DeviceOrientation.landscapeRight")) {
                i18 |= 8;
            }
        }
        switch (i18) {
            case 0:
                this.f1527d.setRequestedOrientation(-1);
                break;
            case 1:
                this.f1527d.setRequestedOrientation(1);
                break;
            case 2:
                this.f1527d.setRequestedOrientation(0);
                break;
            case 3:
            case 6:
            case 7:
            case 9:
            case 12:
            case 13:
            case 14:
                this.f1527d.setRequestedOrientation(13);
                break;
            case 4:
                this.f1527d.setRequestedOrientation(9);
                break;
            case 5:
                this.f1527d.setRequestedOrientation(12);
                break;
            case 8:
                this.f1527d.setRequestedOrientation(8);
                break;
            case 10:
                this.f1527d.setRequestedOrientation(11);
                break;
            case 11:
                this.f1527d.setRequestedOrientation(2);
                break;
            case 15:
                this.f1527d.setRequestedOrientation(13);
                break;
        }
        result.success(null);
    }
}
