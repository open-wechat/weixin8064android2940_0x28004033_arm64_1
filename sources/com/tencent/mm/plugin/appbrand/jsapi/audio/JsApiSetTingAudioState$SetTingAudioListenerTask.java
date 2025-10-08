package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.core.AssetExtension;
import dl.ik;
import java.util.HashMap;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001KB'\b\u0016\u0012\f\u0010F\u001a\b\u0012\u0002\b\u0003\u0018\u00010E\u0012\u0006\u0010\u001b\u001a\u00020\u0014\u0012\u0006\u0010!\u001a\u00020\t\u00a2\u0006\u0004\bG\u0010HB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\bG\u0010IJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R$\u0010-\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00101\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R$\u00105\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010*\"\u0004\b4\u0010,R$\u00108\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0007\u0010(\u001a\u0004\b6\u0010*\"\u0004\b7\u0010,R\"\u0010<\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b9\u0010\u0017\u001a\u0004\b:\u0010\u001e\"\u0004\b;\u0010 R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C\u00a8\u0006L"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/audio/JsApiSetTingAudioState$SetTingAudioListenerTask", "Lcom/tencent/mm/plugin/appbrand/ipc/MainProcessTask;", "Loh5/f0;", "w", BaseSwitches.V, "Landroid/os/Parcel;", "parcel", "q", "dest", "", "flags", "writeToParcel", "Lcom/tencent/mm/plugin/appbrand/v0;", "g", "Lcom/tencent/mm/plugin/appbrand/v0;", "F", "()Lcom/tencent/mm/plugin/appbrand/v0;", ExifInterface.GPS_DIRECTION_TRUE, "(Lcom/tencent/mm/plugin/appbrand/v0;)V", "lifeCycleListener", "Lcom/tencent/mm/plugin/appbrand/jsapi/l;", "h", "Lcom/tencent/mm/plugin/appbrand/jsapi/l;", "I", "()Lcom/tencent/mm/plugin/appbrand/jsapi/l;", ExifInterface.LONGITUDE_WEST, "(Lcom/tencent/mm/plugin/appbrand/jsapi/l;)V", "service", "i", "D", "()I", "O", "(I)V", "callbackId", "m", "G", "U", "pkgType", "", "n", "Ljava/lang/String;", "C", "()Ljava/lang/String;", "N", "(Ljava/lang/String;)V", "brandName", "o", "B", "L", "appUserName", "p", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "K", "appId", ExifInterface.LONGITUDE_EAST, "R", "jsonResult", "r", "z", "J", "action", "", "s", "Z", "H", "()Z", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Z)V", "sendPreemptedEvent", "Lcom/tencent/mm/plugin/appbrand/jsapi/f;", "jsApi", "<init>", "(Lcom/tencent/mm/plugin/appbrand/jsapi/f;Lcom/tencent/mm/plugin/appbrand/jsapi/l;I)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/audio/j2", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class JsApiSetTingAudioState$SetTingAudioListenerTask extends MainProcessTask {
    public static final j2 CREATOR = new j2(null);

    /* renamed from: f, reason: collision with root package name */
    public final String f74638f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public com.tencent.mm.plugin.appbrand.v0 lifeCycleListener;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public com.tencent.mm.plugin.appbrand.jsapi.l service;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int callbackId;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public int pkgType;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public String brandName;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public String appUserName;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public String appId;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public String jsonResult;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public int action;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public boolean sendPreemptedEvent;

    /* renamed from: t, reason: collision with root package name */
    public final Context f74649t;

    /* renamed from: u, reason: collision with root package name */
    public final IListener f74650u;

    public JsApiSetTingAudioState$SetTingAudioListenerTask(com.tencent.mm.plugin.appbrand.jsapi.f fVar, com.tencent.mm.plugin.appbrand.jsapi.l service, int i16) {
        Context context;
        kotlin.jvm.internal.o.g(service, "service");
        this.f74638f = "MicroMsg.Music.SetTingAudioListenerTask";
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f74650u = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.audio.JsApiSetTingAudioState$SetTingAudioListenerTask$musicPlayerListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask = this.f74651d;
                String str2 = jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f;
                ik ikVar = event.f51857g;
                com.tencent.mm.sdk.platformtools.m2.j(str2, "musicPlayerListener callback action : %d", Integer.valueOf(ikVar.f213155a));
                HashMap map = new HashMap();
                oh5.g gVar = n3.f74797a;
                int i17 = ikVar.f213155a;
                switch (i17) {
                    case 0:
                    case 1:
                        str = AssetExtension.SCENE_PLAY;
                        break;
                    case 2:
                        str = "stop";
                        break;
                    case 3:
                        str = "pause";
                        break;
                    case 4:
                        str = "error";
                        break;
                    case 5:
                    case 6:
                    default:
                        str = "";
                        break;
                    case 7:
                        str = "ended";
                        break;
                    case 8:
                        str = "seeked";
                        break;
                    case 9:
                        str = "canplay";
                        break;
                    case 10:
                        str = "preempted";
                        break;
                    case 11:
                        str = "waiting";
                        break;
                    case 12:
                        str = "seeking";
                        break;
                }
                if (i17 == 10) {
                    String str3 = ikVar.f213163i;
                    if (!kotlin.jvm.internal.o.b(str3, jsApiSetTingAudioState$SetTingAudioListenerTask.getAppId())) {
                        com.tencent.mm.sdk.platformtools.m2.j(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "send ON_PREEMPTED event, sender appId:" + str3 + ",  receive appId:" + jsApiSetTingAudioState$SetTingAudioListenerTask.getAppId(), null);
                        map.put("state", str);
                        jsApiSetTingAudioState$SetTingAudioListenerTask.R(new JSONObject(map).toString());
                        jsApiSetTingAudioState$SetTingAudioListenerTask.J(ikVar.f213155a);
                        jsApiSetTingAudioState$SetTingAudioListenerTask.c();
                        return true;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "appId is same, don't send ON_PREEMPTED event", null);
                } else {
                    iv0.r rVar = ikVar.f213156b;
                    if (rVar == null) {
                        com.tencent.mm.sdk.platformtools.m2.e(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "wrapper is null", null);
                    } else {
                        if (rVar.U) {
                            if (i17 == 2 && ikVar.f213162h) {
                                com.tencent.mm.sdk.platformtools.m2.e(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "isSwitchMusicIng, don't callback!", null);
                            } else if (i17 == 2 && ikVar.f213161g == 5) {
                                com.tencent.mm.sdk.platformtools.m2.j(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "ignore mini app stop event for loadTaskService.", null);
                            } else {
                                String str4 = com.tencent.mm.plugin.appbrand.media.music.f.f80824a.f80825a;
                                if (kotlin.jvm.internal.o.b(jsApiSetTingAudioState$SetTingAudioListenerTask.getAppId(), str4) && kotlin.jvm.internal.o.b(jsApiSetTingAudioState$SetTingAudioListenerTask.getAppId(), ikVar.f213163i) && ikVar.f213156b.f272607d == 11) {
                                    map.put("src", rVar.f272614n);
                                    map.put("state", str);
                                    map.put("errCode", Integer.valueOf(ikVar.f213164j));
                                    map.put("errMsg", TextUtils.isEmpty(ikVar.f213165k) ? "" : ikVar.f213165k);
                                    jsApiSetTingAudioState$SetTingAudioListenerTask.R(new JSONObject(map).toString());
                                    jsApiSetTingAudioState$SetTingAudioListenerTask.J(ikVar.f213155a);
                                    jsApiSetTingAudioState$SetTingAudioListenerTask.c();
                                    return true;
                                }
                                com.tencent.mm.sdk.platformtools.m2.j(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "not my event, appId:" + jsApiSetTingAudioState$SetTingAudioListenerTask.getAppId() + ", preAppId:" + str4 + ", eventAppId " + ikVar.f213163i + ", musicType:" + ikVar.f213156b.f272607d, null);
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "is not from TingPlayer, don't callback!", null);
                        }
                    }
                }
                return false;
            }
        };
        this.service = service;
        this.callbackId = i16;
        AppBrandRuntime runtime = service instanceof com.tencent.mm.plugin.appbrand.y ? ((com.tencent.mm.plugin.appbrand.y) service).getRuntime() : null;
        this.f74649t = (runtime == null || (context = runtime.f70463d) == null) ? service.getContext() : context;
    }

    /* renamed from: A, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: B, reason: from getter */
    public final String getAppUserName() {
        return this.appUserName;
    }

    /* renamed from: C, reason: from getter */
    public final String getBrandName() {
        return this.brandName;
    }

    /* renamed from: D, reason: from getter */
    public final int getCallbackId() {
        return this.callbackId;
    }

    /* renamed from: E, reason: from getter */
    public final String getJsonResult() {
        return this.jsonResult;
    }

    /* renamed from: F, reason: from getter */
    public final com.tencent.mm.plugin.appbrand.v0 getLifeCycleListener() {
        return this.lifeCycleListener;
    }

    /* renamed from: G, reason: from getter */
    public final int getPkgType() {
        return this.pkgType;
    }

    /* renamed from: H, reason: from getter */
    public final boolean getSendPreemptedEvent() {
        return this.sendPreemptedEvent;
    }

    /* renamed from: I, reason: from getter */
    public final com.tencent.mm.plugin.appbrand.jsapi.l getService() {
        return this.service;
    }

    public final void J(int i16) {
        this.action = i16;
    }

    public final void K(String str) {
        this.appId = str;
    }

    public final void L(String str) {
        this.appUserName = str;
    }

    public final void N(String str) {
        this.brandName = str;
    }

    public final void O(int i16) {
        this.callbackId = i16;
    }

    public final void R(String str) {
        this.jsonResult = str;
    }

    public final void T(com.tencent.mm.plugin.appbrand.v0 v0Var) {
        this.lifeCycleListener = v0Var;
    }

    public final void U(int i16) {
        this.pkgType = i16;
    }

    public final void V(boolean z16) {
        this.sendPreemptedEvent = z16;
    }

    public final void W(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.service = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.appId = parcel.readString();
        this.jsonResult = parcel.readString();
        this.action = parcel.readInt();
        this.pkgType = parcel.readInt();
        this.brandName = parcel.readString();
        this.appUserName = parcel.readString();
        this.sendPreemptedEvent = parcel.readInt() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.service;
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f74638f, "service is null, don't callback", null);
            return;
        }
        int i16 = this.action;
        boolean z16 = true;
        if (i16 == 0 || i16 == 1) {
            ((vt.k0) ((wt.i0) bv4.n0.c(wt.i0.class))).getClass();
            if (!ji1.q.b()) {
                com.tencent.mm.plugin.appbrand.floatball.t.a(this.f74649t, 6, null);
            }
            com.tencent.mm.plugin.appbrand.x0.a(this.appId, this.lifeCycleListener);
            com.tencent.mm.plugin.appbrand.media.music.d.f80821c.f80823b = this.appId;
        } else if (i16 == 2 || i16 == 3 || i16 == 4 || i16 == 7) {
            com.tencent.mm.plugin.appbrand.x0.e(this.appId, this.lifeCycleListener);
        } else {
            if (i16 == 13) {
                synchronized (o1.f74798i) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateTingAudio", "onTingAudioPrev", null);
                    o1 o1Var = o1.f74799m;
                    o1Var.p(lVar);
                    o1Var.m();
                }
                return;
            }
            if (i16 == 14) {
                synchronized (m1.f74791i) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateTingAudio", "onTingAudioNext", null);
                    m1 m1Var = m1.f74792m;
                    m1Var.p(lVar);
                    m1Var.m();
                }
                return;
            }
        }
        int i17 = this.action;
        if (1 == i17) {
            com.tencent.mm.plugin.appbrand.media.music.d.f80821c.b(i17);
        } else {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f74638f, "runInClientProcess callback action:%d, retJson:%s", Integer.valueOf(this.action), this.jsonResult);
        p1 p1Var = new p1();
        p1Var.p(this.service);
        p1Var.r(this.jsonResult);
        p1Var.m();
        if (z16) {
            return;
        }
        com.tencent.mm.plugin.appbrand.media.music.d.f80821c.b(this.action);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        String str = this.f74638f;
        com.tencent.mm.sdk.platformtools.m2.j(str, "runInMainProcess", null);
        if (this.sendPreemptedEvent) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "send Preempted Event", null);
            this.sendPreemptedEvent = false;
            MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
            ik ikVar = musicPlayerEvent.f51857g;
            ikVar.f213155a = 10;
            ikVar.f213159e = "preempted";
            ikVar.f213163i = this.appId;
            ikVar.f213160f = true;
            musicPlayerEvent.e();
        }
        com.tencent.mm.plugin.appbrand.media.music.h hVar = com.tencent.mm.plugin.appbrand.media.music.f.f80824a;
        String str2 = hVar.f80825a;
        if (!x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "remove listener preAppid is %s, appid is %s", str2, this.appId);
            hVar.d(str2);
        }
        hVar.a(this.f74650u, this.appId);
        String str3 = this.appId;
        int i16 = this.pkgType;
        String str4 = this.brandName;
        String str5 = this.appUserName;
        hVar.f80825a = str3;
        hVar.f80830f = i16;
        hVar.f80831g = str4;
        hVar.f80832h = str5;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.appId);
        dest.writeString(this.jsonResult);
        dest.writeInt(this.action);
        dest.writeInt(this.pkgType);
        dest.writeString(this.brandName);
        dest.writeString(this.appUserName);
        dest.writeInt(this.sendPreemptedEvent ? 1 : 0);
    }

    /* renamed from: z, reason: from getter */
    public final int getAction() {
        return this.action;
    }

    public JsApiSetTingAudioState$SetTingAudioListenerTask(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        this.f74638f = "MicroMsg.Music.SetTingAudioListenerTask";
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f74650u = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.audio.JsApiSetTingAudioState$SetTingAudioListenerTask$musicPlayerListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str;
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask = this.f74651d;
                String str2 = jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f;
                ik ikVar = event.f51857g;
                com.tencent.mm.sdk.platformtools.m2.j(str2, "musicPlayerListener callback action : %d", Integer.valueOf(ikVar.f213155a));
                HashMap map = new HashMap();
                oh5.g gVar = n3.f74797a;
                int i17 = ikVar.f213155a;
                switch (i17) {
                    case 0:
                    case 1:
                        str = AssetExtension.SCENE_PLAY;
                        break;
                    case 2:
                        str = "stop";
                        break;
                    case 3:
                        str = "pause";
                        break;
                    case 4:
                        str = "error";
                        break;
                    case 5:
                    case 6:
                    default:
                        str = "";
                        break;
                    case 7:
                        str = "ended";
                        break;
                    case 8:
                        str = "seeked";
                        break;
                    case 9:
                        str = "canplay";
                        break;
                    case 10:
                        str = "preempted";
                        break;
                    case 11:
                        str = "waiting";
                        break;
                    case 12:
                        str = "seeking";
                        break;
                }
                if (i17 == 10) {
                    String str3 = ikVar.f213163i;
                    if (!kotlin.jvm.internal.o.b(str3, jsApiSetTingAudioState$SetTingAudioListenerTask.getAppId())) {
                        com.tencent.mm.sdk.platformtools.m2.j(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "send ON_PREEMPTED event, sender appId:" + str3 + ",  receive appId:" + jsApiSetTingAudioState$SetTingAudioListenerTask.getAppId(), null);
                        map.put("state", str);
                        jsApiSetTingAudioState$SetTingAudioListenerTask.R(new JSONObject(map).toString());
                        jsApiSetTingAudioState$SetTingAudioListenerTask.J(ikVar.f213155a);
                        jsApiSetTingAudioState$SetTingAudioListenerTask.c();
                        return true;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "appId is same, don't send ON_PREEMPTED event", null);
                } else {
                    iv0.r rVar = ikVar.f213156b;
                    if (rVar == null) {
                        com.tencent.mm.sdk.platformtools.m2.e(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "wrapper is null", null);
                    } else {
                        if (rVar.U) {
                            if (i17 == 2 && ikVar.f213162h) {
                                com.tencent.mm.sdk.platformtools.m2.e(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "isSwitchMusicIng, don't callback!", null);
                            } else if (i17 == 2 && ikVar.f213161g == 5) {
                                com.tencent.mm.sdk.platformtools.m2.j(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "ignore mini app stop event for loadTaskService.", null);
                            } else {
                                String str4 = com.tencent.mm.plugin.appbrand.media.music.f.f80824a.f80825a;
                                if (kotlin.jvm.internal.o.b(jsApiSetTingAudioState$SetTingAudioListenerTask.getAppId(), str4) && kotlin.jvm.internal.o.b(jsApiSetTingAudioState$SetTingAudioListenerTask.getAppId(), ikVar.f213163i) && ikVar.f213156b.f272607d == 11) {
                                    map.put("src", rVar.f272614n);
                                    map.put("state", str);
                                    map.put("errCode", Integer.valueOf(ikVar.f213164j));
                                    map.put("errMsg", TextUtils.isEmpty(ikVar.f213165k) ? "" : ikVar.f213165k);
                                    jsApiSetTingAudioState$SetTingAudioListenerTask.R(new JSONObject(map).toString());
                                    jsApiSetTingAudioState$SetTingAudioListenerTask.J(ikVar.f213155a);
                                    jsApiSetTingAudioState$SetTingAudioListenerTask.c();
                                    return true;
                                }
                                com.tencent.mm.sdk.platformtools.m2.j(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "not my event, appId:" + jsApiSetTingAudioState$SetTingAudioListenerTask.getAppId() + ", preAppId:" + str4 + ", eventAppId " + ikVar.f213163i + ", musicType:" + ikVar.f213156b.f272607d, null);
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e(jsApiSetTingAudioState$SetTingAudioListenerTask.f74638f, "is not from TingPlayer, don't callback!", null);
                        }
                    }
                }
                return false;
            }
        };
        q(parcel);
    }
}
