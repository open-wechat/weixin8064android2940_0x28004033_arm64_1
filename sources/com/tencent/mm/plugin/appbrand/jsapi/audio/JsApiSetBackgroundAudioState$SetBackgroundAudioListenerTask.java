package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ik;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask> CREATOR = new a();

    /* renamed from: f */
    public com.tencent.mm.plugin.appbrand.v0 f74601f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f74602g;

    /* renamed from: h */
    public int f74603h;

    /* renamed from: i */
    public int f74604i;

    /* renamed from: m */
    public String f74605m;

    /* renamed from: n */
    public String f74606n;

    /* renamed from: o */
    public String f74607o;

    /* renamed from: p */
    public String f74608p;

    /* renamed from: q */
    public int f74609q;

    /* renamed from: r */
    public boolean f74610r = false;

    /* renamed from: s */
    public int f74611s = 0;

    /* renamed from: t */
    public boolean f74612t = false;

    public final class MainProcessMusicPlayerEventListener extends IListener<MusicPlayerEvent> {
        public MainProcessMusicPlayerEventListener() {
            super(com.tencent.mm.app.b0.f50648d);
        }

        @Override // com.tencent.mm.sdk.event.IListener
        /* renamed from: d */
        public boolean callback(MusicPlayerEvent musicPlayerEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.SetBackgroundAudioListenerTask", "musicPlayerListener callback action : %d", Integer.valueOf(musicPlayerEvent.f51857g.f213155a));
            HashMap map = new HashMap();
            ik ikVar = musicPlayerEvent.f51857g;
            String str = ikVar.f213159e;
            int i16 = ikVar.f213155a;
            JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask = JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.this;
            if (i16 == 10) {
                String str2 = ikVar.f213163i;
                if (str2.equals(jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74607o)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.SetBackgroundAudioListenerTask", "appId is same, don't send ON_PREEMPTED event", null);
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.SetBackgroundAudioListenerTask", "send ON_PREEMPTED event, sender appId:%s,  receive appId:%s", str2, jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74607o);
                map.put("state", str);
                jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74608p = new JSONObject(map).toString();
                jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74609q = ikVar.f213155a;
                jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.c();
                return true;
            }
            iv0.r rVar = ikVar.f213156b;
            if (rVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.SetBackgroundAudioListenerTask", "wrapper is null", null);
                return false;
            }
            if (!ikVar.f213160f) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.SetBackgroundAudioListenerTask", "is not from QQMusicPlayer, don't callback!", null);
                return false;
            }
            if (i16 == 2 && ikVar.f213162h) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.SetBackgroundAudioListenerTask", "isSwitchMusicIng, don't callback!", null);
                return false;
            }
            String str3 = com.tencent.mm.plugin.appbrand.media.music.f.f80824a.f80825a;
            if (!jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74607o.equals(str3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.SetBackgroundAudioListenerTask", "appId is not equals preAppId, don't send any event, appId:%s, preAppId:%s", jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74607o, str3);
                return false;
            }
            map.put("src", rVar.f272614n);
            map.put("state", str);
            map.put("errCode", Integer.valueOf(ikVar.f213164j));
            map.put("errMsg", !TextUtils.isEmpty(ikVar.f213165k) ? ikVar.f213165k : "");
            jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74608p = new JSONObject(map).toString();
            jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74609q = ikVar.f213155a;
            jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.c();
            return true;
        }
    }

    public class a implements Parcelable.Creator<JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask createFromParcel(Parcel parcel) {
            return new JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask[] newArray(int i16) {
            return new JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask[i16];
        }
    }

    public JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask(com.tencent.mm.plugin.appbrand.jsapi.f fVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f74602g = lVar;
        this.f74603h = i16;
    }

    public void A(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74607o = parcel.readString();
        this.f74608p = parcel.readString();
        this.f74609q = parcel.readInt();
        this.f74604i = parcel.readInt();
        this.f74605m = parcel.readString();
        this.f74606n = parcel.readString();
        this.f74610r = parcel.readInt() == 1;
        this.f74611s = parcel.readInt();
        this.f74612t = parcel.readByte() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        if (this.f74602g == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.SetBackgroundAudioListenerTask", "service is null, don't callback", null);
            return;
        }
        A(this.f74609q);
        int i16 = this.f74609q;
        boolean z16 = true;
        if (i16 == 0 || i16 == 1) {
            com.tencent.mm.plugin.appbrand.x0.a(this.f74607o, this.f74601f);
            com.tencent.mm.plugin.appbrand.media.music.d.f80821c.f80823b = this.f74607o;
        } else if (i16 == 2 || i16 == 3 || i16 == 4 || i16 == 7) {
            com.tencent.mm.plugin.appbrand.x0.e(this.f74607o, this.f74601f);
        } else {
            if (i16 == 13) {
                com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74602g;
                m0 m0Var = m0.f74790i;
                synchronized (m0.class) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "onBackgroundAudioPrev", null);
                    m0 m0Var2 = m0.f74790i;
                    m0Var2.p(lVar);
                    m0Var2.m();
                }
                return;
            }
            if (i16 == 14) {
                com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = this.f74602g;
                l0 l0Var = l0.f74785i;
                synchronized (l0.class) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "onBackgroundAudioNext", null);
                    l0 l0Var2 = l0.f74785i;
                    l0Var2.p(lVar2);
                    l0Var2.m();
                }
                return;
            }
        }
        int i17 = this.f74609q;
        if (1 == i17) {
            com.tencent.mm.plugin.appbrand.media.music.d.f80821c.b(i17);
        } else {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.SetBackgroundAudioListenerTask", "runInClientProcess callback action:%d, retJson:%s", Integer.valueOf(this.f74609q), this.f74608p);
        n0 n0Var = new n0();
        n0Var.p(this.f74602g);
        n0Var.r(this.f74608p);
        n0Var.m();
        if (z16) {
            return;
        }
        com.tencent.mm.plugin.appbrand.media.music.d.f80821c.b(this.f74609q);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.SetBackgroundAudioListenerTask", "runInMainProcess", null);
        if (this.f74612t) {
            com.tencent.mm.plugin.appbrand.media.music.h hVar = com.tencent.mm.plugin.appbrand.media.music.f.f80824a;
            String str = this.f74607o;
            int i16 = this.f74611s;
            HashMap map = hVar.f80833i;
            IListener iListener = (IListener) map.get(str);
            if (iListener == null || i16 != iListener.hashCode()) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMusicPlayerManager", "remove listener for appid: %s, hash: %d", str, Integer.valueOf(i16));
            map.remove(str);
            iListener.dead();
            return;
        }
        if (this.f74610r) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.SetBackgroundAudioListenerTask", "send Preempted Event", null);
            this.f74610r = false;
            MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
            ik ikVar = musicPlayerEvent.f51857g;
            ikVar.f213155a = 10;
            ikVar.f213159e = "preempted";
            ikVar.f213163i = this.f74607o;
            ikVar.f213160f = true;
            musicPlayerEvent.e();
        }
        com.tencent.mm.plugin.appbrand.media.music.h hVar2 = com.tencent.mm.plugin.appbrand.media.music.f.f80824a;
        String str2 = hVar2.f80825a;
        if (!x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.SetBackgroundAudioListenerTask", "remove listener preAppid is %s, appid is %s", str2, this.f74607o);
            hVar2.d(str2);
        }
        MainProcessMusicPlayerEventListener mainProcessMusicPlayerEventListener = new MainProcessMusicPlayerEventListener();
        this.f74611s = mainProcessMusicPlayerEventListener.hashCode();
        hVar2.a(mainProcessMusicPlayerEventListener, this.f74607o);
        String str3 = this.f74607o;
        int i17 = this.f74604i;
        String str4 = this.f74605m;
        String str5 = this.f74606n;
        hVar2.f80825a = str3;
        hVar2.f80830f = i17;
        hVar2.f80831g = str4;
        hVar2.f80832h = str5;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74607o);
        parcel.writeString(this.f74608p);
        parcel.writeInt(this.f74609q);
        parcel.writeInt(this.f74604i);
        parcel.writeString(this.f74605m);
        parcel.writeString(this.f74606n);
        parcel.writeInt(this.f74610r ? 1 : 0);
        parcel.writeInt(this.f74611s);
        parcel.writeByte(this.f74612t ? (byte) 1 : (byte) 0);
    }

    public JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask(Parcel parcel) {
        q(parcel);
    }
}
