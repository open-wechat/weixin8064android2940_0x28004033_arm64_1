package com.tencent.mm.plugin.mmsight.model;

import android.os.Bundle;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.zero.a;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import f50.i;
import iw1.d0;
import iw1.e0;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;
import k70.e;
import mu0.r;
import or4.b;
import or4.k;
import or4.m;
import p53.t0;
import rg0.j1;
import v55.w;
import yi.l;

/* loaded from: classes10.dex */
public class CaptureMMProxy extends b implements i {

    /* renamed from: g */
    public static CaptureMMProxy f140030g = null;

    /* renamed from: h */
    public static String f140031h = "";

    /* renamed from: f */
    public boolean f140032f;

    public CaptureMMProxy(k kVar) {
        super(kVar);
        this.f140032f = false;
    }

    public static void createProxy(CaptureMMProxy captureMMProxy) {
        f140030g = captureMMProxy;
    }

    public static CaptureMMProxy getInstance() {
        return f140030g;
    }

    @Override // or4.b
    public Bundle c(Object... objArr) {
        Bundle bundle = new Bundle();
        int length = objArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            Object obj = objArr[i16];
            if (obj instanceof Bundle) {
                bundle.putBundle("" + i16, (Bundle) objArr[i16]);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable("" + i16, (Parcelable) objArr[i16]);
            } else if (obj instanceof y2) {
                m2.j("MicroMsg.CaptureMMProxy", "objectsToBundle: %s", Integer.valueOf(((y2) obj).ordinal()));
                bundle.putInt("" + i16, ((y2) objArr[i16]).ordinal());
            } else {
                bundle.putSerializable("" + i16, (Serializable) objArr[i16]);
            }
        }
        return bundle;
    }

    public boolean checkUseMMVideoPlayer() {
        Object objREMOTE_CALL = REMOTE_CALL("checkUseMMVideoPlayerInMM", new Object[0]);
        if (objREMOTE_CALL == null) {
            return true;
        }
        m2.j("MicroMsg.CaptureMMProxy", "checkUseMMVideoPlayer[%b]", objREMOTE_CALL);
        return ((Boolean) objREMOTE_CALL).booleanValue();
    }

    @m
    public boolean checkUseMMVideoPlayerInMM() {
        r.Ka();
        r.da();
        return true;
    }

    public void clearArtistCache() {
        REMOTE_CALL("clearArtistCacheInMM", new Object[0]);
    }

    @m
    public void clearArtistCacheInMM() {
        ((e) ((l70.e) n0.c(l70.e.class))).getClass();
        new l().a();
    }

    public Object get(y2 y2Var, Object obj) {
        if (!this.f140032f || j1.b().m()) {
            m2.j("MicroMsg.CaptureMMProxy", "get %s %s", y2Var, obj);
            Object objREMOTE_CALL = REMOTE_CALL("getConfigStorage", y2Var, obj);
            m2.j("MicroMsg.CaptureMMProxy", "get %s %s and get val %s", y2Var, obj, objREMOTE_CALL);
            return objREMOTE_CALL == null ? obj : objREMOTE_CALL;
        }
        m2.j("MicroMsg.CaptureMMProxy", "account not ready, return getBoolean default: " + obj, null);
        return obj;
    }

    public String getAccVideoPath() {
        String strO;
        if (!this.f140032f || j1.b().m()) {
            strO = (String) REMOTE_CALL("getAccVideoPathInMM", new Object[0]);
            m2.j("MicroMsg.CaptureMMProxy", "getAccVideoPathInMM " + strO + " accVideoPath: " + f140031h, null);
        } else {
            m2.j("MicroMsg.CaptureMMProxy", "account not ready, use temp getAccVideoPath: ", null);
            strO = vj0.b.i0("/temp_capture_video").o();
        }
        if (!x8.K0(strO)) {
            f140031h = strO;
        }
        return !x8.K0(f140031h) ? f140031h : strO;
    }

    @m
    public String getAccVideoPathInMM() {
        return aw0.m2.fa().da();
    }

    public boolean getBoolean(y2 y2Var, boolean z16) {
        if (!this.f140032f || j1.b().m()) {
            m2.j("MicroMsg.CaptureMMProxy", "getBoolean %s %s", y2Var, Boolean.valueOf(z16));
            Object objREMOTE_CALL = REMOTE_CALL("getConfigStorage", y2Var, Boolean.valueOf(z16));
            m2.j("MicroMsg.CaptureMMProxy", "getBoolean %s %s and get val %s", y2Var, Boolean.valueOf(z16), objREMOTE_CALL);
            return objREMOTE_CALL == null ? z16 : x8.y(objREMOTE_CALL.toString(), z16);
        }
        m2.j("MicroMsg.CaptureMMProxy", "account not ready, return getBoolean default: " + z16, null);
        return z16;
    }

    @m
    public Object getConfigStorage(int i16, Object obj) {
        y2 y2Var = ((y2[]) y2.class.getEnumConstants())[i16];
        m2.j("MicroMsg.CaptureMMProxy", "getConfigStorage, %s %s", y2Var, obj);
        j1.i();
        return j1.u().d().m(y2Var, obj);
    }

    public String getDeviceInfoConfig() {
        String str = (String) REMOTE_CALL("getDeviceInfoConfigInMM", new Object[0]);
        m2.j("MicroMsg.CaptureMMProxy", "getDeviceInfoConfig return: %s", str);
        return str;
    }

    @m
    public String getDeviceInfoConfigInMM() {
        j1.i();
        return j1.u().j().q0(77825);
    }

    @Override // f50.i
    public String getDynamicConfig(String str) {
        String str2 = (String) REMOTE_CALL("getDynamicConfigInMM", str);
        m2.j("MicroMsg.CaptureMMProxy", "getDynamicConfig, key: %s, value: %s", str, str2);
        return str2;
    }

    @m
    public String getDynamicConfigInMM(String str) {
        return ((a) ((eo4.e) j1.s(eo4.e.class))).b().d(str);
    }

    public VideoTransPara getGameVideoTransPara(int i16) {
        Parcelable parcelable = (Parcelable) REMOTE_CALL("getGameVideoTransParaInMM", Integer.valueOf(i16));
        Objects.toString(parcelable);
        return (VideoTransPara) parcelable;
    }

    @m
    public VideoTransPara getGameVideoTransParaInMM(int i16) {
        VideoTransPara videoTransParaPa = r.Ka().Pa(i16);
        videoTransParaPa.toString();
        return videoTransParaPa;
    }

    public int getInt(y2 y2Var, int i16) {
        if (!this.f140032f || j1.b().m()) {
            m2.j("MicroMsg.CaptureMMProxy", "getInt %s %s", y2Var, Integer.valueOf(i16));
            Object objREMOTE_CALL = REMOTE_CALL("getConfigStorage", y2Var, Integer.valueOf(i16));
            m2.j("MicroMsg.CaptureMMProxy", "getInt %s %s and get val %s", y2Var, Integer.valueOf(i16), objREMOTE_CALL);
            return objREMOTE_CALL == null ? i16 : x8.O(objREMOTE_CALL.toString(), i16);
        }
        m2.j("MicroMsg.CaptureMMProxy", "account not ready, return default: " + i16, null);
        return i16;
    }

    public VideoTransPara getSnsAlbumVideoTransPara() {
        Parcelable parcelable = (Parcelable) REMOTE_CALL("getSnsAlbumVideoTransParaInMM", new Object[0]);
        Objects.toString(parcelable);
        return (VideoTransPara) parcelable;
    }

    @m
    public VideoTransPara getSnsAlbumVideoTransParaInMM() {
        VideoTransPara videoTransParaRa = r.Ka().Ra();
        videoTransParaRa.toString();
        return videoTransParaRa;
    }

    public String getSubCoreImageFullPath(String str) {
        String str2 = (String) REMOTE_CALL("getSubCoreImageFullPathInMM", str);
        m2.j("MicroMsg.CaptureMMProxy", "getSubCoreImageFullPath " + str2, null);
        return str2;
    }

    @m
    public String getSubCoreImageFullPathInMM(String str) {
        return ((y40.b) ((t0) n0.c(t0.class))).ya(null, w.f378981f, str);
    }

    public byte[] getWeixinMeta() {
        byte[] bArr = (byte[]) REMOTE_CALL("getWeixinMetaDataInMM", new Object[0]);
        m2.j("MicroMsg.CaptureMMProxy", "getWeixinMeta result: %s", bArr);
        return bArr;
    }

    @m
    public byte[] getWeixinMetaDataInMM() {
        return r.Ka().lb();
    }

    @Override // or4.b, or4.e
    public void onCallback(String str, Bundle bundle, boolean z16) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        m2.j("MicroMsg.CaptureMMProxy", "class:%s, method:%s, clientCall:%B", getClass().getName(), str, Boolean.valueOf(z16));
        try {
            Method[] methods = getClass().getMethods();
            int length = methods.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    method = null;
                    break;
                }
                method = methods[i16];
                if (method.getName().equalsIgnoreCase(str)) {
                    break;
                } else {
                    i16++;
                }
            }
            if (method != null) {
                if (method.isAnnotationPresent(z16 ? or4.l.class : m.class)) {
                    Object objInvoke = method.invoke(this, getArgs(bundle));
                    if (method.getReturnType() != Void.TYPE) {
                        if (objInvoke instanceof Parcelable) {
                            bundle.putParcelable("result_key", (Parcelable) objInvoke);
                            return;
                        }
                        if ("getConfigStorage".equals(str)) {
                            m2.j("MicroMsg.CaptureMMProxy", "put result as Serializable: %s", (Serializable) objInvoke);
                        }
                        bundle.putSerializable("result_key", (Serializable) objInvoke);
                    }
                }
            }
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.CaptureMMProxy", "exception:%s", c4.c(e16));
        }
    }

    public boolean set(y2 y2Var, Object obj) {
        if (!this.f140032f || j1.b().m()) {
            return ((Boolean) REMOTE_CALL("setConfigStorage", y2Var, obj)).booleanValue();
        }
        m2.j("MicroMsg.CaptureMMProxy", "account not ready, abort set: " + y2Var + " -> " + obj, null);
        return false;
    }

    public void setCompatNotLogin(boolean z16) {
        this.f140032f = z16;
    }

    @m
    public boolean setConfigStorage(int i16, Object obj) {
        y2 y2Var = ((y2[]) y2.class.getEnumConstants())[i16];
        m2.j("MicroMsg.CaptureMMProxy", "setConfigStorage, %s %s", y2Var, obj);
        j1.i();
        j1.u().d().x(y2Var, obj);
        return true;
    }

    public boolean useMediaRecordNew() {
        Object objREMOTE_CALL = REMOTE_CALL("useMediaRecordNewInMM", new Object[0]);
        if (objREMOTE_CALL == null) {
            return true;
        }
        m2.j("MicroMsg.CaptureMMProxy", "useMediaRecordNewInMM[%b]", objREMOTE_CALL);
        return ((Boolean) objREMOTE_CALL).booleanValue();
    }

    @m
    public Boolean useMediaRecordNewInMM() {
        return Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_jump_to_record_media, true));
    }
}
