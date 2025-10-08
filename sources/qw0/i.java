package qw0;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import java.io.UnsupportedEncodingException;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import rg0.j1;
import uw0.g0;
import uw0.j;
import ww0.k;

/* loaded from: classes13.dex */
public final class i extends a {

    /* renamed from: c, reason: collision with root package name */
    public Activity f340562c;

    /* renamed from: d, reason: collision with root package name */
    public SubscribeMsgSettingData f340563d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f340564e;

    /* renamed from: b, reason: collision with root package name */
    public final int f340561b = 1;

    /* renamed from: f, reason: collision with root package name */
    public final rw0.a f340565f = new rw0.a();

    @Override // qw0.c
    public void a(String bizUsername, b l16) {
        o.g(bizUsername, "bizUsername");
        o.g(l16, "l");
        Activity activity = this.f340562c;
        if (activity == null) {
            o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            throw null;
        }
        SubscribeMsgSettingData subscribeMsgSettingData = (SubscribeMsgSettingData) activity.getIntent().getParcelableExtra("key_biz_data");
        this.f340563d = subscribeMsgSettingData;
        if (subscribeMsgSettingData != null) {
            ((j) l16).a(subscribeMsgSettingData);
            i(this.f340563d, bizUsername);
            j(0);
        } else {
            k kVar = new k(bizUsername, new h(this, l16, bizUsername));
            nw0.f fVar = new nw0.f(bizUsername, 3);
            fVar.f314853f = kVar;
            fVar.a(nw0.b.f314845a);
        }
    }

    @Override // qw0.c
    public void b(boolean z16) {
        this.f340564e = true;
        SubscribeMsgSettingData subscribeMsgSettingData = this.f340563d;
        if (subscribeMsgSettingData != null) {
            subscribeMsgSettingData.f67715e = z16;
        }
        this.f340565f.f350257d = z16;
        j(1);
    }

    @Override // qw0.c
    public uw0.f c(MMActivity activity) {
        o.g(activity, "activity");
        return new g0(activity, new f(this, activity));
    }

    @Override // qw0.a
    public void d(Activity activity) {
        String stringExtra;
        o.g(activity, "activity");
        this.f340562c = activity;
        Intent intent = activity.getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("service_notify_session_id")) == null) {
            stringExtra = "";
        }
        String str = j1.b().j() + '_' + System.currentTimeMillis();
        rw0.a aVar = this.f340565f;
        aVar.getClass();
        o.g(str, "<set-?>");
        aVar.f350258e = str;
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = aVar.f350258e;
        }
        aVar.getClass();
        o.g(stringExtra, "<set-?>");
        aVar.f350256c = stringExtra;
        Intent intent2 = activity.getIntent();
        aVar.f350254a = intent2 != null ? intent2.getIntExtra("key_enter_scene", 0) : 0;
    }

    @Override // qw0.a
    public void g(Activity activity) {
        o.g(activity, "activity");
        if (!this.f340564e || this.f340563d == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_biz_data", this.f340563d);
        activity.setResult(-1, intent);
    }

    public final void h(SubscribeMsgTmpItem subscribeMsgTmpItem) {
        String str = subscribeMsgTmpItem.f67683f;
        rw0.a aVar = this.f340565f;
        aVar.getClass();
        o.g(str, "<set-?>");
        aVar.f350260g = str;
        aVar.getClass();
        String str2 = subscribeMsgTmpItem.f67682e;
        o.g(str2, "<set-?>");
        aVar.f350261h = str2;
        aVar.f350259f = subscribeMsgTmpItem.f67700z;
    }

    public final void i(SubscribeMsgSettingData subscribeMsgSettingData, String str) {
        List<SubscribeMsgTmpItem> list;
        if (subscribeMsgSettingData == null) {
            return;
        }
        rw0.a aVar = this.f340565f;
        aVar.getClass();
        o.g(str, "<set-?>");
        aVar.f350255b = str;
        aVar.f350257d = subscribeMsgSettingData.f67715e;
        SubscribeMsgSettingData subscribeMsgSettingData2 = this.f340563d;
        if (subscribeMsgSettingData2 == null || (list = subscribeMsgSettingData2.f67716f) == null) {
            return;
        }
        if (list.isEmpty()) {
            aVar.getClass();
            aVar.f350262i = "[]";
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (SubscribeMsgTmpItem subscribeMsgTmpItem : list) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("templateTitle", subscribeMsgTmpItem.f67682e);
            jSONObject.put("status", subscribeMsgTmpItem.f67687m);
            jSONObject.put("templateID", subscribeMsgTmpItem.f67683f);
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        o.f(string, "toString(...)");
        try {
            String strB = r0.b(string, ProtocolPackage.ServerEncoding);
            o.f(strB, "encode(...)");
            string = strB;
        } catch (UnsupportedEncodingException e16) {
            m2.s("MicroMsg.WxaSubscribeMsgSettingPagePresenter", e16.toString(), null);
        }
        aVar.getClass();
        aVar.f350262i = string;
    }

    public final void j(int i16) {
        rw0.e eVar = rw0.e.f350287a;
        rw0.a reportInfo = this.f340565f;
        o.g(reportInfo, "reportInfo");
        ql3.f fVar = ql3.f.INSTANCE;
        Object[] objArr = new Object[10];
        objArr[0] = reportInfo.f350255b;
        objArr[1] = reportInfo.f350256c;
        objArr[2] = Integer.valueOf(reportInfo.f350254a);
        objArr[3] = reportInfo.f350258e;
        objArr[4] = Integer.valueOf(reportInfo.f350259f);
        objArr[5] = Integer.valueOf(i16);
        objArr[6] = Integer.valueOf(reportInfo.f350257d ? 1 : 0);
        objArr[7] = reportInfo.f350260g;
        objArr[8] = reportInfo.f350261h;
        objArr[9] = i16 > 0 ? "[]" : reportInfo.f350262i;
        fVar.c(35855, objArr);
    }
}
