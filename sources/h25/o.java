package h25;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.media.base.image.BaseQRCodeScanComponent;
import wq4.zk0;
import zx4.y0;

/* loaded from: classes3.dex */
public final class o extends BaseQRCodeScanComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.media.base.image.BaseQRCodeScanComponent
    public y0 L3(z43.d scanResult) {
        zk0 zk0Var;
        kotlin.jvm.internal.o.g(scanResult, "scanResult");
        y0 y0VarL3 = super.L3(scanResult);
        y0VarL3.f448159i = 8;
        y0VarL3.f448156f = 30;
        y0VarL3.f448154d = true;
        Intent intent = getIntent();
        y0VarL3.f448160j = intent != null ? intent.getBundleExtra("_stat_obj") : null;
        l43.k kVar = scanResult.f441925f;
        e25.c cVar = kVar instanceof e25.c ? (e25.c) kVar : null;
        if (cVar != null && (zk0Var = cVar.f218074a) != null) {
            y0VarL3.f448162l = zk0Var.f416107s;
            y0VarL3.f448161k = zk0Var.f416111u;
            y0VarL3.f448163m = ((e25.c) kVar).f();
        }
        Bundle bundle = y0VarL3.f448160j;
        if (bundle == null) {
            m2.j("MediaGallery.RecordOCRComponent", "addStatInfo4AppBrand, statObj is null", null);
            bundle = new Bundle();
            y0VarL3.f448160j = bundle;
        }
        Intent intent2 = getActivity().getIntent();
        if (intent2 != null) {
            int intExtra = intent2.getIntExtra("chatTypeForAppbrand", -1);
            int intExtra2 = intent2.getIntExtra("from_scene", 0);
            m2.j("MediaGallery.RecordOCRComponent", "addStatInfo4AppBrand, fromScene: %d, chatType: %d", Integer.valueOf(intExtra2), Integer.valueOf(intExtra));
            if (1 == intExtra2) {
                bundle.putInt("LaunchCodeScene_ScanScene", 4);
            } else {
                bundle.putInt("LaunchCodeScene_ScanScene", 1);
                bundle.putInt("LaunchCodeScene_ChatType", intExtra);
            }
        }
        Bundle bundle2 = y0VarL3.f448160j;
        if (bundle2 == null) {
            m2.j("MediaGallery.RecordOCRComponent", "addStatInfo4GetA8Key, statObj is null", null);
            bundle2 = new Bundle();
            y0VarL3.f448160j = bundle2;
        }
        Intent intent3 = getActivity().getIntent();
        if (intent3 != null) {
            try {
                lf0.g gVar = new lf0.g(intent3.getStringExtra("params"));
                long jOptLong = gVar.optLong("msgSvrId");
                String strOptString = gVar.optString("msgTalker");
                String strOptString2 = gVar.optString("msgSender");
                bundle2.putLong("serverMsgID", jOptLong);
                bundle2.putString("geta8key_username", strOptString);
                bundle2.putString("msgUsername", strOptString2);
                bundle2.putInt("KMsgType", 49);
                bundle2.putInt("KAppMsgType", 19);
            } catch (Exception unused) {
                m2.e("MediaGallery.RecordOCRComponent", "addStatInfo4GetA8Key, parse params error", null);
            }
        }
        return y0VarL3;
    }
}
