package ah1;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.RoamSelectContactUI;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.tc;
import com.tencent.pigeon.roam_backup.BackupPigeonApi;
import com.tencent.pigeon.roam_backup.PigeonDeviceInfo;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import th1.a2;
import th1.w1;

/* loaded from: classes7.dex */
public final class f0 implements BackupPigeonApi, FlutterPlugin, ActivityAware {

    /* renamed from: d, reason: collision with root package name */
    public Activity f3354d;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f3354d = binding.getActivity();
        com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().a(true);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "onAttachedToEngine", null);
        BackupPigeonApi.Companion companion = BackupPigeonApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        BackupPigeonApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f3354d = null;
        com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().a(false);
        m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "onDetachedFromActivity", null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f3354d = null;
        com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().a(false);
        m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "onDetachedFromActivityForConfigChanges", null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "onDetachedFromEngine", null);
        BackupPigeonApi.Companion companion = BackupPigeonApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        kotlin.jvm.internal.o.f(binaryMessenger, "getBinaryMessenger(...)");
        BackupPigeonApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f3354d = binding.getActivity();
        com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().a(true);
        m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "onReattachedToActivityForConfigChanges", null);
    }

    @Override // com.tencent.pigeon.roam_backup.BackupPigeonApi
    public void openSAFDirTree(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        Activity activity = this.f3354d;
        if (activity == null) {
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl("")));
            return;
        }
        m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "Device is not initialize, try to get a new device from system", null);
        List listB = kh1.v.f289500a.b();
        if (((ArrayList) listB).isEmpty()) {
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl("error_no_udisk_devices")));
            return;
        }
        ih1.d dVarA = ih1.d.a((ih1.d) ph5.n0.g0(listB), null, null, null, null, "/", null, null, 111, null);
        m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "Open saf ui and request permission. rootDevice=" + dVarA, null);
        Intent intentD = mh1.g.f304946a.d(dVarA);
        kotlin.jvm.internal.o.d(intentD);
        ph1.k1.f327230a.a(null);
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        ((tc) ((MMFragmentActivity) activity).startActivityForResult(intentD)).f196675a = new z(callback, activity);
    }

    @Override // com.tencent.pigeon.roam_backup.BackupPigeonApi
    public void openSAFDirTreeOfDevice(PigeonDeviceInfo deviceInfo, di5.l callback) {
        ih1.d dVarE;
        kotlin.jvm.internal.o.g(deviceInfo, "deviceInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (this.f3354d == null) {
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl("error_context_null")));
            return;
        }
        kh1.v vVar = kh1.v.f289500a;
        List listB = vVar.b();
        StringBuilder sb6 = new StringBuilder("Count of available devices is ");
        ArrayList arrayList = (ArrayList) listB;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", sb6.toString(), null);
        if (arrayList.isEmpty()) {
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl("error_no_udisk_devices")));
            return;
        }
        if (kotlin.jvm.internal.o.b(deviceInfo.getDeviceId(), "deviceId@raom-at")) {
            dVarE = hh1.l.f261626a.a();
        } else {
            String deviceId = deviceInfo.getDeviceId();
            kotlin.jvm.internal.o.d(deviceId);
            dVarE = vVar.e(deviceId);
            if (dVarE == null) {
                String deviceId2 = deviceInfo.getDeviceId();
                kotlin.jvm.internal.o.d(deviceId2);
                ih1.f fVar = ih1.g.f270032d;
                Long deviceType = deviceInfo.getDeviceType();
                kotlin.jvm.internal.o.d(deviceType);
                ih1.g gVarA = fVar.a((int) deviceType.longValue());
                String deviceNickname = deviceInfo.getDeviceNickname();
                String str = deviceNickname == null ? "" : deviceNickname;
                String deviceRemark = deviceInfo.getDeviceRemark();
                String str2 = deviceRemark == null ? "" : deviceRemark;
                String devicePath = deviceInfo.getDevicePath();
                String str3 = devicePath == null ? "" : devicePath;
                String deviceUUID = deviceInfo.getDeviceUUID();
                String str4 = deviceUUID == null ? "" : deviceUUID;
                String uriPath = deviceInfo.getUriPath();
                dVarE = new ih1.d(deviceId2, gVarA, str, str2, str3, str4, uriPath == null ? "" : uriPath);
            }
        }
        Activity activity = this.f3354d;
        if (dVarE.f270026f.length() == 0) {
            String str5 = ((ih1.d) ph5.n0.g0(listB)).f270026f;
            kotlin.jvm.internal.o.g(str5, "<set-?>");
            dVarE.f270026f = str5;
        }
        Intent intentD = mh1.g.f304946a.d(ih1.d.a(dVarE, null, null, null, null, "/", null, null, 111, null));
        kotlin.jvm.internal.o.d(intentD);
        ph1.k1.f327230a.a(null);
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        ((tc) ((MMFragmentActivity) activity).startActivityForResult(intentD)).f196675a = new c0(callback, dVarE, activity);
    }

    @Override // com.tencent.pigeon.roam_backup.BackupPigeonApi
    public void selectConversationByName(List alreadySelected, di5.l callback) {
        kotlin.jvm.internal.o.g(alreadySelected, "alreadySelected");
        kotlin.jvm.internal.o.g(callback, "callback");
        Activity activity = this.f3354d;
        if (activity == null) {
            m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "selectConversationByName activity is null", null);
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
            return;
        }
        kotlin.jvm.internal.o.d(activity);
        Intent intent = new Intent(activity, (Class<?>) RoamSelectContactUI.class);
        intent.putExtra("contactListShowSize", true);
        intent.putExtra("contactListSortType", 3);
        intent.putExtra("titile", activity.getString(R.string.mzg));
        intent.putExtra("already_select_contact", (String[]) alreadySelected.toArray(new String[0]));
        x1 x1Var = x1.f87503f;
        intent.putExtra("reportPageId", 4L);
        intent.putExtra("contactListPushDownAnim", true);
        d05.j0.a(intent, th1.f.class);
        d05.j0.a(intent, th1.n0.class);
        d05.j0.a(intent, th1.w0.class);
        d05.j0.a(intent, w1.class);
        d05.j0.a(intent, th1.e1.class);
        d05.j0.a(intent, th1.o1.class);
        d05.j0.a(intent, th1.t1.class);
        d05.j0.a(intent, a2.class);
        ((tc) ((MMFragmentActivity) activity).startActivityForResult(intent)).f196675a = new d0(callback);
    }

    @Override // com.tencent.pigeon.roam_backup.BackupPigeonApi
    public void selectConversationBylabel(List alreadySelected, di5.l callback) {
        kotlin.jvm.internal.o.g(alreadySelected, "alreadySelected");
        kotlin.jvm.internal.o.g(callback, "callback");
        Activity activity = this.f3354d;
        if (activity == null) {
            m2.j("MicroMsg.RoamBackup.FlutterBackupPlugin", "selectConversationlabels activity is null", null);
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
            return;
        }
        kotlin.jvm.internal.o.d(activity);
        Intent intent = new Intent();
        ArrayList<String> arrayList = new ArrayList<>(alreadySelected.size());
        Iterator it = alreadySelected.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        intent.putStringArrayListExtra("label_id", arrayList);
        intent.setClassName(activity, "com.tencent.mm.plugin.label.ui.ContactLabelSelectUI");
        ((tc) ((MMFragmentActivity) activity).startActivityForResult(intent)).f196675a = new e0(callback);
    }
}
