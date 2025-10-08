package com.tencent.mm.ui.tools;

import com.tencent.mm.R;
import com.tencent.mm.storage.RegionCodeDecoder$Region;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiStageCitySelectUI f197064d;

    public c6(MultiStageCitySelectUI multiStageCitySelectUI) {
        this.f197064d = multiStageCitySelectUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MultiStageCitySelectUI multiStageCitySelectUI = this.f197064d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(multiStageCitySelectUI.C)) {
            return;
        }
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (RegionCodeDecoder$Region regionCodeDecoder$Region : MultiStageCitySelectUI.G) {
            if (regionCodeDecoder$Region.getName() != null && regionCodeDecoder$Region.getName().contains(multiStageCitySelectUI.C)) {
                if (!"CN".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode()) && !"HK".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode()) && !"MO".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode()) && !"TW".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode())) {
                    if (regionCodeDecoder$Region.getParent() == null || !regionCodeDecoder$Region.hasChildren()) {
                        if (regionCodeDecoder$Region.getParent() == null || regionCodeDecoder$Region.hasChildren()) {
                        }
                    }
                }
                if (!multiStageCitySelectUI.D.contains(regionCodeDecoder$Region.getCountryCode()) && (regionCodeDecoder$Region.getParent() == null || (!"HK".equalsIgnoreCase(regionCodeDecoder$Region.getParent().getCode()) && !"MO".equalsIgnoreCase(regionCodeDecoder$Region.getParent().getCode()) && !"TW".equalsIgnoreCase(regionCodeDecoder$Region.getParent().getCode())))) {
                    if (regionCodeDecoder$Region.getParent() == null || !("CN".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode()) || "HK".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode()) || "MO".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode()) || "TW".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode()))) {
                        if (regionCodeDecoder$Region.getParent() == null && ("HK".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode()) || "MO".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode()) || "TW".equalsIgnoreCase(regionCodeDecoder$Region.getCountryCode()))) {
                            arrayList.add(regionCodeDecoder$Region);
                        } else {
                            arrayList.add(regionCodeDecoder$Region);
                        }
                    } else if (regionCodeDecoder$Region.hasChildren() && regionCodeDecoder$Region.getParent() != null) {
                        arrayList2.add(regionCodeDecoder$Region);
                    } else if (!regionCodeDecoder$Region.hasChildren() && regionCodeDecoder$Region.getParent() != null) {
                        arrayList3.add(regionCodeDecoder$Region);
                    }
                }
            }
        }
        if (arrayList3.size() > 0) {
            PreferenceTitleCategory preferenceTitleCategory = new PreferenceTitleCategory(multiStageCitySelectUI, null);
            preferenceTitleCategory.R(R.string.iom);
            ((com.tencent.mm.ui.base.preference.h0) multiStageCitySelectUI.f196871e).d(preferenceTitleCategory, -1);
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                RegionCodeDecoder$Region regionCodeDecoder$Region2 = (RegionCodeDecoder$Region) it.next();
                ZonePreference zonePreference = new ZonePreference(multiStageCitySelectUI, null);
                regionCodeDecoder$Region2.setHasChildren(false);
                zonePreference.V(regionCodeDecoder$Region2);
                ((com.tencent.mm.ui.base.preference.h0) multiStageCitySelectUI.f196871e).f(zonePreference, -1);
            }
        }
        if (arrayList2.size() > 0) {
            PreferenceTitleCategory preferenceTitleCategory2 = new PreferenceTitleCategory(multiStageCitySelectUI, null);
            preferenceTitleCategory2.R(R.string.ioo);
            ((com.tencent.mm.ui.base.preference.h0) multiStageCitySelectUI.f196871e).d(preferenceTitleCategory2, -1);
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                RegionCodeDecoder$Region regionCodeDecoder$Region3 = (RegionCodeDecoder$Region) it5.next();
                ZonePreference zonePreference2 = new ZonePreference(multiStageCitySelectUI, null);
                zonePreference2.V(regionCodeDecoder$Region3);
                ((com.tencent.mm.ui.base.preference.h0) multiStageCitySelectUI.f196871e).f(zonePreference2, -1);
            }
        }
        if (arrayList.size() > 0) {
            PreferenceTitleCategory preferenceTitleCategory3 = new PreferenceTitleCategory(multiStageCitySelectUI, null);
            preferenceTitleCategory3.R(R.string.ion);
            ((com.tencent.mm.ui.base.preference.h0) multiStageCitySelectUI.f196871e).d(preferenceTitleCategory3, -1);
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                RegionCodeDecoder$Region regionCodeDecoder$Region4 = (RegionCodeDecoder$Region) it6.next();
                ZonePreference zonePreference3 = new ZonePreference(multiStageCitySelectUI, null);
                zonePreference3.V(regionCodeDecoder$Region4);
                ((com.tencent.mm.ui.base.preference.h0) multiStageCitySelectUI.f196871e).f(zonePreference3, -1);
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) multiStageCitySelectUI.f196871e).notifyDataSetChanged();
        multiStageCitySelectUI.f196879p = 4;
    }
}
