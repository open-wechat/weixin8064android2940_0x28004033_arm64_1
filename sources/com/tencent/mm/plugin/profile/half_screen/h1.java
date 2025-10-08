package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f144694d;

    /* renamed from: e */
    public final /* synthetic */ String f144695e;

    /* renamed from: f */
    public final /* synthetic */ k1 f144696f;

    /* renamed from: g */
    public final /* synthetic */ AtomicInteger f144697g;

    /* renamed from: h */
    public final /* synthetic */ d3 f144698h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(String str, String str2, k1 k1Var, AtomicInteger atomicInteger, d3 d3Var) {
        super(1);
        this.f144694d = str;
        this.f144695e = str2;
        this.f144696f = k1Var;
        this.f144697g = atomicInteger;
        this.f144698h = d3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        List lastImages = (List) obj;
        kotlin.jvm.internal.o.g(lastImages, "lastImages");
        ArrayList arrayList = new ArrayList(ph5.d0.q(lastImages, 10));
        Iterator it = lastImages.iterator();
        while (it.hasNext()) {
            arrayList.add(rj.k.e(((rf3.h) it.next()).f344946h));
        }
        qf3.e eVar = (qf3.e) ((t70.e) bv4.n0.c(t70.e.class));
        String str = this.f144695e;
        String str2 = this.f144694d;
        String strAa = eVar.aa(str2, str);
        AtomicInteger atomicInteger = this.f144697g;
        k1 k1Var = this.f144696f;
        if (strAa == null) {
            m2.j("MicroMsg.RecommendRemarkSaveUIC", "compress failed, got null path", null);
            k1Var.f144723f[2] = d1.f144670g;
            k1Var.B3(atomicInteger);
        } else {
            String strE = rj.k.e(strAa);
            m2.j("MicroMsg.RecommendRemarkSaveUIC", "successfully got current images: " + lastImages.size() + ", md5: " + ph5.n0.e0(arrayList, null, null, null, 0, null, null, 63, null) + ", recommend md5: " + strE, null);
            if (arrayList.contains(strE)) {
                m2.j("MicroMsg.RecommendRemarkSaveUIC", "recommend image exist, skip save images", null);
                k1Var.f144723f[2] = d1.f144669f;
                k1Var.B3(atomicInteger);
            } else {
                Boolean boolB = ModImageDescriptionUI.f144638w.b(new WeakReference(k1Var.getActivity()), k1Var.f144721d, this.f144698h, ph5.n0.T(ph5.n0.s0(lastImages, rf3.h.f344941m.a(str2, strAa))), new g1(k1Var, atomicInteger));
                m2.j("MicroMsg.RecommendRemarkSaveUIC", "save images sync end: " + boolB, null);
                if (boolB != null) {
                    r3 r3Var = k1Var.f144722e;
                    if (r3Var != null) {
                        r3Var.dismiss();
                    }
                    k1Var.f144723f[2] = boolB.booleanValue() ? d1.f144668e : d1.f144670g;
                    k1Var.B3(atomicInteger);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
