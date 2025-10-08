package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.webkit.ValueCallback;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandTaskProxyUI;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.ui.ma;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.n9;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import vz1.d4;
import wq4.ao0;

/* loaded from: classes8.dex */
public final class OpenFileRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final Parcelable.Creator<OpenFileRequest> CREATOR = new g2();

    /* renamed from: h */
    private static final String f76235h = "MicroMsg.AppBrand.OpenFileRequest";

    /* renamed from: d */
    public String f76236d;

    /* renamed from: e */
    public String f76237e;

    /* renamed from: f */
    public String f76238f;

    /* renamed from: g */
    public boolean f76239g;

    public static final class OpenResult extends AppBrandProxyUIProcessTask$ProcessResult {
        public static final Parcelable.Creator<OpenResult> CREATOR = new p2();

        /* renamed from: d */
        public int f76240d;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
        public void readParcel(Parcel parcel) {
            this.f76240d = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f76240d);
        }
    }

    /* loaded from: classes13.dex */
    public static final class a extends com.tencent.mm.plugin.appbrand.ipc.v {

        /* renamed from: p */
        private static final int f76241p = a.class.hashCode() & 65535;

        /* renamed from: i */
        private boolean f76247i;

        /* renamed from: o */
        private byte f76250o;

        /* renamed from: d */
        private String f76242d = "";

        /* renamed from: e */
        private String f76243e = "";

        /* renamed from: f */
        private String f76244f = "";

        /* renamed from: g */
        private String f76245g = "";

        /* renamed from: h */
        private String f76246h = "";

        /* renamed from: m */
        private oc0.v f76248m = null;

        /* renamed from: n */
        private ValueCallback<String> f76249n = new o2(this);

        @ve0.a
        /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.file.OpenFileRequest$a$a */
        /* loaded from: classes4.dex */
        public static final class C0055a implements com.tencent.mm.ipcinvoker.i<IPCString, IPCInteger> {
            private C0055a() {
            }

            @Override // com.tencent.mm.ipcinvoker.j
            public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
                IPCString iPCString = (IPCString) obj;
                if (iPCString == null) {
                    com.tencent.mm.sdk.platformtools.m2.e(OpenFileRequest.f76235h, "IPCFav data null", null);
                    return;
                }
                DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
                String str = w6.r(iPCString.f64406d) + "." + w6.o(iPCString.f64406d);
                d4 d4Var = (d4) bv4.n0.c(d4.class);
                String str2 = iPCString.f64406d;
                ((com.tencent.mm.pluginsdk.model.y1) d4Var).getClass();
                com.tencent.mm.pluginsdk.model.x1.i(doFavoriteEvent, 13, str2, str, "", true);
                doFavoriteEvent.e();
                if (rVar != null) {
                    rVar.a(new IPCInteger(doFavoriteEvent.f51438h.f212683a));
                }
            }
        }

        public void F() {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(this.f76243e), C0055a.class, new k2(this));
        }

        public oc0.v G(boolean z16) {
            oc0.v vVar;
            if (!z16 && (vVar = this.f76248m) != null) {
                return vVar;
            }
            oc0.v vVar2 = this.f76248m;
            if (vVar2 != null) {
                vVar2.f317779a = true;
            }
            this.f76248m = new i2(this);
            if (getAppBrandTaskProxyUI() != null) {
                getAppBrandTaskProxyUI().A = this.f76248m;
            }
            return this.f76248m;
        }

        public void H(String str, String str2) {
            String strB = mt4.g.b(str2);
            OpenResult openResult = new OpenResult();
            try {
                Intent intent = new Intent();
                intent.setPackage(null);
                intent.setAction("android.intent.action.VIEW");
                com.tencent.mm.sdk.platformtools.i1.e(getActivityContext(), intent, new r6(z7.a(str)), strB, false);
                intent.addFlags(268435456);
                intent.addFlags(524288);
                MMActivity activityContext = getActivityContext();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(activityContext, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/file/OpenFileRequest$OpenLogic", "openOuterAppDirectly", "(Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activityContext.startActivity((Intent) arrayList.get(0));
                ie0.a.f(activityContext, "com/tencent/mm/plugin/appbrand/jsapi/file/OpenFileRequest$OpenLogic", "openOuterAppDirectly", "(Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                openResult.f76240d = 0;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(OpenFileRequest.f76235h, "start outer view with mime(%s), e = %s", strB, e16);
                openResult.f76240d = 2147483646;
                x3.h(new h2(this));
            }
            finishProcess(openResult);
        }

        private void I() throws Resources.NotFoundException {
            MMActivity activityContext = getActivityContext();
            MMActivity activityContext2 = getActivityContext();
            Object obj = u3.j.f369215a;
            n9.f(activityContext, u3.f.a(activityContext2, R.color.a07));
            ((nc0.u) ((oc0.r) bv4.n0.c(oc0.r.class))).getClass();
            com.tencent.mm.xwebutil.i.f201469b = null;
            if (getAppBrandTaskProxyUI() == null) {
                HashMap map = new HashMap();
                map.put("extra_param_open_file_scene", String.valueOf(10));
                oc0.r rVar = (oc0.r) bv4.n0.c(oc0.r.class);
                MMActivity activityContext3 = getActivityContext();
                String str = this.f76243e;
                String str2 = this.f76244f;
                String str3 = this.f76245g;
                String str4 = this.f76246h;
                ValueCallback<String> valueCallback = this.f76249n;
                oc0.v vVarG = G(true);
                boolean z16 = this.f76247i;
                ((nc0.u) rVar).getClass();
                com.tencent.mm.xwebutil.i.d(activityContext3, str, str2, str3, str4, false, map, valueCallback, vVarG, z16);
                return;
            }
            getAppBrandTaskProxyUI().f73957s = this.f76242d;
            AppBrandTaskProxyUI appBrandTaskProxyUI = getAppBrandTaskProxyUI();
            String str5 = this.f76243e;
            String str6 = this.f76245g;
            String str7 = this.f76246h;
            String str8 = this.f76244f;
            boolean z17 = this.f76247i;
            appBrandTaskProxyUI.f73958t = str5;
            appBrandTaskProxyUI.f73959u = str6;
            appBrandTaskProxyUI.f73960v = str7;
            appBrandTaskProxyUI.f73961w = str8;
            appBrandTaskProxyUI.f73962x = z17;
            getAppBrandTaskProxyUI().B = this.f76249n;
            AppBrandTaskProxyUI appBrandTaskProxyUI2 = getAppBrandTaskProxyUI();
            appBrandTaskProxyUI2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTaskProxyUI", "creatFilesFloatball() processName:%s", com.tencent.mm.app.z.f51272c);
            fa1.a aVar = new fa1.a(new s83.i(appBrandTaskProxyUI2.getContext()));
            appBrandTaskProxyUI2.f73956r = aVar;
            String str9 = appBrandTaskProxyUI2.f73958t;
            String str10 = appBrandTaskProxyUI2.f73959u;
            String str11 = appBrandTaskProxyUI2.f73957s;
            String str12 = com.tencent.mm.app.z.f51272c;
            boolean z18 = appBrandTaskProxyUI2.f73962x;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandFilesMultiTaskHelper", "onCreate, filePath:%s fileExt:%s ", str9, str10);
            aVar.f227591y = appBrandTaskProxyUI2;
            aVar.y(4, ji1.n.c(str9));
            Boolean bool = Boolean.FALSE;
            ao0 ao0Var = aVar.f227590x;
            ao0Var.set(0, bool);
            ao0Var.set(1, str9);
            ao0Var.set(2, str10);
            ao0Var.set(3, str11);
            ao0Var.set(4, str12);
            ao0Var.set(6, Boolean.valueOf(z18));
            ao0Var.set(5, 0);
            try {
                aVar.f13397a.field_data = ao0Var.toByteArray();
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandFilesMultiTaskHelper", "handleMultiTaskInfoClicked", e16);
            }
            aVar.J();
            fa1.a aVar2 = appBrandTaskProxyUI2.f73956r;
            String str13 = appBrandTaskProxyUI2.f73959u;
            String str14 = appBrandTaskProxyUI2.f73961w;
            MultiTaskInfo multiTaskInfo = aVar2.f13397a;
            multiTaskInfo.E0().set(1, str14);
            multiTaskInfo.E0().set(4, str13);
            aVar2.J();
            MMToClientEvent.x(appBrandTaskProxyUI2.f73957s, appBrandTaskProxyUI2.D);
            oc0.s sVar = (oc0.s) bv4.n0.c(oc0.s.class);
            boolean zS = getAppBrandTaskProxyUI().f73956r.s();
            MMActivity activityContext4 = getActivityContext();
            String str15 = this.f76243e;
            String str16 = this.f76244f;
            String str17 = this.f76245g;
            String str18 = this.f76246h;
            ValueCallback<String> valueCallback2 = this.f76249n;
            oc0.v vVarG2 = G(true);
            String str19 = this.f76242d;
            boolean z19 = this.f76247i;
            ((nc0.w) sVar).getClass();
            xn0.c.f(zS, false, false, activityContext4, str15, str16, str17, str18, 10, valueCallback2, vVarG2, true, str19, z19, false);
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.v
        public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) throws Resources.NotFoundException {
            String strSubstring;
            OpenFileRequest openFileRequest = (OpenFileRequest) appBrandProxyUIProcessTask$ProcessRequest;
            this.f76242d = openFileRequest.f76238f;
            this.f76243e = openFileRequest.f76236d;
            this.f76245g = openFileRequest.f76237e;
            this.f76247i = openFileRequest.f76239g;
            this.f76246h = Integer.toString(getActivityContext().hashCode());
            if (com.tencent.mm.sdk.platformtools.a0.c()) {
                H(this.f76243e, this.f76245g);
                return;
            }
            try {
                int iLastIndexOf = this.f76243e.lastIndexOf(47) + 1;
                if (iLastIndexOf < 0 || iLastIndexOf == this.f76243e.length()) {
                    iLastIndexOf = 0;
                }
                String str = this.f76243e;
                strSubstring = str.substring(iLastIndexOf, str.length());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(OpenFileRequest.f76235h, "get file name error " + e16.getMessage(), null);
                strSubstring = "";
            }
            this.f76244f = strSubstring;
            I();
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.v, com.tencent.mm.ui.qc
        public void mmOnActivityResult(int i16, int i17, Intent intent) {
            if (f76241p != i16) {
                finishProcess(null);
                return;
            }
            OpenResult openResult = new OpenResult();
            if (-1 == i17) {
                openResult.f76240d = 0;
            } else {
                openResult.f76240d = Integer.MAX_VALUE;
            }
            finishProcess(openResult);
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.v
        public void onConfigurationChanged(Configuration configuration) {
            super.onConfigurationChanged(configuration);
            ma.g(getActivityContext(), 2 == configuration.orientation);
        }

        @Override // com.tencent.mm.plugin.appbrand.ipc.v
        public void onProcessInterrupted() {
            super.onProcessInterrupted();
            getActivityContext().getWindow().setBackgroundDrawableResource(R.color.a9e);
        }
    }

    public OpenFileRequest() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<? extends com.tencent.mm.plugin.appbrand.ipc.v> getTaskClass() {
        return a.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public String getUIAlias() {
        return "QbDocumentReader";
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public boolean noActionBar() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public void readParcel(Parcel parcel) {
        super.readParcel(parcel);
        this.f76236d = parcel.readString();
        this.f76237e = parcel.readString();
        this.f76238f = parcel.readString();
        this.f76239g = parcel.readInt() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.f76236d);
        parcel.writeString(this.f76237e);
        parcel.writeString(this.f76238f);
        parcel.writeInt(this.f76239g ? 1 : 0);
    }

    public OpenFileRequest(Parcel parcel) {
        super(parcel);
    }
}
