package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import wq4.zk0;

/* loaded from: classes7.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f146234d;

    /* renamed from: e */
    public final /* synthetic */ FavRecordDetailUI f146235e;

    public o(FavRecordDetailUI favRecordDetailUI, List list) {
        this.f146235e = favRecordDetailUI;
        this.f146234d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.f146234d;
        if (list == null) {
            return;
        }
        m2.j("MicroMsg.FavRecordDetailUI", "start calc", null);
        Iterator it = list.iterator();
        int i16 = 0;
        long length = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            FavRecordDetailUI favRecordDetailUI = this.f146235e;
            if (!zHasNext) {
                String str = String.format("%s:%s:%s:%s:%s", Integer.valueOf(i16), Long.valueOf(length), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
                int i26 = FavRecordDetailUI.D;
                favRecordDetailUI.f95016h.f387311e = str;
                return;
            }
            zk0 zk0Var = (zk0) it.next();
            if (zk0Var != null && !favRecordDetailUI.A) {
                int i27 = zk0Var.I;
                if (i27 == 1) {
                    i16++;
                    length += zk0Var.f416081f != null ? r9.getBytes().length : 0L;
                } else if (i27 == 2) {
                    i17++;
                } else if (i27 == 4 || i27 == 15) {
                    i18++;
                } else {
                    i19++;
                }
            }
        }
    }
}
