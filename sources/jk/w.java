package jk;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jt.r0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ph5.b0;
import ph5.c0;
import ph5.h0;
import rd5.t0;

/* loaded from: classes13.dex */
public final class w extends a {

    /* renamed from: i */
    public static final List f280482i = c0.i(26, 7);

    /* renamed from: j */
    public static final List f280483j = c0.i(3, 22, 11, 4);

    /* renamed from: k */
    public static final List f280484k = b0.c(2);

    /* renamed from: l */
    public static final List f280485l = b0.c(1);

    /* renamed from: c */
    public o f280486c;

    /* renamed from: d */
    public AudioDeviceInfo f280487d;

    /* renamed from: g */
    public q2 f280490g;

    /* renamed from: e */
    public int f280488e = -1;

    /* renamed from: f */
    public Boolean f280489f = Boolean.FALSE;

    /* renamed from: h */
    public final x0 f280491h = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    public w() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        r rVar = new r(this);
        u uVar = new u(this);
        audioManager.registerAudioDeviceCallback(rVar, null);
        audioManager.addOnCommunicationDeviceChangedListener(new q(this), uVar);
        l(new AudioDeviceInfo[0]);
    }

    @Override // jk.p
    public boolean a() {
        Object next;
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        List<AudioDeviceInfo> availableCommunicationDevices = ((AudioManager) systemService).getAvailableCommunicationDevices();
        kotlin.jvm.internal.o.f(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
        Iterator<T> it = availableCommunicationDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
            if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 22 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4) {
                break;
            }
        }
        return next != null;
    }

    @Override // jk.p
    public Object c(Continuation continuation) {
        Object next;
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        List<AudioDeviceInfo> availableCommunicationDevices = ((AudioManager) systemService).getAvailableCommunicationDevices();
        kotlin.jvm.internal.o.f(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
        Iterator<T> it = availableCommunicationDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((AudioDeviceInfo) next).getType() == 2) {
                break;
            }
        }
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
        if (audioDeviceInfo != null) {
            if (n(audioDeviceInfo)) {
                this.f280488e = audioDeviceInfo.getType();
                m(f280484k);
                return new r0(1, null, 1, 2, null);
            }
            m2.e("MicroMsg.LEAudioProfile", "error happened in route to device speaker", null);
        }
        return null;
    }

    @Override // jk.p
    public void d(o listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f280486c = listener;
    }

    @Override // jk.p
    public Object e(Continuation continuation) {
        Object next;
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        List<AudioDeviceInfo> availableCommunicationDevices = ((AudioManager) systemService).getAvailableCommunicationDevices();
        kotlin.jvm.internal.o.f(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
        Iterator<T> it = availableCommunicationDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = true;
            if (((AudioDeviceInfo) next).getType() != 1) {
                z16 = false;
            }
            if (z16) {
                break;
            }
        }
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
        if (audioDeviceInfo == null) {
            return null;
        }
        if (!n(audioDeviceInfo)) {
            m2.e("MicroMsg.LEAudioProfile", "error happened in route to device earpiece", null);
            return null;
        }
        this.f280488e = audioDeviceInfo.getType();
        m(f280485l);
        return new r0(2, null, 1, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x007e  */
    @Override // jk.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object g(kotlin.coroutines.Continuation r8) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r0 = "audio"
            java.lang.Object r8 = r8.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.media.AudioManager"
            kotlin.jvm.internal.o.e(r8, r0)
            android.media.AudioManager r8 = (android.media.AudioManager) r8
            java.util.List r8 = r8.getAvailableCommunicationDevices()
            java.lang.String r0 = "getAvailableCommunicationDevices(...)"
            kotlin.jvm.internal.o.f(r8, r0)
            java.util.Iterator r8 = r8.iterator()
        L1c:
            boolean r0 = r8.hasNext()
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L42
            java.lang.Object r0 = r8.next()
            r4 = r0
            android.media.AudioDeviceInfo r4 = (android.media.AudioDeviceInfo) r4
            int r5 = r4.getType()
            r6 = 26
            if (r5 == r6) goto L3e
            int r4 = r4.getType()
            r5 = 7
            if (r4 != r5) goto L3c
            goto L3e
        L3c:
            r4 = r1
            goto L3f
        L3e:
            r4 = r2
        L3f:
            if (r4 == 0) goto L1c
            goto L43
        L42:
            r0 = r3
        L43:
            android.media.AudioDeviceInfo r0 = (android.media.AudioDeviceInfo) r0
            if (r0 == 0) goto La9
            boolean r8 = r7.n(r0)
            if (r8 != 0) goto L55
            java.lang.String r8 = "MicroMsg.LEAudioProfile"
            java.lang.String r0 = "error happened in route to device ble audio "
            com.tencent.mm.sdk.platformtools.m2.e(r8, r0, r3)
            goto La9
        L55:
            int r8 = r0.getType()
            r7.f280488e = r8
            java.lang.CharSequence r8 = r0.getProductName()
            java.lang.String r3 = vn.w0.m()
            boolean r8 = kotlin.jvm.internal.o.b(r8, r3)
            if (r8 != 0) goto L7e
            java.lang.CharSequence r8 = r0.getProductName()
            if (r8 == 0) goto L75
            boolean r8 = wk5.n0.K(r8)
            if (r8 == 0) goto L76
        L75:
            r1 = r2
        L76:
            if (r1 == 0) goto L79
            goto L7e
        L79:
            java.lang.CharSequence r8 = r0.getProductName()
            goto L8b
        L7e:
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r8 = r8.getResources()
            r1 = 2131756688(0x7f100690, float:1.914429E38)
            java.lang.String r8 = r8.getString(r1)
        L8b:
            java.util.List r1 = jk.w.f280482i
            r7.m(r1)
            r8.toString()
            jt.r0 r1 = new jt.r0
            java.lang.String r8 = r8.toString()
            r3 = 4
            r1.<init>(r3, r8, r2)
            java.lang.String r8 = r0.getAddress()
            java.lang.String r0 = "getAddress(...)"
            kotlin.jvm.internal.o.f(r8, r0)
            r1.f284107d = r8
            return r1
        La9:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jk.w.g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jk.p
    public Object i(Continuation continuation) {
        Object next;
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        List<AudioDeviceInfo> availableCommunicationDevices = ((AudioManager) systemService).getAvailableCommunicationDevices();
        kotlin.jvm.internal.o.f(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
        Iterator<T> it = availableCommunicationDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
            if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 22 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4) {
                break;
            }
        }
        AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) next;
        if (audioDeviceInfo2 != null) {
            if (n(audioDeviceInfo2)) {
                this.f280488e = audioDeviceInfo2.getType();
                m(f280483j);
                return new r0(3, audioDeviceInfo2.getProductName().toString(), 1);
            }
            m2.e("MicroMsg.LEAudioProfile", "error happened in route to device headset", null);
        }
        return null;
    }

    @Override // jk.p
    public boolean j() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        if (cf1.g.a((AudioManager) systemService)) {
            return true;
        }
        AudioDeviceInfo audioDeviceInfo = cf1.d.f23315a;
        AudioDeviceInfo audioDeviceInfo2 = cf1.d.f23315a;
        return audioDeviceInfo2 != null && audioDeviceInfo2.getType() == 26;
    }

    @Override // jk.p
    public boolean k() {
        Object next;
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        List<AudioDeviceInfo> availableCommunicationDevices = ((AudioManager) systemService).getAvailableCommunicationDevices();
        kotlin.jvm.internal.o.f(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
        Iterator<T> it = availableCommunicationDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
            if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 26) {
                break;
            }
        }
        return next != null;
    }

    public final void l(AudioDeviceInfo[] audioDeviceInfoArr) {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        ArrayList arrayList = new ArrayList();
        int length = audioDeviceInfoArr.length;
        int i16 = 0;
        while (true) {
            boolean z16 = true;
            if (i16 >= length) {
                break;
            }
            AudioDeviceInfo audioDeviceInfo = audioDeviceInfoArr[i16];
            if (audioDeviceInfo.getType() != 26 && audioDeviceInfo.getType() != 7) {
                z16 = false;
            }
            if (z16) {
                arrayList.add(audioDeviceInfo);
            }
            i16++;
        }
        List<AudioDeviceInfo> availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
        kotlin.jvm.internal.o.f(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : availableCommunicationDevices) {
            AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) obj;
            m2.j("MicroMsg.LEAudioProfile", "checkAllBluetoothDevice " + ((Object) audioDeviceInfo2.getProductName()) + " -" + audioDeviceInfo2.getType(), null);
            if (audioDeviceInfo2.getType() == 26 || audioDeviceInfo2.getType() == 7) {
                arrayList2.add(obj);
            }
        }
        Object[] elements = arrayList2.toArray(new AudioDeviceInfo[0]);
        kotlin.jvm.internal.o.g(elements, "elements");
        ArrayList arrayList3 = new ArrayList(arrayList.size() + elements.length);
        arrayList3.addAll(arrayList);
        h0.v(arrayList3, elements);
    }

    public final boolean m(List list) {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioDeviceInfo communicationDevice = ((AudioManager) systemService).getCommunicationDevice();
        if (communicationDevice == null || !list.contains(Integer.valueOf(communicationDevice.getType()))) {
            m2.e("MicroMsg.LEAudioProfile", "route to device:" + list + " slowly ", null);
            return false;
        }
        this.f280488e = -1;
        q2 q2Var = this.f280490g;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        StringBuilder sb6 = new StringBuilder("route to device:");
        AudioDeviceInfo audioDeviceInfo = this.f280487d;
        sb6.append(audioDeviceInfo != null ? Integer.valueOf(audioDeviceInfo.getType()) : null);
        sb6.append(" soon ");
        m2.e("MicroMsg.LEAudioProfile", sb6.toString(), null);
        this.f280487d = communicationDevice;
        return true;
    }

    public final boolean n(AudioDeviceInfo audioDeviceInfo) {
        try {
            Object systemService = a3.f181960a.getSystemService("audio");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            boolean communicationDevice = ((AudioManager) systemService).setCommunicationDevice(audioDeviceInfo);
            m2.j("MicroMsg.LEAudioProfile", "krxkli - setCommunicationDevice Result: " + communicationDevice, null);
            return communicationDevice;
        } catch (Exception e16) {
            m2.e("MicroMsg.LEAudioProfile", "something error happened in device failed " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // jk.p
    public void release() {
        q2 q2Var = this.f280490g;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        ((t0) t0.f344539d).g(v.f280481d);
    }
}
