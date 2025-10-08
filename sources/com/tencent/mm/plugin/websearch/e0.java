package com.tencent.mm.plugin.websearch;

import com.tencent.mm.autogen.events.FTSEmojiDownloadedEvent;
import com.tencent.mm.autogen.events.SnsImageDownloadedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import dl.p9;
import dl.wv;
import gl.d4;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import yb0.g3;

/* loaded from: classes.dex */
public class e0 implements ht4.o0, mh4.r0 {

    /* renamed from: d, reason: collision with root package name */
    public volatile HashMap f171507d;

    /* renamed from: e, reason: collision with root package name */
    public volatile HashMap f171508e;

    /* renamed from: f, reason: collision with root package name */
    public volatile HashMap f171509f;

    /* renamed from: g, reason: collision with root package name */
    public volatile HashMap f171510g;

    /* renamed from: h, reason: collision with root package name */
    public volatile HashMap f171511h;

    /* renamed from: i, reason: collision with root package name */
    public volatile HashMap f171512i;

    /* renamed from: m, reason: collision with root package name */
    public final IListener f171513m;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f171514n;

    public e0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<FTSEmojiDownloadedEvent> iListener = new IListener<FTSEmojiDownloadedEvent>(b0Var) { // from class: com.tencent.mm.plugin.websearch.FTSWebViewImageLogic$1
            {
                this.__eventId = 1327212386;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FTSEmojiDownloadedEvent fTSEmojiDownloadedEvent = (FTSEmojiDownloadedEvent) iEvent;
                p9 p9Var = fTSEmojiDownloadedEvent.f51579g;
                if (p9Var.f213819a == 2) {
                    m2.j("MicroMsg.WebSearch.FTSWebViewImageLogic", "Emoji Download callback %s", p9Var.f213825g);
                    if (this.f171444d.f171509f.containsKey(fTSEmojiDownloadedEvent.f51579g.f213825g)) {
                        synchronized (this.f171444d.f171509f) {
                            int iIntValue = ((Integer) this.f171444d.f171512i.get(fTSEmojiDownloadedEvent.f51579g.f213825g)).intValue();
                            HashSet hashSet = (HashSet) this.f171444d.f171509f.get(fTSEmojiDownloadedEvent.f51579g.f213825g);
                            JSONArray jSONArray = new JSONArray();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                String str = (String) it.next();
                                String str2 = "weixin://fts/emoji?path=" + fTSEmojiDownloadedEvent.f51580h.f213907a;
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put(d4.COL_ID, str);
                                    jSONObject.put("src", str2);
                                } catch (JSONException unused) {
                                }
                                jSONArray.put(jSONObject);
                            }
                            ((cj4.e) ((g3) bv4.n0.c(g3.class))).Ba(iIntValue, 0, jSONArray.toString());
                            this.f171444d.f171509f.remove(fTSEmojiDownloadedEvent.f51579g.f213825g);
                            this.f171444d.f171512i.remove(fTSEmojiDownloadedEvent.f51579g.f213825g);
                        }
                    }
                }
                return false;
            }
        };
        this.f171513m = iListener;
        IListener<SnsImageDownloadedEvent> iListener2 = new IListener<SnsImageDownloadedEvent>(b0Var) { // from class: com.tencent.mm.plugin.websearch.FTSWebViewImageLogic$2
            {
                this.__eventId = -1231290816;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsImageDownloadedEvent snsImageDownloadedEvent = (SnsImageDownloadedEvent) iEvent;
                if (snsImageDownloadedEvent instanceof SnsImageDownloadedEvent) {
                    wv wvVar = snsImageDownloadedEvent.f52156g;
                    if (wvVar.f214502a == 2) {
                        m2.j("MicroMsg.WebSearch.FTSWebViewImageLogic", "[%s][media:%s]Download callback", "[image-flow]", wvVar.f214504c);
                        if (this.f171445d.f171508e.containsKey(snsImageDownloadedEvent.f52156g.f214504c)) {
                            synchronized (this.f171445d.f171508e) {
                                int iIntValue = ((Integer) this.f171445d.f171511h.get(snsImageDownloadedEvent.f52156g.f214504c)).intValue();
                                HashSet hashSet = (HashSet) this.f171445d.f171508e.get(snsImageDownloadedEvent.f52156g.f214504c);
                                JSONArray jSONArray = new JSONArray();
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    String str = (String) it.next();
                                    String str2 = "weixin://fts/sns?path=" + w6.i(snsImageDownloadedEvent.f52156g.f214505d, false);
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put(d4.COL_ID, str);
                                        jSONObject.put("src", str2);
                                    } catch (JSONException unused) {
                                    }
                                    jSONArray.put(jSONObject);
                                }
                                ((cj4.e) ((g3) bv4.n0.c(g3.class))).Ba(iIntValue, 0, jSONArray.toString());
                                this.f171445d.f171508e.remove(snsImageDownloadedEvent.f52156g.f214504c);
                                this.f171445d.f171511h.remove(snsImageDownloadedEvent.f52156g.f214504c);
                            }
                        }
                    }
                }
                return false;
            }
        };
        this.f171514n = iListener2;
        this.f171507d = new HashMap();
        this.f171508e = new HashMap();
        this.f171510g = new HashMap();
        this.f171511h = new HashMap();
        this.f171509f = new HashMap();
        this.f171512i = new HashMap();
        iListener2.alive();
        iListener.alive();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.ma().add(this);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (u0Var == null || u0Var.f264845d == null) {
            return;
        }
        synchronized (this.f171507d) {
            m2.j("MicroMsg.WebSearch.FTSWebViewImageLogic", "event %s\uff0ceventData %s", str, u0Var.toString());
            String string = u0Var.f264845d.toString();
            if (this.f171507d.containsKey(string) && this.f171510g.containsKey(string)) {
                m2.j("MicroMsg.WebSearch.FTSWebViewImageLogic", "notify avatar changed %s", string);
                int iIntValue = ((Integer) this.f171510g.get(string)).intValue();
                HashSet hashSet = new HashSet((HashSet) this.f171507d.get(string));
                JSONArray jSONArray = new JSONArray();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                    String str3 = "weixin://fts/avatar?path=" + com.tencent.mm.modelavatar.b1.da().f(string, false, false);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(d4.COL_ID, str2);
                        jSONObject.put("src", str3);
                    } catch (JSONException unused) {
                    }
                    jSONArray.put(jSONObject);
                }
                ((cj4.e) ((g3) bv4.n0.c(g3.class))).Ba(iIntValue, 0, jSONArray.toString());
                this.f171507d.remove(string);
                this.f171510g.remove(string);
            }
        }
    }
}
