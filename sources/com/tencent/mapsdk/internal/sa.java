package com.tencent.mapsdk.internal;

import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.SparseArray;
import com.tencent.map.tools.EncryptAesUtils;
import com.tencent.map.tools.net.NetManager;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.mapsdk.core.components.protocol.jce.trafficevent.Detail;
import com.tencent.mapsdk.core.components.protocol.jce.trafficevent.Response;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.rz;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.TrafficEvent;
import java.io.File;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes11.dex */
public final class sa implements oz {

    /* renamed from: a */
    public static final String f32731a = "d8ab2f7b7a7536a71894084e1c812fd0";

    /* renamed from: b */
    public static final IvParameterSpec f32732b = new IvParameterSpec("c0ab1f54he78k36d".getBytes());

    /* renamed from: c */
    public static int f32733c = 0;

    /* renamed from: d */
    public static int f32734d = 1;

    /* renamed from: e */
    public static int f32735e = 2;

    /* renamed from: m */
    private static final int f32736m = 130817;

    /* renamed from: n */
    private static final int f32737n = 130818;

    /* renamed from: o */
    private static final int f32738o = 130819;

    /* renamed from: q */
    private static final int f32739q = 5000;

    /* renamed from: f */
    public volatile boolean f32740f;

    /* renamed from: g */
    public volatile boolean f32741g;

    /* renamed from: h */
    public volatile boolean f32742h;

    /* renamed from: j */
    private final ne f32744j;

    /* renamed from: k */
    private final rz f32745k;

    /* renamed from: l */
    private final String f32746l;

    /* renamed from: p */
    private final SparseArray<rx> f32747p = new SparseArray<>(32);

    /* renamed from: i */
    public final Handler f32743i = new Handler(ko.a("gesture")) { // from class: com.tencent.mapsdk.internal.sa.1
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) throws Throwable {
            super.handleMessage(message);
            switch (message.what) {
                case sa.f32736m /* 130817 */:
                    sa.a(sa.this);
                    break;
                case sa.f32737n /* 130818 */:
                    sa.this.a();
                    break;
                case sa.f32738o /* 130819 */:
                    sa.b(sa.this);
                    break;
            }
        }
    };

    /* renamed from: com.tencent.mapsdk.internal.sa$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) throws Throwable {
            super.handleMessage(message);
            switch (message.what) {
                case sa.f32736m /* 130817 */:
                    sa.a(sa.this);
                    break;
                case sa.f32737n /* 130818 */:
                    sa.this.a();
                    break;
                case sa.f32738o /* 130819 */:
                    sa.b(sa.this);
                    break;
            }
        }
    }

    public sa(ne neVar) {
        this.f32744j = neVar;
        neVar.a(this);
        this.f32745k = new rz(neVar.f31951m);
        mz mzVarA = mz.a(neVar.getContext(), (TencentMapOptions) null);
        kt.a(mzVarA.f31911d);
        this.f32746l = mzVarA.f31911d;
    }

    private void a(boolean z16) {
        this.f32740f = z16;
        if (z16) {
            this.f32743i.sendEmptyMessage(f32736m);
        } else {
            this.f32743i.sendEmptyMessage(f32738o);
        }
    }

    private void b() throws Throwable {
        LogUtil.c(kx.f31651n, "performInit");
        this.f32742h = false;
        this.f32741g = false;
        a();
    }

    private boolean c() {
        return this.f32741g;
    }

    private boolean d() {
        return !this.f32742h && this.f32740f;
    }

    private void e() {
        this.f32741g = false;
        this.f32743i.sendEmptyMessage(f32737n);
    }

    private void f() {
        this.f32741g = true;
    }

    private void g() {
        this.f32742h = true;
        this.f32740f = false;
        this.f32743i.sendEmptyMessage(f32738o);
    }

    private void h() {
        LogUtil.c(kx.f31651n, "performDestroy");
        this.f32745k.a();
    }

    @Override // com.tencent.mapsdk.internal.oz
    public final void j() {
    }

    @Override // com.tencent.mapsdk.internal.oz
    public final void k() {
        this.f32743i.sendEmptyMessage(f32737n);
    }

    private static rx a(int i16, LatLng latLng, LatLng latLng2, LatLng latLng3) {
        byte[] bArr;
        String strEncode = URLEncoder.encode(EncryptAesUtils.encryptAes256Base64("lblat=" + latLng.latitude + "&lblon=" + latLng.longitude + "&rtlat=" + latLng2.latitude + "&rtlon=" + latLng2.longitude + "&zoom=" + i16 + "&suid=" + hn.d() + "&version=" + hn.n() + "&nt=" + hn.g() + "&location=" + latLng3.latitude + "," + latLng3.longitude, f32731a, f32732b));
        dy dyVar = (dy) cp.a(dy.class);
        NetResponse netResponseMapTrafficEvent = dyVar != null ? ((dj) dyVar.i()).mapTrafficEvent(strEncode) : null;
        if (netResponseMapTrafficEvent != null && (bArr = netResponseMapTrafficEvent.data) != null) {
            m mVar = new m(bArr);
            mVar.a(rv.f32703b);
            Response response = new Response();
            try {
                response.readFrom(mVar);
            } catch (Exception e16) {
                LogUtil.e(kx.f31651n, "traffic event read field exception:" + e16.fillInStackTrace());
            }
            if (response.error != 0 || response.detail == null) {
                return null;
            }
            rx rxVar = new rx(new LatLngBounds.Builder().include(latLng).include(latLng2).build(), response.detail);
            LogUtil.b(kx.f31651n, "traffic event data detail:".concat(String.valueOf(rxVar)));
            return rxVar;
        }
        StringBuilder sb6 = new StringBuilder("rsp = ");
        sb6.append(netResponseMapTrafficEvent != null ? Integer.valueOf(netResponseMapTrafficEvent.statusCode) : "null");
        LogUtil.c(kx.f31651n, sb6.toString());
        return null;
    }

    private rx b(int i16) {
        ne neVar = this.f32744j;
        if (neVar == null) {
            return null;
        }
        if (neVar.O() != null && this.f32744j.O().f30442g) {
            return null;
        }
        LogUtil.c(kx.f31651n, "traffic event tobe fetch data from net!");
        ne neVar2 = this.f32744j;
        Rect rect = neVar2.f31956r;
        return a(i16, neVar2.f31954p.a(new PointF(rect.width() * (-2), rect.height() * 3)), this.f32744j.f31954p.a(new PointF(rect.width() * 3, rect.height() * (-2))), kr.a(this.f32744j.f31961w.f33836m));
    }

    private void a(rx rxVar, rx rxVar2) {
        List<Detail> list;
        List<Detail> list2;
        boolean z16;
        if (rxVar2 == null || (list = rxVar2.f32722c) == null) {
            return;
        }
        if (list.isEmpty()) {
            this.f32745k.a();
            return;
        }
        LinkedList linkedList = new LinkedList();
        if (rxVar == null || (list2 = rxVar.f32722c) == null || list2.isEmpty()) {
            return;
        }
        List<Detail> list3 = rxVar.f32722c;
        List<Detail> list4 = rxVar2.f32722c;
        for (Detail detail : list3) {
            Iterator<Detail> it = list4.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().basic.eventid.equals(detail.basic.eventid)) {
                        z16 = true;
                        break;
                    }
                } else {
                    z16 = false;
                    break;
                }
            }
            if (!z16) {
                linkedList.add(detail);
            }
        }
        this.f32745k.b(linkedList);
    }

    public static /* synthetic */ void b(sa saVar) {
        LogUtil.c(kx.f31651n, "performDestroy");
        saVar.f32745k.a();
    }

    private void a(rx rxVar) throws Throwable {
        List<Detail> list;
        int i16;
        byte[] bArrC;
        byte[] bArr;
        hg hgVar;
        if (rxVar == null || (list = rxVar.f32722c) == null || list.isEmpty()) {
            return;
        }
        ne neVar = this.f32744j;
        if (neVar != null && (hgVar = neVar.f30440e) != null) {
            hgVar.f().f31177a++;
        }
        Iterator<Detail> it = rxVar.f32722c.iterator();
        while (it.hasNext()) {
            String str = it.next().basic.icon_normal;
            int iLastIndexOf = str.lastIndexOf("/");
            if (iLastIndexOf != -1 && (i16 = iLastIndexOf + 1) <= str.length()) {
                String strSubstring = str.substring(i16);
                if (hl.f31209b.a(strSubstring) == null) {
                    File file = new File(this.f32746l, strSubstring);
                    if (!file.exists()) {
                        NetResponse netResponseDoGet = NetManager.getInstance().builder().url(str).doGet();
                        if (netResponseDoGet != null && (bArr = netResponseDoGet.data) != null) {
                            ks.a(file, bArr);
                            bArrC = netResponseDoGet.data;
                        }
                    } else {
                        bArrC = ks.c(file);
                    }
                    if (bArrC != null && bArrC.length > 0) {
                        hl.f31209b.a(strSubstring, BitmapFactory.decodeByteArray(bArrC, 0, bArrC.length));
                    }
                }
            }
        }
        this.f32745k.a(rxVar.f32722c);
    }

    private void a(List<Detail> list) throws Throwable {
        int i16;
        byte[] bArrC;
        byte[] bArr;
        Iterator<Detail> it = list.iterator();
        while (it.hasNext()) {
            String str = it.next().basic.icon_normal;
            int iLastIndexOf = str.lastIndexOf("/");
            if (iLastIndexOf != -1 && (i16 = iLastIndexOf + 1) <= str.length()) {
                String strSubstring = str.substring(i16);
                if (hl.f31209b.a(strSubstring) == null) {
                    File file = new File(this.f32746l, strSubstring);
                    if (!file.exists()) {
                        NetResponse netResponseDoGet = NetManager.getInstance().builder().url(str).doGet();
                        if (netResponseDoGet != null && (bArr = netResponseDoGet.data) != null) {
                            ks.a(file, bArr);
                            bArrC = netResponseDoGet.data;
                        }
                    } else {
                        bArrC = ks.c(file);
                    }
                    if (bArrC != null && bArrC.length > 0) {
                        hl.f31209b.a(strSubstring, BitmapFactory.decodeByteArray(bArrC, 0, bArrC.length));
                    }
                }
            }
        }
    }

    public final TrafficEvent a(int i16) {
        rz rzVar = this.f32745k;
        if (rzVar == null) {
            return null;
        }
        Iterator<String> it = rzVar.f32727a.keySet().iterator();
        while (it.hasNext()) {
            rz.a aVar = this.f32745k.f32727a.get(it.next());
            if (aVar != null && aVar.f32729a.a() == i16) {
                return new ry(aVar.f32730b);
            }
        }
        return null;
    }

    public final void a() throws Throwable {
        LogUtil.c(kx.f31651n, "performRefresh");
        if (d()) {
            if (!this.f32741g) {
                ne neVar = this.f32744j;
                int iA = (int) neVar.f31961w.a();
                LatLng[] latLngArrA = neVar.f31954p.a();
                rx rxVar = this.f32747p.get(iA);
                rx rxVarB = (rxVar != null && rxVar.f32722c != null && SystemClock.elapsedRealtime() - rxVar.f32720a <= 5000 && rxVar.f32721b.contains(latLngArrA[0]) && rxVar.f32721b.contains(latLngArrA[1]) && rxVar.f32721b.contains(latLngArrA[2]) && rxVar.f32721b.contains(latLngArrA[3])) ? null : b(iA);
                if (rxVarB == null || rxVarB.f32722c == null) {
                    rxVarB = rxVar;
                }
                this.f32747p.put(iA, rxVarB);
                a(rxVar, rxVarB);
                a(rxVarB);
                this.f32743i.removeMessages(f32737n);
                this.f32743i.sendEmptyMessageDelayed(f32737n, 5000L);
                return;
            }
            LogUtil.c(kx.f31651n, "traffic event tobe paused!");
            return;
        }
        LogUtil.c(kx.f31651n, "traffic event tobe destroyed!");
        this.f32747p.clear();
    }

    public static /* synthetic */ void a(sa saVar) throws Throwable {
        LogUtil.c(kx.f31651n, "performInit");
        saVar.f32742h = false;
        saVar.f32741g = false;
        saVar.a();
    }
}
