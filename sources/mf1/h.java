package mf1;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x8;
import ef1.q;
import ef1.s;
import ef1.w;
import java.util.ArrayList;
import java.util.Stack;
import jt.u0;
import rd5.t0;
import vn.v1;

/* loaded from: classes13.dex */
public abstract class h implements u0 {

    /* renamed from: c */
    public boolean f304744c;

    /* renamed from: d */
    public int f304745d;

    /* renamed from: e */
    public boolean f304746e;

    /* renamed from: f */
    public boolean f304747f;

    /* renamed from: i */
    public di5.l f304750i;

    /* renamed from: a */
    public int f304742a = -1;

    /* renamed from: b */
    public final ArrayList f304743b = new ArrayList();

    /* renamed from: g */
    public final oh5.g f304748g = oh5.h.a(a.f304729d);

    /* renamed from: h */
    public final Stack f304749h = new Stack();

    /* renamed from: j */
    public final oh5.g f304751j = oh5.h.a(b.f304730d);

    public static /* synthetic */ void x(h hVar, int i16, di5.a aVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setMode");
        }
        if ((i17 & 2) != 0) {
            aVar = null;
        }
        hVar.w(i16, aVar);
    }

    public final int A(int i16) {
        m2.o("MicroMsg.BaseAudioManager", "start current audio playing device %s", Integer.valueOf(i16));
        if (i16 == 1) {
            this.f304746e = true;
            c().setSpeakerphoneOn(true);
        } else if (i16 == 2) {
            this.f304746e = false;
            c().setSpeakerphoneOn(false);
        } else if (i16 == 3) {
            if (this.f304749h.contains(4)) {
                b(4);
            }
            pf1.d.f326875b = true;
            this.f304746e = false;
            c().setSpeakerphoneOn(false);
        } else if (i16 == 4) {
            if (this.f304744c) {
                return 1;
            }
            ((t0) t0.f344539d).A("delayConnectBluetooth");
            int iC = pf1.c.c(c());
            this.f304744c = iC == 1;
            this.f304746e = false;
            c().setSpeakerphoneOn(false);
            pf1.c.f326870b = iC == 1;
            return iC;
        }
        return -1;
    }

    @Override // jt.u0
    public void a(boolean z16) {
        Integer num;
        Integer num2;
        m2.o("MicroMsg.BaseAudioManager", "request speaker on value %s", Boolean.valueOf(z16));
        boolean z17 = false;
        Stack mDeviceQueue = this.f304749h;
        if (!z16) {
            kotlin.jvm.internal.o.g(mDeviceQueue, "mDeviceQueue");
            m2.j("MicroMsg.SpeakerUtil", "release the speaker resource", null);
            mDeviceQueue.removeElement(1);
            o(false, 1);
            return;
        }
        kotlin.jvm.internal.o.g(mDeviceQueue, "mDeviceQueue");
        m2.j("MicroMsg.SpeakerUtil", " request the speaker resource", null);
        if ((mDeviceQueue.size() == 1 && (num2 = (Integer) mDeviceQueue.lastElement()) != null && num2.intValue() == 1) || mDeviceQueue.isEmpty() || (num = (Integer) mDeviceQueue.lastElement()) == null || num.intValue() != 1) {
            if (mDeviceQueue.contains(1)) {
                mDeviceQueue.removeElement(1);
            }
            mDeviceQueue.push(1);
            z17 = true;
        }
        m2.j("MicroMsg.BaseAudioManager", "isSpeakerphoneOn is " + m() + " and ret is " + z17, null);
        o(true, 1);
    }

    public final void b(int i16) {
        m2.o("MicroMsg.BaseAudioManager", "close prev audio playing device %s", Integer.valueOf(i16));
        if (i16 == 1) {
            this.f304746e = false;
            c().setSpeakerphoneOn(false);
            return;
        }
        if (i16 == 3) {
            pf1.d.f326875b = false;
            return;
        }
        if (i16 != 4) {
            return;
        }
        this.f304744c = false;
        pf1.c.f326870b = false;
        AudioManager audioManager = c();
        kotlin.jvm.internal.o.g(audioManager, "audioManager");
        nf1.e eVar = nf1.f.f310832h;
        m2.o("MicroMsg.BluetoothUtil", "dkbt begin stopBluetooth %s", eVar.f());
        audioManager.setBluetoothScoOn(false);
        pf1.c.f326870b = false;
        if (!p5.fa()) {
            vn.o oVar = v1.f384945m;
            m2.j("MicroMsg.BluetoothUtil", "stop SrvDeviceInfo mCommonInfo getStartBluetoothSco:%s,getStopBluetoothInBU:%s ", Integer.valueOf(oVar.f384857c), Integer.valueOf(oVar.f384856b));
            if (oVar.f384856b == 1 || oVar.f384857c == -1) {
                boolean z16 = x8.f182599a;
                m2.j("MicroMsg.BluetoothUtil", "BluetoothUtil stopBluetoothSco stack: %s", new c4());
                ie0.a.c(audioManager, "com/tencent/mm/plugin/audio/util/BluetoothUtil", "doStopBluetooth", "(Landroid/media/AudioManager;)Z", "android/media/AudioManager_EXEC_", "stopBluetoothSco", "()V");
                audioManager.stopBluetoothSco();
                ie0.a.f(audioManager, "com/tencent/mm/plugin/audio/util/BluetoothUtil", "doStopBluetooth", "(Landroid/media/AudioManager;)Z", "android/media/AudioManager_EXEC_", "stopBluetoothSco", "()V");
            }
        }
        m2.j("MicroMsg.BluetoothUtil", "dkbt end stopBluetooth %s", eVar.f());
        ((t0) t0.f344539d).A("delayConnectBluetooth");
    }

    public final AudioManager c() {
        return (AudioManager) ((oh5.n) this.f304748g).getValue();
    }

    public final boolean d() {
        return ((Boolean) ((oh5.n) this.f304751j).getValue()).booleanValue();
    }

    public final int e() {
        AudioManager audioManagerC = c();
        oh5.g gVar = cf1.g.f23324a;
        kotlin.jvm.internal.o.g(audioManagerC, "<this>");
        if (!((Boolean) ((oh5.n) cf1.g.f23325b).getValue()).booleanValue()) {
            if (Build.VERSION.SDK_INT < 31) {
                return audioManagerC.getMode();
            }
            AudioDeviceInfo audioDeviceInfo = cf1.d.f23315a;
            return cf1.d.f23316b;
        }
        s sVar = ef1.e.f220820e.a().f220824c;
        Integer num = sVar.f220845a;
        if (num == null) {
            int mode = sVar.f220846b.getMode();
            sVar.f220845a = Integer.valueOf(mode);
            return mode;
        }
        num.intValue();
        ((t0) t0.f344539d).h(new q(sVar), "AudioMiscCache");
        return num.intValue();
    }

    public int f(int i16) {
        if (!d()) {
            return c().getStreamMaxVolume(i16);
        }
        ef1.e eVarA = ef1.e.f220820e.a();
        if (eVarA.f220825d) {
            w wVar = eVarA.f220823b;
            return wVar.a(i16, wVar.f220855d);
        }
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return ((AudioManager) systemService).getStreamMaxVolume(i16);
    }

    public int g(int i16) {
        if (!d()) {
            return c().getStreamVolume(i16);
        }
        ef1.e eVarA = ef1.e.f220820e.a();
        if (eVarA.f220825d) {
            w wVar = eVarA.f220823b;
            return wVar.a(i16, wVar.f220856e);
        }
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return ((AudioManager) systemService).getStreamVolume(i16);
    }

    public void h() {
        pf1.c.f326873e = true;
        nf1.e eVar = nf1.f.f310832h;
        pf1.c.f326870b = eVar.i();
        pf1.d.f326875b = eVar.j();
    }

    public boolean i() {
        boolean zIsBluetoothA2dpOn;
        boolean zJ = j();
        if (d()) {
            ef1.o oVar = ef1.e.f220820e.a().f220822a;
            Boolean bool = oVar.f220838d;
            if (bool != null) {
                bool.booleanValue();
                ((t0) t0.f344539d).h(new ef1.g(oVar), oVar.f220835a);
                zIsBluetoothA2dpOn = bool.booleanValue();
            } else {
                AudioManager audioManager = oVar.f220841g;
                kotlin.jvm.internal.o.g(audioManager, "audioManager");
                boolean zIsBluetoothA2dpOn2 = audioManager.isBluetoothA2dpOn();
                oVar.f220838d = Boolean.valueOf(zIsBluetoothA2dpOn2);
                zIsBluetoothA2dpOn = zIsBluetoothA2dpOn2;
            }
        } else {
            AudioManager audioManager2 = c();
            kotlin.jvm.internal.o.g(audioManager2, "audioManager");
            zIsBluetoothA2dpOn = audioManager2.isBluetoothA2dpOn();
        }
        ((t0) t0.f344539d).g(new c(zJ, zIsBluetoothA2dpOn));
        return zJ || zIsBluetoothA2dpOn;
    }

    public boolean j() {
        return cf1.g.a(c());
    }

    public boolean k() {
        boolean zD = d();
        pf1.d dVar = pf1.d.f326874a;
        if (!zD) {
            return dVar.a(c());
        }
        ef1.o oVar = ef1.e.f220820e.a().f220822a;
        Boolean bool = oVar.f220840f;
        if (bool == null) {
            boolean zA = dVar.a(oVar.f220841g);
            oVar.f220840f = Boolean.valueOf(zA);
            return zA;
        }
        bool.booleanValue();
        ((t0) t0.f344539d).h(new ef1.i(oVar), oVar.f220835a);
        return bool.booleanValue();
    }

    public final boolean l(int i16) {
        if (i16 == 3) {
            return pf1.d.f326875b;
        }
        if (i16 != 4) {
            return true;
        }
        return pf1.c.f326870b;
    }

    public boolean m() {
        return cf1.g.b(c());
    }

    public void n(int i16) {
        StringBuilder sb6 = new StringBuilder("onAudioDeviceStateChanged mstatus is ");
        sb6.append(i16);
        sb6.append(" and  mCurrentAudioDeviceState = status ");
        sb6.append(-1 == i16);
        m2.j("MicroMsg.BaseAudioManager", sb6.toString(), null);
        if (-1 == i16) {
        }
        if (!this.f304743b.isEmpty() || (i16 == 9 && i16 == 8)) {
            switch (i16) {
                case 0:
                case 5:
                    ((t0) t0.f344539d).k(new d(this), 1000L, "delayConnectBluetooth");
                    break;
                case 1:
                case 6:
                case 7:
                    r(false);
                    break;
                case 2:
                    v(true);
                    r(true);
                    break;
                case 3:
                    ((t0) t0.f344539d).A("delayConnectBluetooth");
                    r(false);
                    break;
                case 8:
                    t(true);
                    break;
                case 9:
                    t(false);
                    break;
            }
        }
    }

    public final int o(boolean z16, int i16) {
        m2.o("MicroMsg.BaseAudioManager", "current refresh audio playing isPlugged %s, and device is  %s", Boolean.valueOf(z16), Integer.valueOf(i16));
        Stack stack = this.f304749h;
        if (!stack.isEmpty() && stack.size() > 1) {
            Integer num = (Integer) stack.get(stack.size() - 1);
            Integer num2 = (Integer) stack.lastElement();
            if (z16) {
                if (num == null || num.intValue() != i16) {
                    kotlin.jvm.internal.o.d(num);
                    b(num.intValue());
                }
                return A(i16);
            }
            b(i16);
            if (num2 == null || i16 != num2.intValue()) {
                kotlin.jvm.internal.o.d(num2);
                return A(num2.intValue());
            }
        } else {
            if (z16) {
                return A(i16);
            }
            b(i16);
            if (i16 == 1 && ((!pf1.c.f326869a.b() || !pf1.c.f326870b) && !k())) {
                s(true);
            }
        }
        return -1;
    }

    public final void p(String type) {
        kotlin.jvm.internal.o.g(type, "type");
        m2.o("MicroMsg.BaseAudioManager", "releaseAudioPlayingOrRecordingResource type ".concat(type), new Object[0]);
        pf1.c.f326873e = false;
        r(false);
        this.f304749h.clear();
        this.f304743b.remove(type);
    }

    public final int q(String type, Integer num) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f304747f = this.f304746e;
        m2.o("MicroMsg.BaseAudioManager", "requestAudioPlayingOrRecordingResource type " + type + " adn target device " + num, new Object[0]);
        h();
        ArrayList arrayList = this.f304743b;
        if (arrayList.contains(type)) {
            arrayList.remove(type);
        }
        arrayList.add(type);
        if (num != null && num.intValue() == 4) {
            return r(true);
        }
        if (num != null && num.intValue() == 3) {
            t(true);
        } else if (num != null && num.intValue() == 2) {
            s(true);
        } else if (num != null && num.intValue() == 1) {
            a(true);
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int r(boolean r10) {
        /*
            r9 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.BaseAudioManager"
            java.lang.String r2 = "request bluetooth on value %s"
            com.tencent.mm.sdk.platformtools.m2.o(r1, r2, r0)
            java.lang.String r0 = "MicroMsg.BluetoothUtil"
            r2 = 0
            java.lang.String r3 = "mDeviceQueue"
            java.util.Stack r4 = r9.f304749h
            r5 = 4
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r7 = 0
            r8 = -1
            if (r10 == 0) goto L6d
            kotlin.jvm.internal.o.g(r4, r3)
            java.lang.String r10 = "request the bluetooth resource"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r10, r2)
            boolean r10 = r4.isEmpty()
            r3 = 1
            if (r10 != 0) goto L3f
            java.lang.Object r10 = r4.lastElement()
            java.lang.Integer r10 = (java.lang.Integer) r10
            if (r10 != 0) goto L39
            goto L3f
        L39:
            int r10 = r10.intValue()
            if (r10 == r5) goto L53
        L3f:
            pf1.c r10 = pf1.c.f326869a
            boolean r10 = r10.b()
            if (r10 == 0) goto L55
            boolean r10 = r4.contains(r6)
            if (r10 == 0) goto L50
            r4.removeElement(r6)
        L50:
            r4.push(r6)
        L53:
            r10 = r3
            goto L5b
        L55:
            java.lang.String r10 = "current bluetooth can not use "
            com.tencent.mm.sdk.platformtools.m2.j(r0, r10, r2)
            r10 = r7
        L5b:
            if (r10 == 0) goto L69
            int r10 = r9.o(r3, r5)
            if (r10 == r8) goto L64
            r7 = r3
        L64:
            r9.v(r7)
            r8 = r10
            goto L7e
        L69:
            r9.v(r7)
            goto L7e
        L6d:
            r9.v(r7)
            kotlin.jvm.internal.o.g(r4, r3)
            java.lang.String r10 = " release the bluetooth resource"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r10, r2)
            r4.removeElement(r6)
            r9.o(r7, r5)
        L7e:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r0 = "request bluetooth failed %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: mf1.h.r(boolean):int");
    }

    public void s(boolean z16) {
        Integer num;
        boolean z17 = false;
        Stack mDeviceQueue = this.f304749h;
        if (!z16) {
            kotlin.jvm.internal.o.g(mDeviceQueue, "mDeviceQueue");
            m2.j("MicroMsg.EarPieceUtil", " release the earpiece resource", null);
            mDeviceQueue.removeElement(2);
            o(false, 2);
            return;
        }
        kotlin.jvm.internal.o.g(mDeviceQueue, "mDeviceQueue");
        m2.j("MicroMsg.EarPieceUtil", " request the earpiece resource", null);
        if (mDeviceQueue.isEmpty() || (num = (Integer) mDeviceQueue.lastElement()) == null || num.intValue() != 2) {
            if (mDeviceQueue.contains(2)) {
                mDeviceQueue.removeElement(2);
            }
            mDeviceQueue.push(2);
            z17 = true;
        }
        if (z17) {
            b(1);
            o(true, 2);
        }
    }

    public final void t(boolean z16) {
        Integer num;
        boolean z17 = false;
        Stack mDeviceQueue = this.f304749h;
        if (!z16) {
            kotlin.jvm.internal.o.g(mDeviceQueue, "mDeviceQueue");
            m2.j("MicroMsg.HeadSetPlugUtil", " release the headset resource", null);
            mDeviceQueue.removeElement(3);
            o(false, 3);
            return;
        }
        kotlin.jvm.internal.o.g(mDeviceQueue, "mDeviceQueue");
        m2.j("MicroMsg.HeadSetPlugUtil", " request the headset resource", null);
        if (mDeviceQueue.isEmpty() || (num = (Integer) mDeviceQueue.lastElement()) == null || num.intValue() != 3) {
            if (mDeviceQueue.contains(3)) {
                mDeviceQueue.removeElement(3);
            }
            mDeviceQueue.push(3);
            z17 = true;
        }
        if (z17) {
            o(true, 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x002a, code lost:
    
        if (yc4.v.fa().f166578e != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void u() {
        /*
            r3 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.q()
            java.lang.String r1 = "MicroMsg.BaseAudioManager"
            r2 = 0
            if (r0 == 0) goto L32
            java.lang.Class<s95.m> r0 = s95.m.class
            bv4.m r0 = bv4.n0.c(r0)
            s95.m r0 = (s95.m) r0
            boolean r0 = r0.a1()
            if (r0 != 0) goto L2c
            java.lang.Class<lb0.m> r0 = lb0.m.class
            bv4.m r0 = bv4.n0.c(r0)
            lb0.m r0 = (lb0.m) r0
            kb0.p r0 = (kb0.p) r0
            r0.getClass()
            com.tencent.mm.plugin.voip.model.i2 r0 = yc4.v.fa()
            boolean r0 = r0.f166578e
            if (r0 == 0) goto L32
        L2c:
            java.lang.String r0 = "current talking in voip "
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r2)
            return
        L32:
            java.lang.String r0 = "reset speaker to normal"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            r0 = 0
            r1 = 2
            x(r3, r0, r2, r1, r2)
            r0 = 30
            boolean r0 = eo.h.b(r0)
            if (r0 == 0) goto L4e
            android.media.AudioManager r0 = r3.c()     // Catch: java.lang.Exception -> L4e
            boolean r1 = r3.f304747f     // Catch: java.lang.Exception -> L4e
            r0.setSpeakerphoneOn(r1)     // Catch: java.lang.Exception -> L4e
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mf1.h.u():void");
    }

    public final void v(boolean z16) {
        di5.l lVar = this.f304750i;
        if (lVar != null) {
        }
    }

    public final void w(int i16, di5.a aVar) {
        if (eo.h.b(30)) {
            ((t0) t0.f344539d).h(new f(this, i16, aVar), "reset speaker");
        } else {
            int i17 = this.f304742a;
            if (i17 == -1 || i17 != i16) {
                ((t0) t0.f344539d).h(new g(this, i16, aVar), "reset speaker");
            }
        }
        this.f304742a = i16;
    }

    public void y(int i16, int i17, int i18) {
        m2.j("MicroMsg.BaseAudioManager", "setStreamVolume streamType:%s,index:%s,flags:%s ", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        sn.a.c(c(), i16, i17, i18);
    }

    public abstract boolean z(boolean z16);
}
