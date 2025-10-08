package oy1;

import com.tencent.mm.autogen.mmdata.rpt.XExptClientRptStruct;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f323083d;

    public b(e eVar, XExptClientRptStruct xExptClientRptStruct) {
        this.f323083d = "Hit expt : " + xExptClientRptStruct.f60162e + "," + xExptClientRptStruct.f60166i + ":" + xExptClientRptStruct.f60167j;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(a3.f181960a, this.f323083d, 1).show();
    }
}
