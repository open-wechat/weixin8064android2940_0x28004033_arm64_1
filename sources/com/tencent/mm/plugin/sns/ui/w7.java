package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.m61;
import wq4.mw5;

/* loaded from: classes4.dex */
public class w7 {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f160895a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Map f160896b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Map f160897c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Map f160898d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Map f160899e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final Map f160900f = new HashMap();

    public w7(o7 o7Var) {
    }

    public static /* synthetic */ ArrayList a(w7 w7Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        ArrayList arrayList = w7Var.f160895a;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        return arrayList;
    }

    public w7 b(String str, int i16, boolean z16, ScanCodeInfo scanCodeInfo, mw5 mw5Var, m61 m61Var) {
        SnsMethodCalculate.markStartTimeMs("addMedia", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        this.f160895a.add(str);
        ((HashMap) this.f160897c).put(str, Integer.valueOf(i16));
        ((HashMap) this.f160896b).put(str, Boolean.valueOf(z16));
        if (scanCodeInfo != null) {
            ((HashMap) this.f160898d).put(str, scanCodeInfo);
        }
        if (mw5Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "addMedia snsMediaEcsInfo path: %s", str);
            ((HashMap) this.f160899e).put(str, mw5Var);
        }
        if (m61Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "addMedia snsMediaEcsInfo path: %s", str);
            ((HashMap) this.f160900f).put(str, m61Var);
        }
        SnsMethodCalculate.markEndTimeMs("addMedia", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        return this;
    }

    public int c() {
        SnsMethodCalculate.markStartTimeMs("getMediaSize", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        int size = this.f160895a.size();
        SnsMethodCalculate.markEndTimeMs("getMediaSize", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        return size;
    }

    public ArrayList d() {
        SnsMethodCalculate.markStartTimeMs("getMedias", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        ArrayList arrayList = this.f160895a;
        SnsMethodCalculate.markEndTimeMs("getMedias", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        return arrayList;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        Iterator it = this.f160895a.iterator();
        String str = "";
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Map map = this.f160897c;
            str = str + str2 + "," + (map != null ? ((Integer) ((HashMap) map).get(str2)).intValue() : 0) + ";";
        }
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.PicWidget$MediaObj");
        return str;
    }
}
