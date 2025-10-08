package com.tencent.mm.plugin.facedetect.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes13.dex */
public class v {

    /* renamed from: b, reason: collision with root package name */
    public static volatile v f94502b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f94503c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public List f94504a = null;

    public static final v b() {
        v vVar;
        if (f94502b != null) {
            return f94502b;
        }
        synchronized (f94503c) {
            if (f94502b == null) {
                f94502b = new v();
            }
            vVar = f94502b;
        }
        return vVar;
    }

    public synchronized void a(u uVar) {
        if (uVar == null) {
            m2.s("MicroMsg.FaceCameraDataCallbackHolder", "hy: invalid callbacker", null);
            return;
        }
        synchronized (f94503c) {
            if (this.f94504a == null) {
                this.f94504a = Collections.synchronizedList(new ArrayList(5));
            }
            this.f94504a.add(new t(this, uVar));
        }
    }

    public void c(byte[] bArr) {
        synchronized (f94503c) {
            List list = this.f94504a;
            if (list != null && list.size() != 0) {
                if (bArr != null && bArr.length != 0) {
                    for (t tVar : this.f94504a) {
                        int length = bArr.length;
                        byte[] bArr2 = (byte[]) tVar.f94500a.b().m(Integer.valueOf(length));
                        tVar.f94501b = bArr2;
                        System.arraycopy(bArr, 0, bArr2, 0, length);
                        tVar.f94500a.a(tVar.f94501b);
                    }
                    return;
                }
                m2.s("MicroMsg.FaceCameraDataCallbackHolder", "hy: null camera data got", null);
                return;
            }
            m2.s("MicroMsg.FaceCameraDataCallbackHolder", "hy: nothing's listening to preview data", null);
        }
    }

    public void d(u uVar) {
        synchronized (f94503c) {
            List list = this.f94504a;
            if (list != null) {
                list.remove(new t(this, uVar));
            }
        }
    }
}
