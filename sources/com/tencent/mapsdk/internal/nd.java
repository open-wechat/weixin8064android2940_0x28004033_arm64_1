package com.tencent.mapsdk.internal;

import android.graphics.Bitmap;
import com.tencent.map.tools.CallbackRunnable;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.tk;
import com.tencent.mapsdk.internal.tk.AnonymousClass147;
import com.tencent.mapsdk.internal.tk.AnonymousClass148;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class nd {

    /* renamed from: a */
    public final bd f31930a;

    /* renamed from: b */
    public final tk f31931b;

    /* renamed from: c */
    public final HashMap<Integer, pi> f31932c = new HashMap<>();

    /* renamed from: d */
    public final HashMap<Integer, pi> f31933d = new HashMap<>();

    /* renamed from: e */
    public final HashSet<String> f31934e = new HashSet<>();

    public nd(bd bdVar, tk tkVar) {
        this.f31930a = bdVar;
        this.f31931b = tkVar;
    }

    private static Bitmap a(String str) {
        return hl.f31209b.a(str);
    }

    private void b() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, pi> entry : this.f31932c.entrySet()) {
            Integer key = entry.getKey();
            entry.getValue();
            if (!this.f31933d.containsKey(key)) {
                arrayList.add(Integer.valueOf(key.intValue()));
            }
        }
        Iterator<String> it = this.f31934e.iterator();
        while (it.hasNext()) {
            hl.f31209b.b(it.next());
        }
        this.f31934e.clear();
        int size = arrayList.size();
        if (size <= 0) {
            return;
        }
        int[] iArr = new int[size];
        for (int i16 = 0; i16 < size; i16++) {
            iArr[i16] = ((Integer) arrayList.get(i16)).intValue();
        }
        LogUtil.b("Marker", "deleteIcons GIcon [" + Arrays.toString(iArr) + "]");
        this.f31931b.a(iArr, size);
    }

    private void c() {
        this.f31932c.clear();
        this.f31932c.putAll(this.f31933d);
        this.f31933d.clear();
    }

    private bd d() {
        return this.f31930a;
    }

    private float e() {
        return this.f31930a.c().A.f33825b.f33859l;
    }

    private void a(pi piVar) {
        int iA = piVar.I.a();
        if (iA > 0 && this.f31932c.containsKey(Integer.valueOf(iA))) {
            if (piVar.f32055q.get() > 0) {
                piVar.f32054p = true;
                piVar.f32055q.set(0);
            }
            if (piVar.f32054p) {
                tk tkVar = this.f31931b;
                if (0 != tkVar.f33082e) {
                    tkVar.a(tkVar.new AnonymousClass148(piVar));
                }
                if (piVar.B.get() > 0) {
                    piVar.A = true;
                    piVar.B.set(0);
                }
                if (piVar.A) {
                    if (!piVar.H) {
                        this.f31934e.add(piVar.f32045g);
                    }
                    hl.f31209b.a(piVar.f32044f, piVar.d());
                    piVar.b(false);
                }
            }
            piVar.a(false);
            this.f31933d.put(Integer.valueOf(iA), piVar);
            return;
        }
        LogUtil.b("Marker", "addMarker GIcon before [" + iA + "]");
        tk tkVar2 = this.f31931b;
        int iIntValue = ((Integer) tkVar2.a((CallbackRunnable<tk.AnonymousClass147>) tkVar2.new AnonymousClass147(piVar), (tk.AnonymousClass147) 0)).intValue();
        piVar.I.f32114m = iIntValue;
        LogUtil.b("Marker", "addMarker GIcon after [" + iIntValue + "]");
        if (iIntValue > 0) {
            hl.f31209b.a(piVar.f32044f, piVar.d());
            piVar.b(false);
            piVar.a(false);
            this.f31933d.put(Integer.valueOf(iIntValue), piVar);
            LogUtil.b("Marker", "mCurFrameDisplayMap: " + this.f31933d.keySet());
        }
    }

    public final void a() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, pi> entry : this.f31932c.entrySet()) {
            Integer key = entry.getKey();
            entry.getValue();
            if (!this.f31933d.containsKey(key)) {
                arrayList.add(Integer.valueOf(key.intValue()));
            }
        }
        Iterator<String> it = this.f31934e.iterator();
        while (it.hasNext()) {
            hl.f31209b.b(it.next());
        }
        this.f31934e.clear();
        int size = arrayList.size();
        if (size > 0) {
            int[] iArr = new int[size];
            for (int i16 = 0; i16 < size; i16++) {
                iArr[i16] = ((Integer) arrayList.get(i16)).intValue();
            }
            LogUtil.b("Marker", "deleteIcons GIcon [" + Arrays.toString(iArr) + "]");
            this.f31931b.a(iArr, size);
        }
        this.f31932c.clear();
        this.f31932c.putAll(this.f31933d);
        this.f31933d.clear();
    }
}
