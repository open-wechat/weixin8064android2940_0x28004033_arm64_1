package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appcache/WxaRuntimeModulePluginListMap;", "Landroid/os/Parcelable;", "luggage-wxa-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class WxaRuntimeModulePluginListMap implements Parcelable {
    public static final Parcelable.Creator<WxaRuntimeModulePluginListMap> CREATOR = new sa();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayMap f71043d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayMap f71044e;

    public WxaRuntimeModulePluginListMap(Parcel p16) {
        kotlin.jvm.internal.o.g(p16, "p");
        int i16 = p16.readInt();
        this.f71043d = new ArrayMap(i16);
        this.f71044e = new ArrayMap();
        for (int i17 = 0; i17 < i16; i17++) {
            String string = p16.readString();
            kotlin.jvm.internal.o.d(string);
            LinkedList linkedList = new LinkedList();
            int i18 = p16.readInt();
            for (int i19 = 0; i19 < i18; i19++) {
                WxaPluginPkgInfo wxaPluginPkgInfoCreateFromParcel = WxaPluginPkgInfo.CREATOR.createFromParcel(p16);
                ArrayMap arrayMap = this.f71044e;
                if (arrayMap == null) {
                    kotlin.jvm.internal.o.o("mSecondaryMap");
                    throw null;
                }
                kotlin.jvm.internal.o.d(wxaPluginPkgInfoCreateFromParcel);
                a(arrayMap, wxaPluginPkgInfoCreateFromParcel);
                linkedList.add(wxaPluginPkgInfoCreateFromParcel);
            }
            this.f71043d.put(new ta(string), linkedList);
        }
    }

    public final void a(ArrayMap arrayMap, WxaPluginPkgInfo wxaPluginPkgInfo) {
        String provider = wxaPluginPkgInfo.provider;
        kotlin.jvm.internal.o.f(provider, "provider");
        ua uaVar = new ua(provider);
        LinkedList linkedList = (LinkedList) arrayMap.get(uaVar);
        if (linkedList == null) {
            linkedList = new LinkedList();
            arrayMap.put(uaVar, linkedList);
        }
        linkedList.add(wxaPluginPkgInfo);
    }

    public final List b(String moduleName) {
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        return (List) this.f71043d.get(new ta(moduleName));
    }

    public final List c() {
        ArrayMap arrayMap = this.f71044e;
        if (arrayMap == null) {
            kotlin.jvm.internal.o.o("mSecondaryMap");
            throw null;
        }
        if (arrayMap.size() <= 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        ArrayMap arrayMap2 = this.f71044e;
        if (arrayMap2 == null) {
            kotlin.jvm.internal.o.o("mSecondaryMap");
            throw null;
        }
        Iterator it = arrayMap2.entrySet().iterator();
        while (it.hasNext()) {
            LinkedList linkedList2 = (LinkedList) ((Map.Entry) it.next()).getValue();
            kotlin.jvm.internal.o.d(linkedList2);
            WxaPluginPkgInfo wxaPluginPkgInfo = (WxaPluginPkgInfo) ph5.n0.X(linkedList2);
            if (wxaPluginPkgInfo != null) {
                linkedList.add(wxaPluginPkgInfo);
            }
        }
        return linkedList;
    }

    public final void d(WxaPluginPkgInfo updated) {
        kotlin.jvm.internal.o.g(updated, "updated");
        ArrayMap arrayMap = this.f71044e;
        if (arrayMap == null) {
            kotlin.jvm.internal.o.o("mSecondaryMap");
            throw null;
        }
        String provider = updated.provider;
        kotlin.jvm.internal.o.f(provider, "provider");
        LinkedList<WxaPluginPkgInfo> linkedList = (LinkedList) arrayMap.get(new ua(provider));
        if (linkedList != null) {
            for (WxaPluginPkgInfo wxaPluginPkgInfo : linkedList) {
                if (updated.isAssignable(wxaPluginPkgInfo)) {
                    wxaPluginPkgInfo.pkgPath = updated.pkgPath;
                    wxaPluginPkgInfo.f71042md5 = updated.f71042md5;
                    wxaPluginPkgInfo.stringVersion = updated.stringVersion;
                    int i16 = updated.version;
                    if (i16 > 0) {
                        wxaPluginPkgInfo.version = i16;
                    }
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void e() {
        if (this.f71044e == null) {
            this.f71044e = new ArrayMap();
            Collection<List> collectionValues = this.f71043d.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            for (List<WxaPluginPkgInfo> list : collectionValues) {
                kotlin.jvm.internal.o.d(list);
                for (WxaPluginPkgInfo wxaPluginPkgInfo : list) {
                    ArrayMap arrayMap = this.f71044e;
                    if (arrayMap == null) {
                        kotlin.jvm.internal.o.o("mSecondaryMap");
                        throw null;
                    }
                    a(arrayMap, wxaPluginPkgInfo);
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        ArrayMap arrayMap = this.f71043d;
        dest.writeInt(arrayMap.size());
        for (Map.Entry entry : arrayMap.entrySet()) {
            ta taVar = (ta) entry.getKey();
            List list = (List) entry.getValue();
            dest.writeString(taVar.f71571a);
            kotlin.jvm.internal.o.d(list);
            dest.writeInt(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((WxaPluginPkgInfo) it.next()).writeToParcel(dest, 0);
            }
        }
    }

    public WxaRuntimeModulePluginListMap() {
        this.f71043d = new ArrayMap();
    }
}
