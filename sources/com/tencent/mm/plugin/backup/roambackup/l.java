package com.tencent.mm.plugin.backup.roambackup;

import android.content.Context;
import android.content.res.XmlResourceParser;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l f87224d = new l();

    public l() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        MmAoaManager.f87130a.getClass();
        Context context = a3.f181960a;
        try {
            ArrayList arrayList = new ArrayList();
            XmlResourceParser xml = context.getResources().getXml(R.xml.f50350dc);
            kotlin.jvm.internal.o.f(xml, "getXml(...)");
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (kotlin.jvm.internal.o.b(xml.getName(), "usb-accessory")) {
                        String attributeValue = xml.getAttributeValue(null, "manufacturer");
                        String attributeValue2 = xml.getAttributeValue(null, "model");
                        String attributeValue3 = xml.getAttributeValue(null, ProviderConstants.API_COLNAME_FEATURE_VERSION);
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("manufacturer: ");
                        sb6.append(attributeValue == null ? "N/A" : attributeValue);
                        sb6.append(" model: ");
                        sb6.append(attributeValue2 == null ? "N/A" : attributeValue2);
                        sb6.append(" version: ");
                        if (attributeValue3 == null) {
                            attributeValue3 = "N/A";
                        }
                        sb6.append(attributeValue3);
                        m2.j("MicroMsg.MmAoaManager", sb6.toString(), null);
                        arrayList.add(new oh5.l(attributeValue, attributeValue2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th6) {
            m2.n("MicroMsg.MmAoaManager", th6, "", new Object[0]);
            return null;
        }
    }
}
