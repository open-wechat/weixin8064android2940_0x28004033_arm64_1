package com.tencent.mm.plugin.appbrand.luggage.export.wmpf;

import android.content.Intent;
import android.content.UriMatcher;
import android.os.Bundle;
import android.util.Log;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.pluginsdk.ui.tools.i6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import dl.dq;
import dl.fq;
import dl.s3;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import p91.b;
import p91.c;
import tw4.a;
import tw4.e1;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/luggage/export/wmpf/WMPFQRCodeDetectProxyUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "p91/b", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class WMPFQRCodeDetectProxyUI extends MMActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final b f80772f = new b(null);

    /* renamed from: e, reason: collision with root package name */
    public boolean f80773e;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        m2.j("MicroMsg.WMPFQRCodeDetectProxyUI", "finish() " + hashCode() + ' ' + Log.getStackTraceString(new Throwable()), null);
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.WMPFQRCodeDetectProxyUI", "onCreate " + hashCode(), null);
        super.onCreate(bundle);
        UriMatcher uriMatcher = WMPFAccessibleProvider.f80770d;
        if (!WMPFAccessibleProvider.f80771e) {
            finish();
            return;
        }
        Intent intent = getIntent();
        final String stringExtra = intent != null ? intent.getStringExtra("KEY_QRCODE_PATH") : null;
        if ((stringExtra == null || stringExtra.length() == 0) || !w6.k(stringExtra)) {
            finish();
            return;
        }
        e1.P(this, "\u6b63\u5728\u8bc6\u522b...", "", true, false, c.f325820d);
        RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
        new IListener<RecogQBarOfImageFileResultEvent>() { // from class: com.tencent.mm.plugin.appbrand.luggage.export.wmpf.WMPFQRCodeDetectProxyUI$onCreate$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.f80774d);
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileResultEvent event = (RecogQBarOfImageFileResultEvent) iEvent;
                o.g(event, "event");
                fq fqVar = event.f52010g;
                String str = fqVar != null ? fqVar.f212846a : null;
                String str2 = stringExtra;
                if (!o.b(str2, str)) {
                    return false;
                }
                i6 i6Var = i6.f181266a;
                int iB = i6Var.b(event);
                String strD = i6Var.d(event);
                int iC = i6Var.c(event);
                DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
                WMPFQRCodeDetectProxyUI wMPFQRCodeDetectProxyUI = this.f80774d;
                s3 s3Var = dealQBarStrEvent.f51426g;
                s3Var.f214054b = wMPFQRCodeDetectProxyUI;
                s3Var.f214053a = strD;
                s3Var.f214055c = iB;
                s3Var.f214056d = iC;
                s3Var.f214061i = 4;
                s3Var.f214065m = str2;
                s3Var.f214067o = true;
                dealQBarStrEvent.e();
                return true;
            }
        }.alive();
        long jCurrentTimeMillis = System.currentTimeMillis();
        dq dqVar = recogQBarOfImageFileEvent.f52008g;
        dqVar.f212627a = jCurrentTimeMillis;
        dqVar.f212628b = stringExtra;
        dqVar.f212630d = new HashSet();
        recogQBarOfImageFileEvent.e();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.WMPFQRCodeDetectProxyUI", "onDestroy() " + hashCode(), null);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        m2.j("MicroMsg.WMPFQRCodeDetectProxyUI", "onPause() " + hashCode(), null);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j("MicroMsg.WMPFQRCodeDetectProxyUI", "onResume() " + hashCode(), null);
        super.onResume();
        if (this.f80773e) {
            moveTaskToBack(true);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        m2.j("MicroMsg.WMPFQRCodeDetectProxyUI", "onStart() " + hashCode(), null);
        super.onStart();
        if (this.f80773e) {
            moveTaskToBack(true);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16, Bundle bundle) throws ClassNotFoundException {
        super.startActivityForResult(intent, i16, bundle);
        this.f80773e = true;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i16) throws ClassNotFoundException {
        super.startActivityForResult(intent, i16);
        this.f80773e = true;
    }
}
