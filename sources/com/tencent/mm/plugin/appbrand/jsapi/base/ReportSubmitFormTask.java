package com.tencent.mm.plugin.appbrand.jsapi.base;

import android.os.Parcel;
import android.os.Parcelable;
import c41.p;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import h21.o0;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.gf;
import wq4.h37;
import wq4.hf;

/* loaded from: classes4.dex */
public class ReportSubmitFormTask extends MainProcessTask {
    public static final Parcelable.Creator<ReportSubmitFormTask> CREATOR = new p();

    /* renamed from: f, reason: collision with root package name */
    public int f75384f;

    /* renamed from: g, reason: collision with root package name */
    public String f75385g;

    /* renamed from: h, reason: collision with root package name */
    public String f75386h;

    /* renamed from: i, reason: collision with root package name */
    public String f75387i;

    /* renamed from: m, reason: collision with root package name */
    public int f75388m;

    /* renamed from: n, reason: collision with root package name */
    public int f75389n;

    public ReportSubmitFormTask() {
    }

    public static void x(ReportSubmitFormTask reportSubmitFormTask, LinkedList linkedList) throws JSONException {
        linkedList.addAll(reportSubmitFormTask.y());
        JSONArray jSONArray = new JSONArray();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            h37 h37Var = (h37) it.next();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", h37Var.f400502d);
                jSONObject.put("appid", h37Var.f400503e);
                jSONObject.put("formid", h37Var.f400504f);
                jSONObject.put("pageid", h37Var.f400505g);
                jSONObject.put("appstate", h37Var.f400506h);
                jSONObject.put("appversion", h37Var.f400507i);
                jSONArray.put(jSONObject);
            } catch (Exception e16) {
                m2.e("MicroMsg.ReportSubmitFormTask", e16.getMessage(), null);
            }
        }
        j1.u().d().x(y2.USERINFO_APP_BRAND_FAILED_FORMID_STRING, jSONArray.toString());
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f75384f = parcel.readInt();
        this.f75385g = parcel.readString();
        this.f75386h = parcel.readString();
        this.f75387i = parcel.readString();
        this.f75388m = parcel.readInt();
        this.f75389n = parcel.readInt();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        l lVar = new l();
        lVar.f66574a = new gf();
        lVar.f66575b = new hf();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxausrevent/batchrecordwxatemplatemsgevent";
        lVar.f66577d = 1129;
        o oVarA = lVar.a();
        gf gfVar = (gf) oVarA.f66620a.f66594a;
        gfVar.f399851d = new LinkedList();
        h37 h37Var = new h37();
        h37Var.f400502d = this.f75384f;
        h37Var.f400503e = this.f75385g;
        h37Var.f400504f = this.f75386h;
        h37Var.f400505g = this.f75387i;
        h37Var.f400506h = this.f75388m;
        h37Var.f400507i = this.f75389n;
        gfVar.f399851d.add(h37Var);
        synchronized (getClass()) {
            gfVar.f399851d.addAll(y());
        }
        c3.d(oVarA, new c41.o(this, gfVar), false);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f75384f);
        parcel.writeString(this.f75385g);
        parcel.writeString(this.f75386h);
        parcel.writeString(this.f75387i);
        parcel.writeInt(this.f75388m);
        parcel.writeInt(this.f75389n);
    }

    public final LinkedList y() throws JSONException {
        LinkedList linkedList = new LinkedList();
        try {
            JSONArray jSONArray = new JSONArray((String) j1.u().d().m(y2.USERINFO_APP_BRAND_FAILED_FORMID_STRING, null));
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                h37 h37Var = new h37();
                h37Var.f400502d = jSONObject.getInt("type");
                h37Var.f400503e = jSONObject.getString("appid");
                h37Var.f400504f = jSONObject.getString("formid");
                h37Var.f400505g = jSONObject.getString("pageid");
                h37Var.f400506h = jSONObject.getInt("appstate");
                h37Var.f400507i = jSONObject.getInt("appversion");
                linkedList.add(h37Var);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.ReportSubmitFormTask", e16.getMessage(), null);
        }
        j1.u().d().x(y2.USERINFO_APP_BRAND_FAILED_FORMID_STRING, "");
        return linkedList;
    }

    public ReportSubmitFormTask(o0 o0Var) {
        this.f75385g = o0Var.f258267e;
        this.f75388m = o0Var.f258277r.f71036d;
        this.f75389n = o0Var.f258277r.pkgVersion;
    }
}
