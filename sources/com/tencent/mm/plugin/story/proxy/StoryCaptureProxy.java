package com.tencent.mm.plugin.story.proxy;

import android.os.Bundle;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import di5.r;
import gb0.z0;
import hb0.m0;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import or4.b;
import or4.k;
import or4.l;
import or4.m;
import rg0.j1;
import wk5.i0;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0007J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0007J\u0019\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002J\u0019\u0010\u000e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002J \u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016RD\u0010\u001e\u001a$\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d\u00a8\u0006#"}, d2 = {"Lcom/tencent/mm/plugin/story/proxy/StoryCaptureProxy;", "Lor4/b;", "", "", "getAccPath", "getAccPathRemote", "Lcom/tencent/mm/modelcontrol/VideoTransPara;", "getVideoPara", "getVideoParaRemote", "Lcom/tencent/mm/storage/y2;", "key", "defva", "Loh5/f0;", "set", "get", "methodName", "Landroid/os/Bundle;", "data", "", "clientCall", "onCallback", "Lkotlin/Function4;", "", "Lwq4/s64;", "f", "Ldi5/r;", "getMusicCallback", "()Ldi5/r;", "setMusicCallback", "(Ldi5/r;)V", "musicCallback", "Lor4/k;", "serverProxy", "<init>", "(Lor4/k;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryCaptureProxy extends b {

    /* renamed from: g, reason: collision with root package name */
    public static StoryCaptureProxy f161972g;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public r musicCallback;

    public StoryCaptureProxy(k kVar) {
        super(kVar);
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "MicroMsg.StoryCaptureProxy";
    }

    public static final void createInstance(k kVar) {
        f161972g = new StoryCaptureProxy(kVar);
    }

    public Object get(y2 key, Object defva) {
        o.g(key, "key");
        o.g(defva, "defva");
        y2[] y2VarArr = (y2[]) y2.class.getEnumConstants();
        y2 y2Var = y2VarArr != null ? y2VarArr[key.ordinal()] : null;
        m2.j("MicroMsg.StoryCaptureProxy", "getConfigStorage, %s %s", y2Var, defva);
        Object objM = j1.u().d().m(y2Var, defva);
        o.f(objM, "get(...)");
        return objM;
    }

    public String getAccPath() {
        return REMOTE_CALL("getAccPathRemote", new Object[0]).toString();
    }

    @m
    public final String getAccPathRemote() {
        String strE = j1.u().e();
        o.f(strE, "getExternalAccountPath(...)");
        return strE;
    }

    public final r getMusicCallback() {
        return this.musicCallback;
    }

    public VideoTransPara getVideoPara() {
        VideoTransPara videoTransPara = (VideoTransPara) REMOTE_CALL("getVideoParaRemote", new Object[0]);
        o.d(videoTransPara);
        return videoTransPara;
    }

    @m
    public final VideoTransPara getVideoParaRemote() {
        ((z0) ((m0) n0.c(m0.class))).getClass();
        return mu0.r.Ka().hb();
    }

    @Override // or4.b, or4.e
    public void onCallback(String methodName, Bundle data, boolean z16) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        o.g(methodName, "methodName");
        o.g(data, "data");
        m2.j("MicroMsg.StoryCaptureProxy", "class:%s, method:%s, clientCall:%B", StoryCaptureProxy.class.getName(), methodName, Boolean.valueOf(z16));
        try {
            Method[] methods = StoryCaptureProxy.class.getMethods();
            o.d(methods);
            int length = methods.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    method = null;
                    break;
                }
                method = methods[i16];
                if (i0.n(method.getName(), methodName, true)) {
                    break;
                } else {
                    i16++;
                }
            }
            if (method != null) {
                if (method.isAnnotationPresent(z16 ? l.class : m.class)) {
                    Object[] args = getArgs(data);
                    Object objInvoke = method.invoke(this, Arrays.copyOf(args, args.length));
                    if (o.b(method.getReturnType(), Void.TYPE)) {
                        return;
                    }
                    if (objInvoke instanceof Parcelable) {
                        data.putParcelable("result_key", (Parcelable) objInvoke);
                    } else {
                        o.e(objInvoke, "null cannot be cast to non-null type java.io.Serializable");
                        data.putSerializable("result_key", (Serializable) objInvoke);
                    }
                }
            }
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.StoryCaptureProxy", "exception:%s", c4.c(e16));
        }
    }

    public void set(y2 key, Object defva) {
        o.g(key, "key");
        o.g(defva, "defva");
        m2.j("MicroMsg.StoryCaptureProxy", "get %s %s", key, defva);
        y2[] y2VarArr = (y2[]) y2.class.getEnumConstants();
        y2 y2Var = y2VarArr != null ? y2VarArr[key.ordinal()] : null;
        m2.j("MicroMsg.StoryCaptureProxy", "setConfigStorage, %s %s", y2Var, defva);
        j1.u().d().x(y2Var, defva);
    }

    public final void setMusicCallback(r rVar) {
        this.musicCallback = rVar;
    }
}
