package ui2;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.finder.FinderPoiLbsNativeAPI;
import di5.l;
import gf5.ee;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a implements FinderPoiLbsNativeAPI, FlutterPlugin {

    /* renamed from: d, reason: collision with root package name */
    public final l f373086d;

    public a(l onSelectLbsCb) {
        o.g(onSelectLbsCb, "onSelectLbsCb");
        this.f373086d = onSelectLbsCb;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FinderPoiLbsNativeAPI.Companion companion = FinderPoiLbsNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderPoiLbsNativeAPI.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        m2.j("FinderPoiLbsPlugin", "[onAttachedToEngine]", null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FinderPoiLbsNativeAPI.Companion companion = FinderPoiLbsNativeAPI.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FinderPoiLbsNativeAPI.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        m2.j("FinderPoiLbsPlugin", "[onDetachedFromEngine]", null);
    }

    @Override // com.tencent.pigeon.finder.FinderPoiLbsNativeAPI
    public void onSelectLbs(byte[] lbs, String city) {
        o.g(lbs, "lbs");
        o.g(city, "city");
        ee eeVar = new ee();
        eeVar.parseFrom(lbs);
        StringBuilder sb6 = new StringBuilder("[onSelectLbs] ");
        boolean[] zArr = eeVar.f239653p;
        sb6.append(zArr[2] ? eeVar.f239645e : "");
        sb6.append(" city:");
        sb6.append(city);
        m2.j("FinderPoiLbsPlugin", sb6.toString(), null);
        Intent intent = new Intent();
        String str = zArr[2] ? eeVar.f239645e : "";
        if (!(str == null || str.length() == 0)) {
            intent.putExtra("get_poi_classify_type", eeVar.f239649i);
            intent.putExtra("get_poi_address", zArr[4] ? eeVar.f239647g : "");
            intent.putExtra("get_poi_classify_id", zArr[1] ? eeVar.f239644d : "");
            intent.putExtra("get_poi_name", zArr[2] ? eeVar.f239645e : "");
            intent.putExtra("get_city", city);
        }
        this.f373086d.invoke(intent);
    }
}
