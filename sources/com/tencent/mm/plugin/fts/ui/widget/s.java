package com.tencent.mm.plugin.fts.ui.widget;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final Context f129977a;

    /* renamed from: b, reason: collision with root package name */
    public final ns2.g f129978b;

    public s(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f129977a = context;
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(ns2.g.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f129978b = (ns2.g) c1VarA;
    }

    public final ej.m a() {
        return (ej.m) ((oh5.n) this.f129978b.f314038o).getValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void b(ts2.i iVar, long j16) throws JSONException {
        try {
            String str = iVar.f366816b;
            ns2.g gVar = this.f129978b;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1422510894:
                        if (!str.equals("addbiz")) {
                            break;
                        } else {
                            gVar.W3(ph4.a.f327345o, ph4.b.f327366r);
                            break;
                        }
                    case -1148045923:
                        if (!str.equals("addfile")) {
                            break;
                        } else {
                            gVar.W3(ph4.a.f327345o, ph4.b.f327365q);
                            break;
                        }
                    case -847050311:
                        if (!str.equals("phototake")) {
                            break;
                        } else {
                            gVar.W3(ph4.a.f327345o, ph4.b.f327361m);
                            break;
                        }
                    case 534524935:
                        if (!str.equals("addfinder")) {
                            break;
                        } else {
                            gVar.W3(ph4.a.f327345o, ph4.b.f327367s);
                            break;
                        }
                    case 2003535278:
                        if (!str.equals("photoselect")) {
                            break;
                        } else {
                            gVar.W3(ph4.a.f327345o, ph4.b.f327362n);
                            break;
                        }
                }
            }
            JSONObject jSONObject = new JSONObject();
            gVar.K3(jSONObject);
            JSONObject jSONObject2 = iVar.f366819e;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("query", gVar.f314032f);
            jSONObject2.put("extParams", jSONObject.toString());
            ns2.g gVar2 = this.f129978b;
            Context context = this.f129977a;
            String liteAppId = iVar.f366818d;
            kotlin.jvm.internal.o.f(liteAppId, "liteAppId");
            String liteAppPath = iVar.f366817c;
            kotlin.jvm.internal.o.f(liteAppPath, "liteAppPath");
            String string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String minVersion = iVar.f366821g;
            kotlin.jvm.internal.o.f(minVersion, "minVersion");
            gVar2.U3(context, liteAppId, liteAppPath, string, minVersion, iVar.f366820f, j16);
        } catch (JSONException e16) {
            m2.n("MicroMsg.FTS.FTSActionBarAISearchViewModel", e16, "", new Object[0]);
        }
    }
}
