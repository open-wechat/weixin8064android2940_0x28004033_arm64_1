package com.tencent.mm.pluginsdk.ui.tools;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class l2 extends s1 {

    /* renamed from: o */
    public com.tencent.mm.vfs.r6 f181312o;

    /* renamed from: p */
    public com.tencent.mm.vfs.r6 f181313p;

    /* renamed from: q */
    public com.tencent.mm.vfs.r6[] f181314q;

    /* renamed from: r */
    public boolean f181315r;

    /* renamed from: s */
    public final /* synthetic */ FileSelectorUI f181316s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(FileSelectorUI fileSelectorUI, z1 adapter) {
        super(fileSelectorUI, adapter);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f181316s = fileSelectorUI;
        this.f181314q = new com.tencent.mm.vfs.r6[0];
    }

    public final com.tencent.mm.vfs.r6 d() {
        com.tencent.mm.vfs.r6 r6Var = this.f181313p;
        if (r6Var == null) {
            kotlin.jvm.internal.o.o("curFile");
            throw null;
        }
        int iHashCode = r6Var.hashCode();
        com.tencent.mm.vfs.r6 r6Var2 = this.f181312o;
        if (r6Var2 == null) {
            kotlin.jvm.internal.o.o("rootPath");
            throw null;
        }
        if (iHashCode == r6Var2.hashCode()) {
            return null;
        }
        com.tencent.mm.vfs.r6 r6Var3 = this.f181313p;
        if (r6Var3 != null) {
            return r6Var3.r();
        }
        kotlin.jvm.internal.o.o("curFile");
        throw null;
    }

    public final void e(com.tencent.mm.vfs.r6 curFile) throws UnsupportedEncodingException {
        kotlin.jvm.internal.o.g(curFile, "curFile");
        this.f181313p = curFile;
        if (curFile.h()) {
            com.tencent.mm.vfs.r6 r6Var = this.f181313p;
            if (r6Var == null) {
                kotlin.jvm.internal.o.o("curFile");
                throw null;
            }
            if (r6Var.w()) {
                com.tencent.mm.vfs.r6 r6Var2 = this.f181313p;
                if (r6Var2 == null) {
                    kotlin.jvm.internal.o.o("curFile");
                    throw null;
                }
                com.tencent.mm.vfs.r6[] r6VarArrF = r6Var2.F(new i2(this));
                this.f181314q = r6VarArrF;
                if (r6VarArrF != null) {
                    if (!(r6VarArrF.length == 0)) {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        for (com.tencent.mm.vfs.r6 r6Var3 : r6VarArrF) {
                            if (r6Var3 != null) {
                                if (r6Var3.w()) {
                                    String strO = r6Var3.o();
                                    kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                                    if (!hashSet.contains(strO)) {
                                        String strO2 = r6Var3.o();
                                        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
                                        hashSet.add(strO2);
                                        arrayList.add(r6Var3);
                                    }
                                } else {
                                    arrayList.add(r6Var3);
                                }
                            }
                        }
                        r6VarArrF = (com.tencent.mm.vfs.r6[]) arrayList.toArray(new com.tencent.mm.vfs.r6[0]);
                    }
                    this.f181314q = r6VarArrF;
                    if (r6VarArrF != null) {
                        if (!(r6VarArrF.length == 0)) {
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            Iterator itA = kotlin.jvm.internal.c.a(r6VarArrF);
                            while (true) {
                                kotlin.jvm.internal.b bVar = (kotlin.jvm.internal.b) itA;
                                if (!bVar.hasNext()) {
                                    break;
                                }
                                com.tencent.mm.vfs.r6 r6Var4 = (com.tencent.mm.vfs.r6) bVar.next();
                                if (r6Var4 != null) {
                                    g2 g2Var = new g2(this);
                                    g2Var.f181192a = r6Var4;
                                    g2Var.f181193b = r6Var4.y();
                                    if (r6Var4.w()) {
                                        String strA = yy0.k.a(r6Var4.getName());
                                        kotlin.jvm.internal.o.f(strA, "getFullSpell(...)");
                                        String upperCase = strA.toUpperCase();
                                        kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
                                        g2Var.f181194c = upperCase;
                                        arrayList2.add(g2Var);
                                    } else {
                                        arrayList3.add(g2Var);
                                    }
                                }
                            }
                            ph5.g0.t(arrayList2, j2.f181277d);
                            Collections.sort(arrayList3, k2.f181293d);
                            Iterator it = arrayList2.iterator();
                            int i16 = 0;
                            while (it.hasNext()) {
                                r6VarArrF[i16] = ((g2) it.next()).f181192a;
                                i16++;
                            }
                            Iterator it5 = arrayList3.iterator();
                            while (it5.hasNext()) {
                                r6VarArrF[i16] = ((g2) it5.next()).f181192a;
                                i16++;
                            }
                        }
                    }
                }
            }
        }
        List list = this.f181414f;
        list.clear();
        com.tencent.mm.vfs.r6[] r6VarArr = this.f181314q;
        if (r6VarArr != null) {
            for (com.tencent.mm.vfs.r6 r6Var5 : r6VarArr) {
                if (r6Var5 != null) {
                    String strO3 = r6Var5.o();
                    kotlin.jvm.internal.o.f(strO3, "getAbsolutePath(...)");
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strO3)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileSelectorUI", "createTargetList, folder filePath is null, filter!!", null);
                    } else {
                        d2 d2Var = new d2(this.f181316s);
                        d2Var.f181141a = 4;
                        d2Var.f181142b = 3;
                        d2Var.f181126q = !r6Var5.w();
                        String name = r6Var5.getName();
                        kotlin.jvm.internal.o.f(name, "getName(...)");
                        d2Var.f181102h = name;
                        d2Var.f181103i = strO3;
                        if (r6Var5.w()) {
                            String[] strArrD = r6Var5.D(h2.f181217a);
                            d2Var.f181125p = strArrD == null ? 0 : strArrD.length;
                        } else if (r6Var5.x()) {
                            d2Var.f181104j = r6Var5.z();
                            d2Var.f181100f = r6Var5.y();
                        }
                        list.add(d2Var);
                    }
                }
            }
        }
    }
}
