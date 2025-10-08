package com.tencent.mm.udr;

import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.udr.api.BatchCheckParameterModel;
import com.tencent.mm.udr.api.CheckParameterModel;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@cv4.b
/* loaded from: classes8.dex */
public final class r0 extends bv4.w implements e0 {

    /* renamed from: d */
    public final UDRFeatureService$preCleanFileEvent$1 f184921d;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.udr.UDRFeatureService$preCleanFileEvent$1] */
    public r0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f184921d = new IListener<BeforeAggressiveCleanCacheEvent>(b0Var) { // from class: com.tencent.mm.udr.UDRFeatureService$preCleanFileEvent$1
            {
                this.__eventId = 1489935310;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BeforeAggressiveCleanCacheEvent event = (BeforeAggressiveCleanCacheEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.q0 q0Var = event.f51346g;
                m2.j("UDRFeatureService", "leonl: received clean event, flag is " + q0Var.f213888a + ", is system " + ((q0Var.f213888a & 1) != 0), null);
                return false;
            }
        };
    }

    public void Ba(String projectId, String className) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(className, "className");
        ((v0) ((c0) bv4.n0.c(c0.class))).getClass();
        m2.j("MicroMsg.UDRGlobalConfigFeatureService", "register projectId:%s,class name:%s", projectId, className);
        Iterable iterableAll = ((zq.c) zq.g.f(wv4.h.class)).all();
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterableAll, 10));
        Iterator it = ((zq.e) iterableAll).iterator();
        while (it.hasNext()) {
            arrayList.add((wv4.h) ((zq.q) it.next()).get());
        }
        Iterator it5 = ((ArrayList) ph5.n0.T(arrayList)).iterator();
        while (it5.hasNext()) {
            wv4.h hVar = (wv4.h) it5.next();
            if (kotlin.jvm.internal.o.b(className, hVar.getClass().getName())) {
                m2.j("MicroMsg.UDRGlobalConfigFeatureService", "dynamic register class:%s for projectId:%s", className, projectId);
                v0.f184930g.put(projectId, hVar);
                v0.f184931h.add(projectId);
            }
        }
    }

    public void aa(BatchCheckParameterModel parameter, wv4.i iVar) {
        kotlin.jvm.internal.o.g(parameter, "parameter");
        if (a3.q()) {
            zv4.t.g().c(parameter.f184869d, parameter.f184870e, parameter.f184871f, parameter.f184872g, iVar);
            return;
        }
        try {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, parameter, j0.class, new p0(iVar));
        } catch (BadParcelableException e16) {
            m2.n("UDRFeatureService", e16, "batchCheck BadParcelableException ", new Object[0]);
        }
    }

    public void da(CheckParameterModel parameter, wv4.i iVar) {
        kotlin.jvm.internal.o.g(parameter, "parameter");
        if (a3.q()) {
            zv4.t.g().d(parameter.f184873d, parameter.f184874e, parameter.f184875f, parameter.f184876g, iVar);
            return;
        }
        m2.j("UDRFeatureService", "check", null);
        try {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, parameter, l0.class, new q0(iVar));
        } catch (BadParcelableException e16) {
            m2.n("UDRFeatureService", e16, "check BadParcelableException ", new Object[0]);
        }
    }

    public void fa() {
        if (!v9.f182561c) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return;
        }
        m2.j("MicroMsg.UDRCleaner", "doCleanAll start", null);
        List<WxUdrResource> listF = zv4.t.g().f();
        if (listF != null && (!listF.isEmpty())) {
            for (WxUdrResource wxUdrResource : listF) {
                if (wxUdrResource != null) {
                    zv4.t.g().m(wxUdrResource);
                }
            }
        }
        r4.H("UDRSyncSTORAGEWithKey").d();
        m2.j("MicroMsg.UDRCleaner", "doCleanAll end", null);
    }

    public String ga(String virtualPath) {
        kotlin.jvm.internal.o.g(virtualPath, "virtualPath");
        zv4.u uVar = zv4.u.f447749a;
        Pattern patternCompile = Pattern.compile("udrfile://([^/]+)/([^/]+)/([^/]+)");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(virtualPath);
        kotlin.jvm.internal.o.f(matcher, "matcher(...)");
        wk5.m mVarA = wk5.u.a(matcher, 0, virtualPath);
        if (mVarA == null) {
            m2.j("MicroMsg.UDRPath", "decodeVirtualPath fail:".concat(virtualPath), null);
            return null;
        }
        wk5.q qVar = (wk5.q) mVarA;
        String str = (String) qVar.a().get(1);
        String str2 = (String) qVar.a().get(2);
        String str3 = (String) qVar.a().get(3);
        return w6.i(uVar.a(str, str2) + '/' + str3, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    public WxUdrResource ma(String projectId, String name) {
        WxUdrResource wxUdrResourceH;
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        if (a3.q()) {
            wxUdrResourceH = zv4.t.g().h(projectId, name);
        } else {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("projectId", projectId);
                bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, name);
                wxUdrResourceH = (WxUdrResource) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, bundle, o0.class);
            } catch (BadParcelableException e16) {
                m2.n("UDRFeatureService", e16, "getResource BadParcelableException ", new Object[0]);
                return null;
            }
        }
        if (wxUdrResourceH != null) {
            synchronized (zv4.j.f447715a) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                r4 r4VarDa = ((v0) ((c0) bv4.n0.c(c0.class))).da("UDRClean");
                if (r4VarDa != null) {
                    r4VarDa.putLong(wxUdrResourceH.f(), jCurrentTimeMillis);
                    m2.j("MicroMsg.UDRCleaner", "register:%s,currentTime:%d", wxUdrResourceH.f(), Long.valueOf(jCurrentTimeMillis));
                } else {
                    m2.e("MicroMsg.UDRCleaner", "register:%s fail mmkv is nil", wxUdrResourceH.f());
                }
            }
            byte[] bArr = wxUdrResourceH.extInfo;
            if (bArr != null) {
                kotlin.jvm.internal.o.d(bArr);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                int iAvailable = byteArrayInputStream.available();
                ph5.p0 p0Var = ph5.p0.f327427d;
                if (iAvailable != 0) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        Object object = objectInputStream.readObject();
                        kotlin.jvm.internal.o.e(object, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>");
                        p0Var = (List) object;
                    } catch (EOFException unused) {
                    }
                    objectInputStream.close();
                }
                wxUdrResourceH.f184896y = p0Var;
            }
        }
        return wxUdrResourceH;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (a3.q()) {
            m2.j("UDRFeatureService", "onAccountInitialized call alive", null);
            alive();
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (a3.q()) {
            m2.j("UDRFeatureService", "onAccountReleased call dead", null);
            dead();
        }
    }

    public byte[] sa(String projectId, String name) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        if (a3.q()) {
            return zv4.t.g().i(projectId, name);
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("projectId", projectId);
            bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, name);
            return (byte[]) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, bundle, m0.class);
        } catch (BadParcelableException e16) {
            m2.n("UDRFeatureService", e16, "getResourceDecrypt BadParcelableException ", new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    public List ya(String projectId) throws ClassNotFoundException, IOException {
        List<WxUdrResource> arrayList;
        kotlin.jvm.internal.o.g(projectId, "projectId");
        if (a3.q()) {
            arrayList = zv4.t.g().j(projectId);
        } else {
            try {
                Parcel parcel = (Parcel) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCString(projectId), n0.class);
                if (parcel != null) {
                    ArrayList arrayList2 = new ArrayList();
                    parcel.readTypedList(arrayList2, WxUdrResource.CREATOR);
                    arrayList = arrayList2;
                } else {
                    arrayList = new ArrayList(0);
                }
            } catch (BadParcelableException e16) {
                m2.n("UDRFeatureService", e16, "getResourceList BadParcelableException ", new Object[0]);
                return null;
            }
        }
        if (!x8.L0(arrayList)) {
            for (WxUdrResource wxUdrResource : arrayList) {
                if ((wxUdrResource != null ? wxUdrResource.extInfo : null) != null) {
                    try {
                        byte[] bArr = wxUdrResource.extInfo;
                        kotlin.jvm.internal.o.d(bArr);
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                        int iAvailable = byteArrayInputStream.available();
                        ph5.p0 p0Var = ph5.p0.f327427d;
                        if (iAvailable != 0) {
                            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                            try {
                                Object object = objectInputStream.readObject();
                                kotlin.jvm.internal.o.e(object, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>");
                                p0Var = (List) object;
                            } catch (EOFException unused) {
                            }
                            objectInputStream.close();
                        }
                        wxUdrResource.f184896y = p0Var;
                    } catch (Exception e17) {
                        m2.e("UDRFeatureService", "getResourceList Ext projectId:%s", projectId);
                        m2.n("UDRFeatureService", e17, "UDR deserialize Exception", new Object[0]);
                    }
                }
            }
        }
        return arrayList;
    }
}
