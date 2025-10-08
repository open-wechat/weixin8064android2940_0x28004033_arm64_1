package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;
import vz1.g3;
import vz1.s1;

/* loaded from: classes13.dex */
public class p0 implements g3 {

    /* renamed from: d */
    public final /* synthetic */ f1 f95423d;

    public p0(f1 f1Var) {
        this.f95423d = f1Var;
    }

    @Override // vz1.g3
    public void r5(s1 s1Var) {
        String str;
        int i16 = 0;
        while (true) {
            f1 f1Var = this.f95423d;
            if (i16 >= f1Var.f95357e.size()) {
                return;
            }
            w0 w0Var = (w0) f1Var.f95357e.get(i16);
            if (w0Var.f95460c != Integer.MAX_VALUE) {
                String str2 = w0Var.f95459b.f95396b.T;
                String str3 = s1Var.field_dataId;
                if (str3 == null || !str3.endsWith("_t")) {
                    str = str3;
                } else {
                    String[] strArrSplit = str3.split("_");
                    str = (strArrSplit == null || strArrSplit.length != 2) ? "" : strArrSplit[0];
                }
                if (str2 != null && str != null && str2.equals(str) && s1Var.F0()) {
                    m2.j("MicroMsg.MediaHistoryGalleryAdapter", "sameDataId, filedDataId:%s, truePath:%s", str3, w6.i(w0Var.f95458a, false));
                    x3.h(new o0(this, i16));
                }
            }
            i16++;
        }
    }
}
