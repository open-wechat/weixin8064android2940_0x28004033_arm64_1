package com.tencent.mapsdk.internal;

import android.util.Pair;
import com.tencent.map.lib.models.CommonParamsModelClass;
import com.tencent.map.lib.models.GLModelInfo;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.internal.nh;
import com.tencent.mapsdk.internal.ns.AnonymousClass1;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass84;
import com.tencent.mapsdk.internal.tk.AnonymousClass85;
import com.tencent.mapsdk.internal.tk.AnonymousClass86;
import com.tencent.mapsdk.internal.tk.AnonymousClass87;
import com.tencent.mapsdk.internal.tk.AnonymousClass88;
import com.tencent.mapsdk.internal.tk.AnonymousClass89;
import com.tencent.mapsdk.internal.tk.AnonymousClass91;
import com.tencent.mapsdk.internal.tk.AnonymousClass92;
import com.tencent.mapsdk.internal.tk.AnonymousClass93;
import com.tencent.mapsdk.internal.tk.AnonymousClass94;
import com.tencent.mapsdk.internal.tk.AnonymousClass95;
import com.tencent.mapsdk.internal.tk.AnonymousClass96;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class nq extends nh<nr> {

    /* renamed from: i */
    private final HashMap<Long, LatLngBounds> f32020i;

    /* renamed from: j */
    private final HashMap<Long, LatLngBounds> f32021j;

    public nq(tk tkVar) {
        super(tkVar);
        this.f32020i = new HashMap<>();
        this.f32021j = new HashMap<>();
    }

    private void g() {
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = this.f32020i.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(this.f32020i.get(it.next()));
        }
        if (this.f32020i.size() == this.f32021j.size() && this.f32020i.keySet().equals(this.f32021j.keySet())) {
            return;
        }
        this.f32021j.clear();
        this.f32021j.putAll(this.f32020i);
        this.f32006a.a(arrayList);
    }

    private nq h() {
        return this;
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final /* synthetic */ ng a(ni niVar) {
        return new ns(this, (nr) niVar);
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void c() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void d(ng<nr> ngVar) {
        tk tkVar = this.f32006a;
        tkVar.a(tkVar.new AnonymousClass85(ngVar.e_(), (GLModelInfo) ngVar.f32005d));
        if (!((nr) ngVar.f32005d).f32022a.isBuildingHidden() || ((nr) ngVar.f32005d).f32022a.getLatLngBounds() == null) {
            return;
        }
        this.f32020i.put(Long.valueOf(ngVar.e_()), ((nr) ngVar.f32005d).f32022a.getLatLngBounds());
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e(ng<nr> ngVar) {
        this.f32006a.c(ngVar.e_());
        this.f32020i.remove(Long.valueOf(ngVar.e_()));
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void f(ng<nr> ngVar) {
        ((ns) ngVar).c();
    }

    @Override // com.tencent.mapsdk.internal.nh
    public synchronized ns b(nr nrVar) {
        return (ns) super.b((nq) nrVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mapsdk.internal.nh
    public final void c(ng<nr> ngVar) {
        tk tkVar = this.f32006a;
        ngVar.a(((Long) tkVar.a((CallbackRunnable<tk.AnonymousClass84>) tkVar.new AnonymousClass84((GLModelInfo) ngVar.f32005d), (tk.AnonymousClass84) 0L)).longValue());
        if (!((nr) ngVar.f32005d).f32022a.isBuildingHidden() || ((nr) ngVar.f32005d).f32022a.getLatLngBounds() == null) {
            return;
        }
        this.f32020i.put(Long.valueOf(ngVar.e_()), ((nr) ngVar.f32005d).f32022a.getLatLngBounds());
    }

    private ng<nr> a(nr nrVar) {
        return new ns(this, nrVar);
    }

    public final List<CommonParamsModelClass.AnimationInfo> b(long j16) {
        tk tkVar = this.f32006a;
        int iIntValue = ((Integer) tkVar.b((CallbackRunnable<tk.AnonymousClass88>) tkVar.new AnonymousClass88(j16), (tk.AnonymousClass88) 0)).intValue();
        if (iIntValue <= 0) {
            return null;
        }
        tk tkVar2 = this.f32006a;
        float[] fArr = (float[]) tkVar2.b((CallbackRunnable<tk.AnonymousClass89>) tkVar2.new AnonymousClass89(j16), (tk.AnonymousClass89) new float[0]);
        tk tkVar3 = this.f32006a;
        String[] strArr = (String[]) tkVar3.b((CallbackRunnable<tk.AnonymousClass91>) tkVar3.new AnonymousClass91(j16), (tk.AnonymousClass91) new String[0]);
        if (fArr == null || strArr == null || fArr.length != strArr.length || fArr.length != iIntValue) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < iIntValue; i16++) {
            arrayList.add(new CommonParamsModelClass.AnimationInfo(i16, strArr[i16], fArr[i16]));
        }
        return arrayList;
    }

    public final void e(long j16) {
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            if (((ns) ((Map.Entry) it.next()).getValue()).e_() == j16) {
                tk tkVar = this.f32006a;
                tkVar.a(tkVar.new AnonymousClass96(j16));
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final boolean f() {
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            if (((ns) ((Map.Entry) it.next()).getValue()).isClickEnabled()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final Pair<VectorOverlay, TencentMap.IClickedObject> a(LatLng latLng, long j16, String str, String str2) {
        Pair<VectorOverlay, TencentMap.IClickedObject> pair = new Pair<>(null, null);
        if (j16 > 0) {
            Iterator it = this.f32007b.entrySet().iterator();
            while (it.hasNext()) {
                ns nsVar = (ns) ((Map.Entry) it.next()).getValue();
                if (nsVar.e_() == j16) {
                    nh.a aVar = new nh.a(latLng, str, str2);
                    ko.a(nsVar.new AnonymousClass1(aVar));
                    return new Pair<>(nsVar, aVar);
                }
            }
        }
        return pair;
    }

    @Override // com.tencent.mapsdk.internal.nh
    public final void e() {
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = this.f32020i.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(this.f32020i.get(it.next()));
        }
        if (this.f32020i.size() != this.f32021j.size() || !this.f32020i.keySet().equals(this.f32021j.keySet())) {
            this.f32021j.clear();
            this.f32021j.putAll(this.f32020i);
            this.f32006a.a(arrayList);
        }
        if (this.f32006a.y()) {
            this.f32006a.f33087j.f31963y = true;
        }
    }

    public final void a(long j16, int i16, float f16, boolean z16) {
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            if (((ns) ((Map.Entry) it.next()).getValue()).e_() == j16) {
                tk tkVar = this.f32006a;
                tkVar.a(tkVar.new AnonymousClass86(j16, i16, f16, z16));
            }
        }
    }

    public final void a(long j16) {
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            if (((ns) ((Map.Entry) it.next()).getValue()).e_() == j16) {
                tk tkVar = this.f32006a;
                tkVar.a(tkVar.new AnonymousClass87(j16));
            }
        }
    }

    public final int d(long j16) {
        tk tkVar = this.f32006a;
        return Math.max(((Integer) tkVar.b((CallbackRunnable<tk.AnonymousClass93>) tkVar.new AnonymousClass93(j16), (tk.AnonymousClass93) 0)).intValue(), 0);
    }

    public final void a(long j16, int i16) {
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            if (((ns) ((Map.Entry) it.next()).getValue()).e_() == j16) {
                tk tkVar = this.f32006a;
                tkVar.a(tkVar.new AnonymousClass94(j16, i16));
            }
        }
    }

    public final List<CommonParamsModelClass.MaterialVariantInfo> c(long j16) {
        tk tkVar = this.f32006a;
        tk.AnonymousClass92 anonymousClass92 = tkVar.new AnonymousClass92(j16);
        String[] strArr = (String[]) tkVar.b((CallbackRunnable<tk.AnonymousClass92>) anonymousClass92, (tk.AnonymousClass92) new String[0]);
        ArrayList arrayList = new ArrayList();
        if (strArr != null) {
            for (String str : strArr) {
                CommonParamsModelClass.MaterialVariantInfo materialVariantInfo = new CommonParamsModelClass.MaterialVariantInfo();
                materialVariantInfo.variantName = str;
                arrayList.add(materialVariantInfo);
            }
        }
        return arrayList;
    }

    public final void a(long j16, float f16, float f17, float f18) {
        Iterator it = this.f32007b.entrySet().iterator();
        while (it.hasNext()) {
            if (((ns) ((Map.Entry) it.next()).getValue()).e_() == j16) {
                tk tkVar = this.f32006a;
                tkVar.a(tkVar.new AnonymousClass95(j16, f16, f17, f18));
            }
        }
    }
}
