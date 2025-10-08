package com.tencent.mm.plugin.magicbrush;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import l23.e;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/MBBuildConfig;", "Ll23/e;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/os/Parcelable;", "mb-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class MBBuildConfig<T extends l23.e> implements Parcelable {
    public static final Parcelable.Creator<MBBuildConfig<?>> CREATOR = new m4();

    /* renamed from: d */
    public final HashSet f139127d;

    /* renamed from: e */
    public final HashSet f139128e;

    /* renamed from: f */
    public String f139129f;

    /* renamed from: g */
    public String f139130g;

    /* renamed from: h */
    public boolean f139131h;

    /* renamed from: i */
    public boolean f139132i;

    /* renamed from: m */
    public boolean f139133m;

    /* renamed from: n */
    public Parcelable f139134n;

    /* renamed from: o */
    public final HashMap f139135o;

    /* renamed from: p */
    public j23.c0 f139136p;

    /* renamed from: q */
    public j23.n f139137q;

    /* renamed from: r */
    public j23.l f139138r;

    /* renamed from: s */
    public j23.b0 f139139s;

    /* renamed from: t */
    public boolean f139140t;

    /* renamed from: u */
    public boolean f139141u;

    /* renamed from: v */
    public l23.e f139142v;

    public MBBuildConfig(HashSet jsapiNameSet, HashSet extSet, String sessionId, String process, boolean z16, boolean z17, boolean z18, Parcelable parcelable) {
        kotlin.jvm.internal.o.g(jsapiNameSet, "jsapiNameSet");
        kotlin.jvm.internal.o.g(extSet, "extSet");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(process, "process");
        this.f139127d = jsapiNameSet;
        this.f139128e = extSet;
        this.f139129f = sessionId;
        this.f139130g = process;
        this.f139131h = z16;
        this.f139132i = z17;
        this.f139133m = z18;
        this.f139134n = parcelable;
        this.f139135o = new HashMap();
        this.f139140t = true;
    }

    public final MBBuildConfig a(Collection jsapi) {
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        Iterator it = jsapi.iterator();
        while (it.hasNext()) {
            l23.c0 c0Var = (l23.c0) it.next();
            this.f139127d.add(new oh5.l(c0Var.f(), Boolean.valueOf(c0Var.g())));
            this.f139135o.put(c0Var.f(), c0Var);
        }
        return this;
    }

    public final l23.e b() {
        l23.e eVar = this.f139142v;
        if (eVar != null) {
            return eVar;
        }
        kotlin.jvm.internal.o.o("bizContext");
        throw null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MBBuildConfig)) {
            return false;
        }
        MBBuildConfig mBBuildConfig = (MBBuildConfig) obj;
        return kotlin.jvm.internal.o.b(this.f139127d, mBBuildConfig.f139127d) && kotlin.jvm.internal.o.b(this.f139128e, mBBuildConfig.f139128e) && kotlin.jvm.internal.o.b(this.f139129f, mBBuildConfig.f139129f) && kotlin.jvm.internal.o.b(this.f139130g, mBBuildConfig.f139130g) && this.f139131h == mBBuildConfig.f139131h && this.f139132i == mBBuildConfig.f139132i && this.f139133m == mBBuildConfig.f139133m && kotlin.jvm.internal.o.b(this.f139134n, mBBuildConfig.f139134n);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.f139127d.hashCode() * 31) + this.f139128e.hashCode()) * 31) + this.f139129f.hashCode()) * 31) + this.f139130g.hashCode()) * 31) + Boolean.hashCode(this.f139131h)) * 31) + Boolean.hashCode(this.f139132i)) * 31) + Boolean.hashCode(this.f139133m)) * 31;
        Parcelable parcelable = this.f139134n;
        return iHashCode + (parcelable == null ? 0 : parcelable.hashCode());
    }

    public String toString() {
        return "MBBuildConfig(jsapiNameSet=" + this.f139127d + ", extSet=" + this.f139128e + ", sessionId=" + this.f139129f + ", process=" + this.f139130g + ", enableInspector=" + this.f139131h + ", enableRenderEngine=" + this.f139132i + ", enableBindingJsContextInterface=" + this.f139133m + ", bizExtraParams=" + this.f139134n + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        HashSet hashSet = this.f139127d;
        out.writeInt(hashSet.size());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            out.writeSerializable((Serializable) it.next());
        }
        HashSet hashSet2 = this.f139128e;
        out.writeInt(hashSet2.size());
        Iterator it5 = hashSet2.iterator();
        while (it5.hasNext()) {
            out.writeString((String) it5.next());
        }
        out.writeString(this.f139129f);
        out.writeString(this.f139130g);
        out.writeInt(this.f139131h ? 1 : 0);
        out.writeInt(this.f139132i ? 1 : 0);
        out.writeInt(this.f139133m ? 1 : 0);
        out.writeParcelable(this.f139134n, i16);
    }

    public /* synthetic */ MBBuildConfig(HashSet hashSet, HashSet hashSet2, String str, String str2, boolean z16, boolean z17, boolean z18, Parcelable parcelable, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? new HashSet() : hashSet, (i16 & 2) != 0 ? new HashSet() : hashSet2, (i16 & 4) != 0 ? "" : str, (i16 & 8) == 0 ? str2 : "", (i16 & 16) != 0 ? false : z16, (i16 & 32) != 0 ? true : z17, (i16 & 64) == 0 ? z18 : false, (i16 & 128) != 0 ? null : parcelable);
    }
}
