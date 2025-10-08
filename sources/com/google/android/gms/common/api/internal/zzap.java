package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;

/* loaded from: classes11.dex */
final class zzap extends zzat {
    private final /* synthetic */ zzaj zzhv;
    private final ArrayList<Api.Client> zzib;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzap(zzaj zzajVar, ArrayList<Api.Client> arrayList) {
        super(zzajVar, null);
        this.zzhv = zzajVar;
        this.zzib = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.zzat
    public final void zzaq() {
        this.zzhv.zzhf.zzfq.zzim = this.zzhv.zzaw();
        ArrayList<Api.Client> arrayList = this.zzib;
        int size = arrayList.size();
        int i16 = 0;
        while (i16 < size) {
            Api.Client client = arrayList.get(i16);
            i16++;
            client.getRemoteService(this.zzhv.zzhr, this.zzhv.zzhf.zzfq.zzim);
        }
    }
}
